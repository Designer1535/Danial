package com.example.audio

import android.content.Context
import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import android.speech.tts.Voice
import com.example.data.course.DialogueLine
import com.example.data.course.Speaker
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.Locale
import java.util.UUID

enum class TtsStatus {
    INITIALIZING,
    READY,
    NO_GERMAN_VOICE,
    ERROR
}

class GermanTtsManager(context: Context) {
    private val _status = MutableStateFlow(TtsStatus.INITIALIZING)
    val status: StateFlow<TtsStatus> = _status.asStateFlow()

    private val _activeUtteranceTag = MutableStateFlow<String?>(null)
    val activeUtteranceTag: StateFlow<String?> = _activeUtteranceTag.asStateFlow()

    private val _activeDialogueIndex = MutableStateFlow<Int?>(null)
    val activeDialogueIndex: StateFlow<Int?> = _activeDialogueIndex.asStateFlow()

    private val _isSpeaking = MutableStateFlow(false)
    val isSpeaking: StateFlow<Boolean> = _isSpeaking.asStateFlow()

    private val _activeSpeaker = MutableStateFlow<Speaker?>(null)
    val activeSpeaker: StateFlow<Speaker?> = _activeSpeaker.asStateFlow()

    private var tts: TextToSpeech? = null
    private var speakerVoices: Map<Speaker, Voice> = emptyMap()
    private var currentDialogueQueue: List<DialogueLine> = emptyList()
    private var currentDialogueSlow: Boolean = false
    private var currentDialoguePointer: Int = -1
    private var dialogueRunId: String = ""

    init {
        tts = TextToSpeech(context.applicationContext) { result ->
            if (result == TextToSpeech.SUCCESS) {
                val engine = tts ?: return@TextToSpeech
                val langResult = engine.setLanguage(Locale.GERMAN)
                if (langResult == TextToSpeech.LANG_MISSING_DATA || langResult == TextToSpeech.LANG_NOT_SUPPORTED) {
                    _status.value = TtsStatus.NO_GERMAN_VOICE
                } else {
                    assignCharacterVoices(engine)
                    _status.value = TtsStatus.READY
                }
                engine.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                    override fun onStart(utteranceId: String?) {
                        _isSpeaking.value = true
                    }

                    override fun onDone(utteranceId: String?) {
                        if (utteranceId != null && utteranceId.startsWith("dlg_${dialogueRunId}_")) {
                            advanceDialogue()
                        } else {
                            _isSpeaking.value = false
                            _activeSpeaker.value = null
                            _activeUtteranceTag.value = null
                        }
                    }

                    @Deprecated("Deprecated in Java")
                    override fun onError(utteranceId: String?) {
                        _isSpeaking.value = false
                        _activeSpeaker.value = null
                        _activeUtteranceTag.value = null
                        _activeDialogueIndex.value = null
                    }
                })
            } else {
                _status.value = TtsStatus.ERROR
            }
        }
    }

    private fun assignCharacterVoices(engine: TextToSpeech) {
        val germanVoices = runCatching {
            engine.voices?.filter { it.locale.language.equals("de", ignoreCase = true) }
        }.getOrNull().orEmpty()

        if (germanVoices.isEmpty()) return

        val femaleHints = listOf("female", "anna", "petra", "katja", "vicki", "sfg", "deg", "dea", "dfd")
        val maleHints = listOf("male", "hans", "markus", "stefan", "conrad", "dee", "deb", "ded")

        val saraVoice = germanVoices.firstOrNull { v ->
            femaleHints.any { v.name.lowercase(Locale.ROOT).contains(it) }
        } ?: germanVoices.first()

        val remaining = germanVoices.filter { it.name != saraVoice.name }
        val aliVoice = remaining.firstOrNull { v ->
            maleHints.any { v.name.lowercase(Locale.ROOT).contains(it) }
        } ?: remaining.firstOrNull() ?: saraVoice

        val weberVoice = remaining.firstOrNull { v ->
            v.name != aliVoice.name && maleHints.any { v.name.lowercase(Locale.ROOT).contains(it) }
        } ?: remaining.firstOrNull { it.name != aliVoice.name } ?: aliVoice

        speakerVoices = mapOf(
            Speaker.SARA to saraVoice,
            Speaker.ALI to aliVoice,
            Speaker.HERR_WEBER to weberVoice
        )
    }

    fun speak(
        text: String,
        speaker: Speaker = Speaker.SARA,
        slow: Boolean = false,
        tag: String = text
    ) {
        val engine = tts ?: return
        if (_status.value == TtsStatus.ERROR || _status.value == TtsStatus.INITIALIZING) return

        currentDialogueQueue = emptyList()
        currentDialoguePointer = -1
        _activeDialogueIndex.value = null

        val baseRate = if (slow) 0.62f else 0.96f
        engine.setPitch(speaker.pitch)
        engine.setSpeechRate((baseRate * speaker.rateFactor).coerceIn(0.45f, 1.35f))
        speakerVoices[speaker]?.let { runCatching { engine.voice = it } }

        val uttId = "single_${UUID.randomUUID()}"
        _activeUtteranceTag.value = tag
        _activeSpeaker.value = speaker
        _isSpeaking.value = true
        val params = Bundle()
        engine.speak(text, TextToSpeech.QUEUE_FLUSH, params, uttId)
    }

    fun playDialogue(lines: List<DialogueLine>, slow: Boolean = false, startIndex: Int = 0) {
        if (lines.isEmpty()) return
        val engine = tts ?: return
        if (_status.value == TtsStatus.ERROR || _status.value == TtsStatus.INITIALIZING) return

        engine.stop()
        dialogueRunId = UUID.randomUUID().toString().take(8)
        currentDialogueQueue = lines
        currentDialogueSlow = slow
        currentDialoguePointer = startIndex - 1
        _activeUtteranceTag.value = if (slow) "dialogue_slow" else "dialogue_normal"
        advanceDialogue()
    }

    private fun advanceDialogue() {
        val engine = tts ?: return
        val next = currentDialoguePointer + 1
        if (next >= currentDialogueQueue.size) {
            _activeDialogueIndex.value = null
            _activeUtteranceTag.value = null
            _activeSpeaker.value = null
            _isSpeaking.value = false
            return
        }
        currentDialoguePointer = next
        val line = currentDialogueQueue[next]
        _activeDialogueIndex.value = next
        _activeSpeaker.value = line.speaker
        _isSpeaking.value = true

        val baseRate = if (currentDialogueSlow) 0.62f else 0.96f
        engine.setPitch(line.speaker.pitch)
        engine.setSpeechRate((baseRate * line.speaker.rateFactor).coerceIn(0.45f, 1.35f))
        speakerVoices[line.speaker]?.let { runCatching { engine.voice = it } }

        val uttId = "dlg_${dialogueRunId}_$next"
        engine.speak(line.german, TextToSpeech.QUEUE_FLUSH, Bundle(), uttId)
    }

    fun stop() {
        currentDialogueQueue = emptyList()
        currentDialoguePointer = -1
        _activeDialogueIndex.value = null
        _activeUtteranceTag.value = null
        _activeSpeaker.value = null
        _isSpeaking.value = false
        tts?.stop()
    }

    fun shutdown() {
        stop()
        tts?.shutdown()
        tts = null
    }
}
