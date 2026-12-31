package com.example.audio

import android.media.AudioManager
import android.media.ToneGenerator

class AppSoundEffects {
    private var toneGenerator: ToneGenerator? = runCatching {
        ToneGenerator(AudioManager.STREAM_MUSIC, 45)
    }.getOrNull()

    fun playCorrect() {
        runCatching {
            toneGenerator?.startTone(ToneGenerator.TONE_PROP_ACK, 120)
        }
    }

    fun playWrong() {
        runCatching {
            toneGenerator?.startTone(ToneGenerator.TONE_PROP_NACK, 150)
        }
    }

    fun playCelebrate() {
        runCatching {
            toneGenerator?.startTone(ToneGenerator.TONE_PROP_BEEP2, 240)
        }
    }

    fun release() {
        runCatching {
            toneGenerator?.release()
        }
        toneGenerator = null
    }
}
