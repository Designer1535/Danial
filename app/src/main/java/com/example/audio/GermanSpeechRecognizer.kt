package com.example.audio

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.speech.RecognitionListener
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.Locale

sealed interface SpeechUiState {
    data object Idle : SpeechUiState
    data class Listening(val partialText: String = "") : SpeechUiState
    data class Result(val transcript: String) : SpeechUiState
    data class Error(val messageRomanUrdu: String) : SpeechUiState
}

data class WordMatch(
    val originalWord: String,
    val matched: Boolean
)

data class SpokenEvaluation(
    val words: List<WordMatch>,
    val scorePercent: Int,
    val matchedCount: Int,
    val totalCount: Int
)

fun evaluateSpokenMatch(targetGerman: String, spokenGerman: String): SpokenEvaluation {
    val targetTokens = targetGerman
        .split(Regex("\\s+"))
        .map { it.trim() }
        .filter { it.isNotEmpty() }

    val spokenNormalized = normalizeGerman(spokenGerman)
        .split(Regex("\\s+"))
        .filter { it.isNotEmpty() }
        .toMutableList()

    var matchedCount = 0
    val matches = targetTokens.map { rawWord ->
        val normTarget = normalizeGerman(rawWord)
        val exactIndex = spokenNormalized.indexOf(normTarget)
        if (exactIndex >= 0) {
            spokenNormalized.removeAt(exactIndex)
            matchedCount++
            WordMatch(originalWord = rawWord, matched = true)
        } else {
            // Soft umlaut fallback so slight STT variations stay encouraging
            val softTarget = foldGermanUmlauts(normTarget)
            val softIndex = spokenNormalized.indexOfFirst { foldGermanUmlauts(it) == softTarget }
            if (softIndex >= 0) {
                spokenNormalized.removeAt(softIndex)
                matchedCount++
                WordMatch(originalWord = rawWord, matched = true)
            } else {
                WordMatch(originalWord = rawWord, matched = false)
            }
        }
    }

    val total = targetTokens.size.coerceAtLeast(1)
    val recall = matchedCount.toFloat() / total.toFloat()
    val extraWords = (spokenNormalized.size - 1).coerceAtLeast(0)
    // Allow 1 stray STT filler word with no penalty; gently penalize long unrelated stuffing.
    val score = if (extraWords == 0) {
        (recall * 100f).toInt()
    } else {
        val totalSpoken = (matchedCount + extraWords).coerceAtLeast(1)
        val precision = matchedCount.toFloat() / totalSpoken.toFloat()
        val f1 = if (precision + recall > 0f) (2f * precision * recall) / (precision + recall) else 0f
        (f1 * 100f).toInt()
    }
    return SpokenEvaluation(
        words = matches,
        scorePercent = score.coerceIn(0, 100),
        matchedCount = matchedCount,
        totalCount = targetTokens.size
    )
}

private fun normalizeGerman(input: String): String {
    return input
        .lowercase(Locale.GERMAN)
        .replace("ß", "ss")
        .replace(Regex("[^a-zäöü0-9\\s]"), "")
        .trim()
}

private fun foldGermanUmlauts(input: String): String {
    return input
        .replace("ä", "ae")
        .replace("ö", "oe")
        .replace("ü", "ue")
}

class GermanSpeechRecognizer(context: Context) {
    private val appContext = context.applicationContext
    private val mainHandler = android.os.Handler(android.os.Looper.getMainLooper())
    private var recognizer: SpeechRecognizer? = null
    private var pendingStartRunnable: Runnable? = null
    private var pendingStopTimeoutRunnable: Runnable? = null
    private var lastPartialText: String = ""

    private val _state = MutableStateFlow<SpeechUiState>(SpeechUiState.Idle)
    val state: StateFlow<SpeechUiState> = _state.asStateFlow()

    val isAvailable: Boolean
        get() = runCatching { SpeechRecognizer.isRecognitionAvailable(appContext) }.getOrDefault(false)

    fun startListening() {
        if (!isAvailable) {
            _state.value = SpeechUiState.Error(
                "Speech-to-text is not available on this device. You can type or choose an option instead."
            )
            return
        }

        // Cancel any previous pending callbacks and give the audio HAL a short moment to release the mic.
        cancelPendingCallbacks()
        val hadActiveRecognizer = recognizer != null
        destroyInternal()
        lastPartialText = ""
        _state.value = SpeechUiState.Listening("")

        val startAction = Runnable {
            pendingStartRunnable = null
            runCatching {
                val sr = SpeechRecognizer.createSpeechRecognizer(appContext)
                recognizer = sr
                sr.setRecognitionListener(object : RecognitionListener {
                    override fun onReadyForSpeech(params: Bundle?) {
                        if (_state.value is SpeechUiState.Listening) {
                            _state.value = SpeechUiState.Listening(lastPartialText)
                        }
                    }

                    override fun onBeginningOfSpeech() {}
                    override fun onRmsChanged(rmsdB: Float) {}
                    override fun onBufferReceived(buffer: ByteArray?) {}
                    override fun onEndOfSpeech() {
                        scheduleStopFallback(delayMs = 2200L)
                    }

                    override fun onError(error: Int) {
                        cancelStopFallback()
                        val fallback = lastPartialText.trim()
                        if (fallback.isNotBlank() &&
                            (error == SpeechRecognizer.ERROR_NO_MATCH ||
                                error == SpeechRecognizer.ERROR_SPEECH_TIMEOUT ||
                                error == SpeechRecognizer.ERROR_CLIENT)
                        ) {
                            lastPartialText = ""
                            _state.value = SpeechUiState.Result(fallback)
                            return
                        }
                        val msg = when (error) {
                            SpeechRecognizer.ERROR_AUDIO ->
                                "Could not capture audio. Close other mic apps and try again."
                            SpeechRecognizer.ERROR_INSUFFICIENT_PERMISSIONS ->
                                "Microphone permission was denied."
                            SpeechRecognizer.ERROR_NETWORK, SpeechRecognizer.ERROR_NETWORK_TIMEOUT ->
                                "Slow connection — you can retry or type your answer instead."
                            SpeechRecognizer.ERROR_NO_MATCH, SpeechRecognizer.ERROR_SPEECH_TIMEOUT ->
                                "Did not hear clearly — speak closer to the mic and try again."
                            SpeechRecognizer.ERROR_RECOGNIZER_BUSY ->
                                "Microphone was busy — tap the mic once more in a second."
                            SpeechRecognizer.ERROR_LANGUAGE_NOT_SUPPORTED,
                            SpeechRecognizer.ERROR_LANGUAGE_UNAVAILABLE ->
                                "German speech pack is unavailable — install German in Google Speech settings or type."
                            SpeechRecognizer.ERROR_CLIENT ->
                                "Mic stopped early — tap again or type your German message."
                            else ->
                                "Speech recognizer is not ready — please try again."
                        }
                        _state.value = SpeechUiState.Error(msg)
                    }

                    override fun onResults(results: Bundle?) {
                        cancelStopFallback()
                        val candidates = results
                            ?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
                            .orEmpty()
                        val best = candidates.firstOrNull { it.isNotBlank() }?.trim()
                            ?: lastPartialText.trim()
                        lastPartialText = ""
                        if (best.isBlank()) {
                            _state.value = SpeechUiState.Error("No speech heard — please try speaking again.")
                        } else {
                            _state.value = SpeechUiState.Result(best)
                        }
                    }

                    override fun onPartialResults(partialResults: Bundle?) {
                        val partial = partialResults
                            ?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
                            ?.firstOrNull { it.isNotBlank() }
                            ?.trim()
                            .orEmpty()
                        if (partial.isNotBlank()) {
                            lastPartialText = partial
                            _state.value = SpeechUiState.Listening(partial)
                        }
                    }

                    override fun onEvent(eventType: Int, params: Bundle?) {}
                })

                val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
                    putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
                    putExtra(RecognizerIntent.EXTRA_LANGUAGE, "de-DE")
                    putExtra(RecognizerIntent.EXTRA_LANGUAGE_PREFERENCE, "de-DE")
                    putExtra(RecognizerIntent.EXTRA_ONLY_RETURN_LANGUAGE_PREFERENCE, false)
                    putExtra(RecognizerIntent.EXTRA_PARTIAL_RESULTS, true)
                    putExtra(RecognizerIntent.EXTRA_MAX_RESULTS, 3)
                    // Give learners generous pause time so sentences aren't cut off mid-thought.
                    putExtra(RecognizerIntent.EXTRA_SPEECH_INPUT_COMPLETE_SILENCE_LENGTH_MILLIS, 2800L)
                    putExtra(RecognizerIntent.EXTRA_SPEECH_INPUT_POSSIBLY_COMPLETE_SILENCE_LENGTH_MILLIS, 2200L)
                    putExtra(RecognizerIntent.EXTRA_SPEECH_INPUT_MINIMUM_LENGTH_MILLIS, 6000L)
                }
                sr.startListening(intent)
            }.onFailure {
                cancelStopFallback()
                _state.value = SpeechUiState.Error(
                    "Could not start microphone — please retry or type your answer."
                )
            }
        }

        if (hadActiveRecognizer) {
            pendingStartRunnable = startAction
            mainHandler.postDelayed(startAction, 140L)
        } else {
            startAction.run()
        }
    }

    fun stopListening() {
        if (_state.value !is SpeechUiState.Listening) return
        runCatching { recognizer?.stopListening() }
        // Guard against OEM recognizers that hang after stopListening() without firing onResults/onError.
        scheduleStopFallback(delayMs = 1500L)
    }

    fun reset() {
        cancelPendingCallbacks()
        lastPartialText = ""
        _state.value = SpeechUiState.Idle
    }

    /** Immediately stops and releases an active recognizer (e.g., when leaving a call screen). */
    fun cancelListening() {
        cancelPendingCallbacks()
        lastPartialText = ""
        destroyInternal()
        _state.value = SpeechUiState.Idle
    }

    private fun scheduleStopFallback(delayMs: Long) {
        cancelStopFallback()
        val fallbackRunnable = Runnable {
            pendingStopTimeoutRunnable = null
            if (_state.value is SpeechUiState.Listening) {
                val captured = lastPartialText.trim()
                lastPartialText = ""
                destroyInternal()
                if (captured.isNotBlank()) {
                    _state.value = SpeechUiState.Result(captured)
                } else {
                    _state.value = SpeechUiState.Error(
                        "No speech heard — tap the mic again or use the keyboard."
                    )
                }
            }
        }
        pendingStopTimeoutRunnable = fallbackRunnable
        mainHandler.postDelayed(fallbackRunnable, delayMs)
    }

    private fun cancelStopFallback() {
        pendingStopTimeoutRunnable?.let { mainHandler.removeCallbacks(it) }
        pendingStopTimeoutRunnable = null
    }

    private fun cancelPendingCallbacks() {
        pendingStartRunnable?.let { mainHandler.removeCallbacks(it) }
        pendingStartRunnable = null
        cancelStopFallback()
    }

    private fun destroyInternal() {
        runCatching { recognizer?.cancel() }
        runCatching { recognizer?.destroy() }
        recognizer = null
    }

    fun destroy() {
        cancelPendingCallbacks()
        lastPartialText = ""
        destroyInternal()
    }
}
