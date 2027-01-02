package com.example.audio

import android.content.Context
import android.media.AudioAttributes
import android.media.MediaPlayer
import android.media.PlaybackParams
import android.os.Build
import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import android.speech.tts.Voice
import android.util.Log
import com.example.data.course.DialogueLine
import com.example.data.course.Speaker
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File
import java.util.Locale
import java.util.UUID
import java.util.concurrent.atomic.AtomicInteger

private const val TAG = "GermanTtsManager"
private const val PREFS_NAME = "deutsch_danial_voice_prefs"
private const val KEY_CLOUD_VOICES = "cloud_voices_enabled"
private const val SLOW_PLAYBACK_SPEED = 0.72f

enum class TtsStatus {
    INITIALIZING,
    READY,
    NO_GERMAN_VOICE,
    ERROR
}

enum class VoiceSource {
    IDLE,
    LOADING_CLOUD,
    GEMINI_LIVE,
    GEMINI_CACHED,
    DEVICE_FALLBACK
}

class GermanTtsManager(context: Context) {
    private val appContext = context.applicationContext
    private val prefs = appContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    private val cloudCache = GeminiTtsCache(appContext)
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Main.immediate)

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

    private val _voiceSource = MutableStateFlow(VoiceSource.IDLE)
    val voiceSource: StateFlow<VoiceSource> = _voiceSource.asStateFlow()

    private val _lastVoiceNotice = MutableStateFlow<String?>(null)
    val lastVoiceNotice: StateFlow<String?> = _lastVoiceNotice.asStateFlow()

    private val _cloudVoicesEnabled = MutableStateFlow(prefs.getBoolean(KEY_CLOUD_VOICES, true))
    val cloudVoicesEnabled: StateFlow<Boolean> = _cloudVoicesEnabled.asStateFlow()

    private val _cacheStats = MutableStateFlow(cloudCache.stats())
    val cacheStats: StateFlow<TtsCacheStats> = _cacheStats.asStateFlow()

    private var tts: TextToSpeech? = null
    private var mediaPlayer: MediaPlayer? = null
    private var playbackJob: Job? = null
    private val generation = AtomicInteger(0)

    private var speakerVoices: Map<Speaker, Voice> = emptyMap()
    private var speakerGenderMatched: Map<Speaker, Boolean> = emptyMap()
    private var currentDialogueQueue: List<DialogueLine> = emptyList()
    private var currentDialogueSlow: Boolean = false
    private var currentDialoguePointer: Int = -1
    private var dialogueRunId: String = ""
    private var consecutiveCloudTtsFailures: Int = 0
    private var cloudTtsDisabledForSession: Boolean = false

    init {
        tts = TextToSpeech(appContext) { result ->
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
                        scope.launch {
                            if (utteranceId != null && utteranceId.startsWith("dlg_${dialogueRunId}_")) {
                                advanceDialogue()
                            } else if (utteranceId != null && utteranceId.startsWith("single_")) {
                                clearActiveState()
                            }
                        }
                    }

                    @Deprecated("Deprecated in Java")
                    override fun onError(utteranceId: String?) {
                        scope.launch {
                            if (utteranceId != null && utteranceId.startsWith("dlg_${dialogueRunId}_")) {
                                advanceDialogue()
                            } else {
                                clearActiveState()
                            }
                        }
                    }
                })
            } else {
                _status.value = TtsStatus.ERROR
            }
        }
    }

    private enum class VoiceGender { FEMALE, MALE, UNKNOWN }

    private fun classifyGermanVoiceGender(voice: Voice): VoiceGender {
        val name = voice.name.lowercase(Locale.ROOT)
        // Check verified female tokens FIRST so "female" never matches "male".
        val femaleTokens = listOf(
            "female", "woman", "frau", "girl",
            "nfh", "gfg", "sfg", "dfd", "def",
            "anna", "petra", "katja", "vicki", "marlene", "hedda",
            "karen", "elena", "laura", "julia", "amala", "gisela",
            "klarissa", "louisa", "maja", "seraphina", "tanja", "fiona"
        )
        if (femaleTokens.any { token ->
                Regex("(^|[^a-z])${Regex.escape(token)}([^a-z]|$)").containsMatchIn(name) ||
                    (token.length >= 4 && name.contains(token))
            }
        ) {
            return VoiceGender.FEMALE
        }

        // Verified Google Android TTS German male codes: dea, deb, deg, dee, ded
        val maleTokens = listOf(
            "male", "man", "mann", "boy",
            "dea", "deb", "deg", "dee", "ded",
            "hans", "markus", "stefan", "conrad", "florian", "bernd",
            "christoph", "kasper", "killian", "klaus", "daniel",
            "lukas", "jonas", "max", "felix", "martin", "thomas"
        )
        if (maleTokens.any { token ->
                Regex("(^|[^a-z])${Regex.escape(token)}([^a-z]|$)").containsMatchIn(name) ||
                    (token.length >= 4 && name.contains(token))
            }
        ) {
            return VoiceGender.MALE
        }
        return VoiceGender.UNKNOWN
    }

    private fun assignCharacterVoices(engine: TextToSpeech) {
        val germanVoices = runCatching {
            engine.voices?.filter { it.locale.language.equals("de", ignoreCase = true) }
        }.getOrNull().orEmpty()

        if (germanVoices.isEmpty()) return

        // Prefer offline local voices first, then highest quality, so playback is instant and natural.
        val sortedVoices = germanVoices.sortedWith(
            compareBy<Voice> { it.isNetworkConnectionRequired }
                .thenByDescending { it.quality }
        )

        val femaleVoices = sortedVoices.filter { classifyGermanVoiceGender(it) == VoiceGender.FEMALE }
        val maleVoices = sortedVoices.filter { classifyGermanVoiceGender(it) == VoiceGender.MALE }
        val unknownVoices = sortedVoices.filter { classifyGermanVoiceGender(it) == VoiceGender.UNKNOWN }

        fun pickDistinct(pool: List<Voice>, index: Int): Voice? =
            if (pool.isNotEmpty()) pool[index % pool.size] else null

        val saraVoice = pickDistinct(femaleVoices, 0) ?: unknownVoices.firstOrNull()
        val lenaVoice = pickDistinct(femaleVoices, 1) ?: pickDistinct(femaleVoices, 0) ?: unknownVoices.getOrNull(1) ?: saraVoice

        val aliVoice = pickDistinct(maleVoices, 0) ?: unknownVoices.firstOrNull()
        val weberVoice = pickDistinct(maleVoices, 1) ?: pickDistinct(maleVoices, 0) ?: aliVoice
        val omarVoice = pickDistinct(maleVoices, 2) ?: pickDistinct(maleVoices, 0) ?: aliVoice
        val brunoVoice = pickDistinct(maleVoices, 3) ?: pickDistinct(maleVoices, 1) ?: pickDistinct(maleVoices, 0) ?: aliVoice

        val resolved = mutableMapOf<Speaker, Voice>()
        val matched = mutableMapOf<Speaker, Boolean>()

        fun register(speaker: Speaker, chosen: Voice?, hasMatchingGender: Boolean) {
            val finalVoice = chosen ?: sortedVoices.first()
            resolved[speaker] = finalVoice
            matched[speaker] = hasMatchingGender && chosen != null
        }

        register(Speaker.SARA, saraVoice, femaleVoices.isNotEmpty())
        register(Speaker.LENA, lenaVoice, femaleVoices.isNotEmpty())
        register(Speaker.ALI, aliVoice, maleVoices.isNotEmpty())
        register(Speaker.HERR_WEBER, weberVoice, maleVoices.isNotEmpty())
        register(Speaker.OMAR, omarVoice, maleVoices.isNotEmpty())
        register(Speaker.BRUNO, brunoVoice, maleVoices.isNotEmpty())

        speakerVoices = resolved
        speakerGenderMatched = matched
    }

    fun setCloudVoicesEnabled(enabled: Boolean) {
        _cloudVoicesEnabled.value = enabled
        prefs.edit().putBoolean(KEY_CLOUD_VOICES, enabled).apply()
        if (!enabled) {
            _lastVoiceNotice.value = null
        }
    }

    fun clearVoiceNotice() {
        _lastVoiceNotice.value = null
    }

    fun refreshCacheStats() {
        scope.launch {
            _cacheStats.value = withContext(Dispatchers.IO) { cloudCache.stats() }
        }
    }

    fun clearVoiceCache() {
        stop()
        scope.launch {
            _cacheStats.value = withContext(Dispatchers.IO) { cloudCache.clearCache() }
            _lastVoiceNotice.value = "Voice cache cleared."
        }
    }

    fun speak(
        text: String,
        speaker: Speaker = Speaker.SARA,
        slow: Boolean = false,
        tag: String = text
    ) {
        val clean = text.trim()
        if (clean.isEmpty()) return

        stopInternal()
        val gen = generation.incrementAndGet()
        currentDialogueQueue = emptyList()
        currentDialoguePointer = -1
        _activeDialogueIndex.value = null
        _activeUtteranceTag.value = tag
        _activeSpeaker.value = speaker
        _lastVoiceNotice.value = null

        playTextWithCloudOrFallback(
            text = clean,
            speaker = speaker,
            slow = slow,
            isDialogueLine = false,
            dialogueLineIndex = -1,
            gen = gen
        )
    }

    fun playDialogue(lines: List<DialogueLine>, slow: Boolean = false, startIndex: Int = 0) {
        if (lines.isEmpty()) return
        stopInternal()
        generation.incrementAndGet()
        dialogueRunId = UUID.randomUUID().toString().take(8)
        currentDialogueQueue = lines
        currentDialogueSlow = slow
        currentDialoguePointer = startIndex - 1
        _activeUtteranceTag.value = if (slow) "dialogue_slow" else "dialogue_normal"
        _lastVoiceNotice.value = null
        advanceDialogue()
    }

    private fun advanceDialogue() {
        val next = currentDialoguePointer + 1
        if (next >= currentDialogueQueue.size) {
            clearActiveState()
            return
        }
        val gen = generation.incrementAndGet()
        currentDialoguePointer = next
        val line = currentDialogueQueue[next]
        _activeDialogueIndex.value = next
        _activeSpeaker.value = line.speaker

        playTextWithCloudOrFallback(
            text = line.german,
            speaker = line.speaker,
            slow = currentDialogueSlow,
            isDialogueLine = true,
            dialogueLineIndex = next,
            gen = gen
        )
    }

    private fun playTextWithCloudOrFallback(
        text: String,
        speaker: Speaker,
        slow: Boolean,
        isDialogueLine: Boolean,
        dialogueLineIndex: Int,
        gen: Int
    ) {
        if (!_cloudVoicesEnabled.value || cloudTtsDisabledForSession) {
            speakWithDeviceTts(text, speaker, slow, isDialogueLine, dialogueLineIndex, gen)
            return
        }

        // Fast path: play immediately from persistent cache without waiting on a coroutine hop.
        val cachedFile = cloudCache.getCachedFile(text, speaker)
        if (cachedFile != null) {
            _voiceSource.value = VoiceSource.GEMINI_CACHED
            playAudioFile(
                file = cachedFile,
                text = text,
                speaker = speaker,
                slow = slow,
                fromCache = true,
                isDialogueLine = isDialogueLine,
                dialogueLineIndex = dialogueLineIndex,
                gen = gen
            )
            return
        }

        _voiceSource.value = VoiceSource.LOADING_CLOUD
        _isSpeaking.value = false
        playbackJob = scope.launch {
            try {
                val result = cloudCache.getOrSynthesize(text, speaker)
                if (gen != generation.get()) return@launch
                when (result) {
                    is CloudTtsResult.Success -> {
                        consecutiveCloudTtsFailures = 0
                        _cacheStats.value = withContext(Dispatchers.IO) { cloudCache.stats() }
                        _voiceSource.value = if (result.fromCache) VoiceSource.GEMINI_CACHED else VoiceSource.GEMINI_LIVE
                        playAudioFile(
                            file = result.file,
                            text = text,
                            speaker = speaker,
                            slow = slow,
                            fromCache = result.fromCache,
                            isDialogueLine = isDialogueLine,
                            dialogueLineIndex = dialogueLineIndex,
                            gen = gen
                        )
                    }
                    is CloudTtsResult.Error -> {
                        val lower = result.message.lowercase(Locale.ROOT)
                        consecutiveCloudTtsFailures += 1
                        if ("403" in lower || "app check" in lower || "401" in lower || consecutiveCloudTtsFailures >= 2) {
                            cloudTtsDisabledForSession = true
                            Log.w(TAG, "Cloud TTS circuit breaker tripped — using instant device German voice.")
                        }
                        _lastVoiceNotice.value = result.message
                        speakWithDeviceTts(text, speaker, slow, isDialogueLine, dialogueLineIndex, gen)
                    }
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                if (gen != generation.get()) return@launch
                consecutiveCloudTtsFailures += 1
                if (consecutiveCloudTtsFailures >= 2) cloudTtsDisabledForSession = true
                Log.e(TAG, "Unexpected voice playback error", e)
                _lastVoiceNotice.value = "Cloud voice error — using phone voice."
                speakWithDeviceTts(text, speaker, slow, isDialogueLine, dialogueLineIndex, gen)
            }
        }
    }

    private fun playAudioFile(
        file: File,
        text: String,
        speaker: Speaker,
        slow: Boolean,
        fromCache: Boolean,
        isDialogueLine: Boolean,
        dialogueLineIndex: Int,
        gen: Int
    ) {
        releaseMediaPlayer()
        val player = MediaPlayer()
        mediaPlayer = player
        runCatching {
            player.setAudioAttributes(
                AudioAttributes.Builder()
                    .setContentType(AudioAttributes.CONTENT_TYPE_SPEECH)
                    .setUsage(AudioAttributes.USAGE_MEDIA)
                    .build()
            )
            player.setDataSource(file.absolutePath)
            player.setOnPreparedListener { mp ->
                if (gen != generation.get()) {
                    releaseMediaPlayer()
                    return@setOnPreparedListener
                }
                if (slow && Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                    runCatching {
                        val params = PlaybackParams().setSpeed(SLOW_PLAYBACK_SPEED).setPitch(1.0f)
                        mp.playbackParams = params
                    }
                }
                _voiceSource.value = if (fromCache) VoiceSource.GEMINI_CACHED else VoiceSource.GEMINI_LIVE
                _isSpeaking.value = true
                mp.start()
            }
            player.setOnCompletionListener {
                if (gen != generation.get()) return@setOnCompletionListener
                releaseMediaPlayer()
                if (isDialogueLine) {
                    advanceDialogue()
                } else {
                    clearActiveState()
                }
            }
            player.setOnErrorListener { _, what, extra ->
                Log.w(TAG, "MediaPlayer error what=$what extra=$extra for ${file.name}")
                if (gen != generation.get()) return@setOnErrorListener true
                releaseMediaPlayer()
                cloudCache.deleteFile(file)
                refreshCacheStats()
                _lastVoiceNotice.value = "Audio clip error — using phone voice."
                speakWithDeviceTts(text, speaker, slow, isDialogueLine, dialogueLineIndex, gen)
                true
            }
            player.prepareAsync()
        }.onFailure { e ->
            Log.w(TAG, "Failed to prepare MediaPlayer for ${file.name}", e)
            releaseMediaPlayer()
            cloudCache.deleteFile(file)
            refreshCacheStats()
            _lastVoiceNotice.value = "Audio playback failed — using phone voice."
            speakWithDeviceTts(text, speaker, slow, isDialogueLine, dialogueLineIndex, gen)
        }
    }

    private fun speakWithDeviceTts(
        text: String,
        speaker: Speaker,
        slow: Boolean,
        isDialogueLine: Boolean,
        dialogueLineIndex: Int,
        gen: Int
    ) {
        if (gen != generation.get()) return
        val engine = tts
        if (engine == null || _status.value == TtsStatus.ERROR || _status.value == TtsStatus.INITIALIZING) {
            if (_status.value == TtsStatus.ERROR) {
                _lastVoiceNotice.value = "No German voice available on this device."
            }
            clearActiveState()
            return
        }

        val baseRate = if (slow) 0.64f else 0.96f
        val genderMatched = speakerGenderMatched[speaker] == true
        val effectivePitch = when {
            genderMatched -> speaker.pitch
            speaker.isFemale -> (speaker.pitch * 1.12f).coerceIn(1.05f, 1.22f)
            else -> (speaker.pitch * 0.86f).coerceIn(0.75f, 0.92f)
        }
        engine.setPitch(effectivePitch)
        engine.setSpeechRate((baseRate * speaker.rateFactor).coerceIn(0.45f, 1.35f))
        speakerVoices[speaker]?.let { runCatching { engine.voice = it } }

        val uttId = if (isDialogueLine) {
            "dlg_${dialogueRunId}_$dialogueLineIndex"
        } else {
            "single_${UUID.randomUUID()}"
        }
        _voiceSource.value = VoiceSource.DEVICE_FALLBACK
        _activeSpeaker.value = speaker
        _isSpeaking.value = true
        engine.speak(text, TextToSpeech.QUEUE_FLUSH, Bundle(), uttId)
    }

    private fun releaseMediaPlayer() {
        val player = mediaPlayer
        mediaPlayer = null
        if (player != null) {
            runCatching {
                if (player.isPlaying) player.stop()
            }
            runCatching { player.release() }
        }
    }

    private fun stopInternal() {
        playbackJob?.cancel()
        playbackJob = null
        releaseMediaPlayer()
        tts?.stop()
    }

    private fun clearActiveState() {
        currentDialogueQueue = emptyList()
        currentDialoguePointer = -1
        _activeDialogueIndex.value = null
        _activeUtteranceTag.value = null
        _activeSpeaker.value = null
        _isSpeaking.value = false
        _voiceSource.value = VoiceSource.IDLE
    }

    fun stop() {
        generation.incrementAndGet()
        stopInternal()
        clearActiveState()
    }

    fun shutdown() {
        generation.incrementAndGet()
        stopInternal()
        clearActiveState()
        scope.cancel()
        tts?.shutdown()
        tts = null
    }
}
