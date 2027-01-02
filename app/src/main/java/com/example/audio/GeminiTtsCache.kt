package com.example.audio

import android.content.Context
import android.util.Log
import com.example.data.course.Speaker
import com.google.firebase.Firebase
import com.google.firebase.ai.GenerativeModel
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.InlineDataPart
import com.google.firebase.ai.type.PublicPreviewAPI
import com.google.firebase.ai.type.ResponseModality
import com.google.firebase.ai.type.SpeechConfig
import com.google.firebase.ai.type.Voice
import com.google.firebase.ai.type.generationConfig
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeout
import java.io.ByteArrayOutputStream
import java.io.File
import java.nio.ByteBuffer
import java.nio.ByteOrder
import java.security.MessageDigest
import java.util.Locale
import java.util.concurrent.ConcurrentHashMap

private const val TAG = "GeminiTtsCache"
private const val TTS_MODEL_NAME = "gemini-3.1-flash-tts-preview"
private const val TTS_TIMEOUT_MS = 18_000L
private const val MAX_CACHE_BYTES = 25L * 1024L * 1024L // 25 MB cap
private const val DEFAULT_PCM_SAMPLE_RATE = 24_000

data class TtsCacheStats(
    val fileCount: Int,
    val totalBytes: Long
) {
    val totalKb: Long get() = (totalBytes + 1023L) / 1024L
}

sealed interface CloudTtsResult {
    data class Success(val file: File, val fromCache: Boolean) : CloudTtsResult
    data class Error(val message: String) : CloudTtsResult
}

/**
 * Generates expressive German character voices using Firebase AI Logic
 * (`gemini-3.1-flash-tts-preview`) with persistent disk caching.
 * Raw PCM outputs are automatically wrapped in a valid RIFF/WAV header so
 * Android's MediaPlayer can play them reliably (including variable slow speed).
 */
class GeminiTtsCache(context: Context) {
    private val cacheDir = File(context.applicationContext.filesDir, "tts_cache").apply {
        if (!exists()) mkdirs()
    }

    // Lazily create one fixed-voice GenerativeModel per character.
    private val modelsBySpeaker = ConcurrentHashMap<Speaker, GenerativeModel>()

    @OptIn(PublicPreviewAPI::class)
    private fun modelFor(speaker: Speaker): GenerativeModel =
        modelsBySpeaker.getOrPut(speaker) {
            Firebase.ai.generativeModel(
                modelName = TTS_MODEL_NAME,
                generationConfig = generationConfig {
                    responseModalities = listOf(ResponseModality.AUDIO)
                    speechConfig = SpeechConfig(
                        voice = Voice(voiceName = speaker.geminiVoiceName),
                        languageCode = "de-DE"
                    )
                }
            )
        }

    fun getCachedFile(text: String, speaker: Speaker): File? {
        val clean = text.trim()
        if (clean.isEmpty()) return null
        val key = cacheKey(clean, speaker)
        val extensions = listOf("wav", "mp3", "ogg", "flac")
        return extensions
            .map { File(cacheDir, "$key.$it") }
            .firstOrNull { it.exists() && it.length() > 44L }
            ?.also { it.setLastModified(System.currentTimeMillis()) }
    }

    suspend fun getOrSynthesize(text: String, speaker: Speaker): CloudTtsResult =
        withContext(Dispatchers.IO) {
            val clean = text.trim()
            if (clean.isEmpty()) {
                return@withContext CloudTtsResult.Error("Empty text cannot be spoken.")
            }

            getCachedFile(clean, speaker)?.let { cached ->
                return@withContext CloudTtsResult.Success(cached, fromCache = true)
            }

            try {
                val prompt = "Read this German text aloud clearly and naturally, without adding extra words: $clean"
                val response = withTimeout(TTS_TIMEOUT_MS) {
                    modelFor(speaker).generateContent(prompt)
                }

                val audioPart = response.candidates
                    .firstOrNull()
                    ?.content
                    ?.parts
                    ?.filterIsInstance<InlineDataPart>()
                    ?.firstOrNull { part ->
                        part.inlineData.isNotEmpty() &&
                            (part.mimeType.startsWith("audio/", ignoreCase = true) || part.mimeType.isBlank())
                    }

                if (audioPart == null || audioPart.inlineData.isEmpty()) {
                    Log.w(TAG, "No audio inlineData returned by $TTS_MODEL_NAME for ${speaker.displayName}")
                    return@withContext CloudTtsResult.Error("Cloud voice returned empty audio — using phone voice.")
                }

                val savedFile = writeAudioToCache(
                    key = cacheKey(clean, speaker),
                    rawBytes = audioPart.inlineData,
                    mimeType = audioPart.mimeType
                )
                enforceCacheLimit()
                CloudTtsResult.Success(savedFile, fromCache = false)
            } catch (e: TimeoutCancellationException) {
                Log.w(TAG, "Gemini TTS timed out after ${TTS_TIMEOUT_MS}ms", e)
                CloudTtsResult.Error("Cloud voice timed out — using phone voice.")
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Gemini TTS failed for ${speaker.displayName}", e)
                val brief = e.localizedMessage?.take(90)?.takeIf { it.isNotBlank() }
                    ?: "Cloud voice unavailable"
                CloudTtsResult.Error("$brief — using phone voice.")
            }
        }

    fun deleteFile(file: File) {
        runCatching { if (file.exists()) file.delete() }
    }

    fun stats(): TtsCacheStats {
        val files = cacheDir.listFiles()?.filter { it.isFile }.orEmpty()
        return TtsCacheStats(
            fileCount = files.size,
            totalBytes = files.sumOf { it.length() }
        )
    }

    fun clearCache(): TtsCacheStats {
        cacheDir.listFiles()?.forEach { f ->
            if (f.isFile) runCatching { f.delete() }
        }
        return stats()
    }

    private fun writeAudioToCache(key: String, rawBytes: ByteArray, mimeType: String): File {
        val lowerMime = mimeType.lowercase(Locale.ROOT)
        val (bytesToWrite, ext) = when {
            startsWithAscii(rawBytes, "RIFF") -> rawBytes to "wav"
            startsWithAscii(rawBytes, "OggS") -> rawBytes to "ogg"
            startsWithAscii(rawBytes, "fLaC") -> rawBytes to "flac"
            startsWithAscii(rawBytes, "ID3") || isMp3SyncFrame(rawBytes) -> rawBytes to "mp3"
            lowerMime.contains("mpeg") || lowerMime.contains("mp3") -> rawBytes to "mp3"
            lowerMime.contains("ogg") -> rawBytes to "ogg"
            else -> {
                val sampleRate = parseSampleRate(lowerMime)
                wrapPcm16MonoAsWav(rawBytes, sampleRate) to "wav"
            }
        }

        val target = File(cacheDir, "$key.$ext")
        val tmp = File(cacheDir, "$key.$ext.tmp")
        tmp.writeBytes(bytesToWrite)
        if (!tmp.renameTo(target)) {
            target.writeBytes(bytesToWrite)
            tmp.delete()
        }
        return target
    }

    private fun enforceCacheLimit() {
        val files = cacheDir.listFiles()?.filter { it.isFile && !it.name.endsWith(".tmp") } ?: return
        var total = files.sumOf { it.length() }
        if (total <= MAX_CACHE_BYTES) return
        val oldestFirst = files.sortedBy { it.lastModified() }
        for (f in oldestFirst) {
            if (total <= MAX_CACHE_BYTES) break
            val len = f.length()
            if (runCatching { f.delete() }.getOrDefault(false)) {
                total -= len
            }
        }
    }

    private fun cacheKey(text: String, speaker: Speaker): String {
        val payload = "${TTS_MODEL_NAME}|${speaker.geminiVoiceName}|de-DE|$text"
        val digest = MessageDigest.getInstance("SHA-256").digest(payload.toByteArray(Charsets.UTF_8))
        return digest.joinToString("") { "%02x".format(it) }.take(32)
    }

    private fun parseSampleRate(lowerMime: String): Int {
        val match = Regex("rate=(\\d+)").find(lowerMime) ?: return DEFAULT_PCM_SAMPLE_RATE
        return match.groupValues[1].toIntOrNull()?.takeIf { it in 8_000..48_000 }
            ?: DEFAULT_PCM_SAMPLE_RATE
    }

    private fun startsWithAscii(bytes: ByteArray, prefix: String): Boolean {
        if (bytes.size < prefix.length) return false
        for (i in prefix.indices) {
            if (bytes[i] != prefix[i].code.toByte()) return false
        }
        return true
    }

    private fun isMp3SyncFrame(bytes: ByteArray): Boolean {
        if (bytes.size < 2) return false
        val b0 = bytes[0].toInt() and 0xFF
        val b1 = bytes[1].toInt() and 0xFF
        return b0 == 0xFF && (b1 and 0xE0) == 0xE0
    }

    private fun wrapPcm16MonoAsWav(pcm: ByteArray, sampleRate: Int): ByteArray {
        val channels = 1
        val bitsPerSample = 16
        val byteRate = sampleRate * channels * bitsPerSample / 8
        val blockAlign = channels * bitsPerSample / 8
        val dataSize = pcm.size
        val chunkSize = 36 + dataSize

        val header = ByteBuffer.allocate(44).order(ByteOrder.LITTLE_ENDIAN).apply {
            put('R'.code.toByte())
            put('I'.code.toByte())
            put('F'.code.toByte())
            put('F'.code.toByte())
            putInt(chunkSize)
            put('W'.code.toByte())
            put('A'.code.toByte())
            put('V'.code.toByte())
            put('E'.code.toByte())
            put('f'.code.toByte())
            put('m'.code.toByte())
            put('t'.code.toByte())
            put(' '.code.toByte())
            putInt(16) // PCM subchunk size
            putShort(1) // AudioFormat = PCM
            putShort(channels.toShort())
            putInt(sampleRate)
            putInt(byteRate)
            putShort(blockAlign.toShort())
            putShort(bitsPerSample.toShort())
            put('d'.code.toByte())
            put('a'.code.toByte())
            put('t'.code.toByte())
            put('a'.code.toByte())
            putInt(dataSize)
        }.array()

        return ByteArrayOutputStream(44 + dataSize).apply {
            write(header)
            write(pcm)
        }.toByteArray()
    }
}
