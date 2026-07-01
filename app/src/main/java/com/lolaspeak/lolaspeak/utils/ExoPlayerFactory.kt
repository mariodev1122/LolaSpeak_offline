package com.lolaspeak.lolaspeak.utils

import android.content.Context
import android.os.Build
import androidx.media3.exoplayer.DefaultRenderersFactory
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.exoplayer.mediacodec.MediaCodecInfo
import androidx.media3.exoplayer.mediacodec.MediaCodecSelector

object ExoPlayerFactory {

    /** Java-style singleton access from Kotlin call sites migrated from decompiled Java. */
    val INSTANCE: ExoPlayerFactory get() = this

    fun create(context: Context): ExoPlayer {
        val renderersFactory = DefaultRenderersFactory(context).apply {
            setExtensionRendererMode(DefaultRenderersFactory.EXTENSION_RENDERER_MODE_ON)
            setEnableDecoderFallback(true)
            setMediaCodecSelector { mimeType, requiresSecureDecoder, requiresTunnelingDecoder ->
                filterQualcommDecodersOnXiaomi(
                    mimeType,
                    requiresSecureDecoder,
                    requiresTunnelingDecoder,
                )
            }
        }
        return ExoPlayer.Builder(context)
            .setRenderersFactory(renderersFactory)
            .build()
    }

    private fun filterQualcommDecodersOnXiaomi(
        mimeType: String,
        requiresSecureDecoder: Boolean,
        requiresTunnelingDecoder: Boolean,
    ): List<MediaCodecInfo> =
        try {
            MediaCodecSelector.DEFAULT
                .getDecoderInfos(mimeType, requiresSecureDecoder, requiresTunnelingDecoder)
                .filterNot { codecInfo ->
                    codecInfo.name.contains("OMX.qcom", ignoreCase = true) &&
                        Build.MANUFACTURER.equals("Xiaomi", ignoreCase = true)
                }
        } catch (_: Exception) {
            MediaCodecSelector.DEFAULT.getDecoderInfos(
                mimeType,
                requiresSecureDecoder,
                requiresTunnelingDecoder,
            )
        }
}
