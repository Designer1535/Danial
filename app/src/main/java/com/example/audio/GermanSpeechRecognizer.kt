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
    val score = ((matchedCount * 100f) / total).toInt()
    return SpokenEvaluation(
        words = matches,
        scorePercent = score,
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
    private var recognizer: SpeechRecognizer? = null

    private val _state = MutableStateFlow<SpeechUiState>(SpeechUiState.Idle)
    val state: StateFlow<SpeechUiState> = _state.asStateFlow()

    val isAvailable: Boolean
        get() = SpeechRecognizer.isRecognitionAvailable(appContext)

    fun startListening() {
        if (!isAvailable) {
            _state.value = SpeechUiState.Error(
                "Is phone/emulator par speech-to-text service available nahi hai. Neeche sentence type karke bhi practice kar sakte hain."
            )
            return
        }

        destroy()
        val sr = SpeechRecognizer.createSpeechRecognizer(appContext)
        recognizer = sr
        sr.setRecognitionListener(object : RecognitionListener {
            override fun onReadyForSpeech(params: Bundle?) {
                _state.value = SpeechUiState.Listening("")
            }

            override fun onBeginningOfSpeech() {}
            override fun onRmsChanged(rmsdB: Float) {}
            override fun onBufferReceived(buffer: ByteArray?) {}
            override fun onEndOfSpeech() {}

            override fun onError(error: Int) {
                val msg = when (error) {
                    SpeechRecognizer.ERROR_AUDIO -> "Microphone audio record nahi hua. Dobara try karein."
                    SpeechRecognizer.ERROR_INSUFFICIENT_PERMISSIONS -> "Microphone ki ijazat nahi mili."
                    SpeechRecognizer.ERROR_NETWORK, SpeechRecognizer.ERROR_NETWORK_TIMEOUT ->
                        "Internet connection slow hai — ya offline typing se check karein."
                    SpeechRecognizer.ERROR_NO_MATCH, SpeechRecognizer.ERROR_SPEECH_TIMEOUT ->
                        "Awaz saaf nahi sunai di — thora qareeb bol kar dobara koshish karein."
                    else -> "Speech recognizer abhi tayar nahi — dobara koshish karein."
                }
                _state.value = SpeechUiState.Error(msg)
            }

            override fun onResults(results: Bundle?) {
                val text = results
                    ?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
                    ?.firstOrNull()
                    .orEmpty()
                if (text.isBlank()) {
                    _state.value = SpeechUiState.Error("Kuch alfaaz sunai nahi diye — dobara bolein.")
                } else {
                    _state.value = SpeechUiState.Result(text)
                }
            }

            override fun onPartialResults(partialResults: Bundle?) {
                val partial = partialResults
                    ?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
                    ?.firstOrNull()
                    .orEmpty()
                if (partial.isNotBlank()) {
                    _state.value = SpeechUiState.Listening(partial)
                }
            }

            override fun onEvent(eventType: Int, params: Bundle?) {}
        })

        val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
            putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
            putExtra(RecognizerIntent.EXTRA_LANGUAGE, "de-DE")
            putExtra(RecognizerIntent.EXTRA_LANGUAGE_PREFERENCE, "de-DE")
            putExtra(RecognizerIntent.EXTRA_PARTIAL_RESULTS, true)
            putExtra(RecognizerIntent.EXTRA_MAX_RESULTS, 1)
        }
        sr.startListening(intent)
        _state.value = SpeechUiState.Listening("")
    }

    fun stopListening() {
        recognizer?.stopListening()
    }

    fun reset() {
        _state.value = SpeechUiState.Idle
    }

    fun destroy() {
        recognizer?.destroy()
        recognizer = null
    }
}
