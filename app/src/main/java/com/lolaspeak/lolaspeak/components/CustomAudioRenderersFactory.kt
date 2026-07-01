package com.lolaspeak.lolaspeak.components

import android.content.Context
import android.os.Handler
import androidx.media3.common.audio.AudioProcessor
import androidx.media3.exoplayer.DefaultRenderersFactory
import androidx.media3.exoplayer.Renderer
import androidx.media3.exoplayer.audio.AudioRendererEventListener
import androidx.media3.exoplayer.audio.AudioSink
import androidx.media3.exoplayer.audio.DefaultAudioSink
import androidx.media3.exoplayer.audio.MediaCodecAudioRenderer
import androidx.media3.exoplayer.mediacodec.MediaCodecSelector

class CustomAudioRenderersFactory(
    private val appContext: Context,
    private val customAudioProcessors: Array<AudioProcessor>,
) : DefaultRenderersFactory(appContext) {

    override fun buildAudioRenderers(
        context: Context,
        extensionRendererMode: Int,
        mediaCodecSelector: MediaCodecSelector,
        enableDecoderFallback: Boolean,
        audioSink: AudioSink,
        eventHandler: Handler,
        eventListener: AudioRendererEventListener,
        out: ArrayList<Renderer>,
    ) {
        val sink = DefaultAudioSink.Builder(appContext)
            .setAudioProcessors(customAudioProcessors)
            .build()
        out.add(
            MediaCodecAudioRenderer(
                appContext,
                mediaCodecSelector,
                enableDecoderFallback,
                eventHandler,
                eventListener,
                sink,
            ),
        )
    }
}
