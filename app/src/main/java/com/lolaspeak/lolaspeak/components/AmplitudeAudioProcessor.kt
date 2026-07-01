package com.lolaspeak.lolaspeak.components

import androidx.media3.common.audio.AudioProcessor
import androidx.media3.common.audio.BaseAudioProcessor
import java.nio.ByteBuffer
import java.nio.ByteOrder
import kotlin.math.abs

class AmplitudeAudioProcessor : BaseAudioProcessor() {
    @Volatile
    var currentAmplitude: Int = 0
        private set

    override fun onConfigure(inputAudioFormat: AudioProcessor.AudioFormat): AudioProcessor.AudioFormat {
        if (inputAudioFormat.encoding != 2) {
            throw AudioProcessor.UnhandledAudioFormatException(
                "Unsupported encoding: ${inputAudioFormat.encoding}",
                inputAudioFormat,
            )
        }
        if (inputAudioFormat.channelCount == 0) {
            throw AudioProcessor.UnhandledAudioFormatException(
                "Invalid channel count: ${inputAudioFormat.channelCount}",
                inputAudioFormat,
            )
        }
        return inputAudioFormat
    }

    override fun queueInput(inputBuffer: ByteBuffer) {
        val position = inputBuffer.position()
        val limit = inputBuffer.limit()
        val remaining = inputBuffer.remaining()
        inputBuffer.order(ByteOrder.LITTLE_ENDIAN)
        var maxAmplitude = 0
        while (inputBuffer.remaining() >= 2) {
            maxAmplitude = maxOf(maxAmplitude, abs(inputBuffer.short.toInt()))
        }
        currentAmplitude = maxAmplitude
        inputBuffer.position(position)
        inputBuffer.limit(limit)
        if (remaining > 0) {
            replaceOutputBuffer(remaining).apply {
                put(inputBuffer)
                flip()
            }
        } else if (remaining == 0) {
            replaceOutputBuffer(0).flip()
        }
    }

    override fun onFlush() {
        super.onFlush()
        currentAmplitude = 0
    }

    override fun onReset() {
        super.onReset()
        currentAmplitude = 0
    }
}
