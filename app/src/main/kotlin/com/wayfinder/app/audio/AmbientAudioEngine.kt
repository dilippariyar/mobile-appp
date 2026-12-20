package com.wayfinder.app.audio

import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioTrack
import kotlin.math.PI
import kotlin.math.sin

/**
 * Generates gentle, offline ambient acoustic chord tones via Android AudioTrack.
 * Zero external files or network access needed.
 */
class AmbientAudioEngine {
    private var track: AudioTrack? = null
    @Volatile private var playing = false
    private var worker: Thread? = null
    @Volatile private var currentVolume = 0.7f
    @Volatile private var currentFreq = 261.63
    @Volatile private var currentSpeed = 1.0f

    fun setVolume(volume: Float) {
        currentVolume = volume.coerceIn(0f, 1f)
    }

    fun setSpeed(speed: Float) {
        currentSpeed = speed.coerceIn(0.5f, 2.0f)
    }

    fun start(baseFreqHz: Double, volume: Float = currentVolume, speed: Float = currentSpeed) {
        stop()
        currentFreq = baseFreqHz
        currentVolume = volume.coerceIn(0f, 1f)
        currentSpeed = speed.coerceIn(0.5f, 2.0f)
        playing = true

        val sampleRate = 22050
        val minBuf = AudioTrack.getMinBufferSize(
            sampleRate,
            AudioFormat.CHANNEL_OUT_MONO,
            AudioFormat.ENCODING_PCM_16BIT
        ).coerceAtLeast(2048)

        val audioTrack = try {
            AudioTrack.Builder()
                .setAudioAttributes(
                    AudioAttributes.Builder()
                        .setUsage(AudioAttributes.USAGE_MEDIA)
                        .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                        .build()
                )
                .setAudioFormat(
                    AudioFormat.Builder()
                        .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                        .setSampleRate(sampleRate)
                        .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                        .build()
                )
                .setBufferSizeInBytes(minBuf * 2)
                .setTransferMode(AudioTrack.MODE_STREAM)
                .build()
        } catch (_: Exception) {
            playing = false
            return
        }

        track = audioTrack
        try {
            audioTrack.play()
        } catch (_: Exception) {
            stop()
            return
        }

        worker = Thread {
            val chunk = ShortArray(1024)
            var sampleIndex = 0L
            while (playing) {
                val freq = currentFreq
                val vol = currentVolume
                val spd = currentSpeed
                val beatCycle = (sampleRate * 4.0 / spd).coerceAtLeast(1000.0)
                for (i in chunk.indices) {
                    val t = sampleIndex.toDouble() / sampleRate
                    val env = 0.55 + 0.45 * sin(2.0 * PI * sampleIndex / beatCycle)
                    val chord = (
                        sin(2.0 * PI * freq * t) * 0.45 +
                            sin(2.0 * PI * (freq * 1.25) * t) * 0.30 +
                            sin(2.0 * PI * (freq * 1.50) * t) * 0.25
                        )
                    val sample = (chord * env * vol * 0.22 * Short.MAX_VALUE).toInt()
                        .coerceIn(Short.MIN_VALUE.toInt(), Short.MAX_VALUE.toInt())
                    chunk[i] = sample.toShort()
                    sampleIndex++
                }
                try {
                    audioTrack.write(chunk, 0, chunk.size)
                } catch (_: Exception) {
                    break
                }
            }
        }.apply {
            isDaemon = true
            start()
        }
    }

    fun stop() {
        playing = false
        val t = worker
        worker = null
        try {
            t?.join(150)
        } catch (_: Exception) {
        }
        val audio = track
        track = null
        try {
            audio?.pause()
            audio?.flush()
            audio?.release()
        } catch (_: Exception) {
        }
    }
}
