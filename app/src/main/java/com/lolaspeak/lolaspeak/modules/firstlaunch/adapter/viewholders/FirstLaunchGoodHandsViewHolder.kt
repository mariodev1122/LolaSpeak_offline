package com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders

import android.net.Uri
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.exoplayer.ExoPlayer
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.FirstLaunchGoodHandsViewBinding
import com.lolaspeak.lolaspeak.extensions.getFullScreenSize
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.FirstLaunchPageAdapter

class FirstLaunchGoodHandsViewHolder(
    private val binding: FirstLaunchGoodHandsViewBinding,
) : FirstLaunchPageAdapter.FirstLaunchPageViewHolder(binding.root) {

    private var player: ExoPlayer? = null

    private val loopListener = object : Player.Listener {
        override fun onMediaItemTransition(mediaItem: MediaItem?, reason: Int) {
            val exoPlayer = player ?: return
            if (exoPlayer.currentMediaItemIndex == 1) {
                exoPlayer.repeatMode = Player.REPEAT_MODE_ONE
            }
        }
    }

    init {
        itemView.context?.let { context ->
            val width = context.getFullScreenSize().width.toFloat()
            val height = context.getFullScreenSize().height.toFloat()
            if (width == 0f || height == 0f) return@let
            val aspect = width / height
            val targetAspect = 0.46666667f
            if (aspect > targetAspect) {
                binding.videoTexture.scaleX = 1f
                binding.videoTexture.scaleY = aspect / targetAspect
            } else {
                binding.videoTexture.scaleX = targetAspect / aspect
                binding.videoTexture.scaleY = 1f
            }
        }
    }

    override fun applyWindowInsets() {
        itemView.setPadding(0, 0, 0, 0)
    }

    fun startPlayback() {
        if (player != null) {
            seekToStart()
            player?.play()
            return
        }
        val context = itemView.context ?: return
        player = ExoPlayer.Builder(context).build().apply {
            repeatMode = Player.REPEAT_MODE_OFF
            volume = 0f
            setVideoTextureView(binding.videoTexture)
            setMediaItems(
                listOf(
                    MediaItem.fromUri(resIdToUri(R.raw.first_launch_good_hands)),
                    MediaItem.fromUri(resIdToUri(R.raw.first_launch_good_hands_loop)),
                ),
            )
            addListener(loopListener)
            prepare()
            play()
        }
    }

    fun pausePlayback() {
        player?.pause()
    }

    private fun seekToStart() {
        player?.let { exoPlayer ->
            exoPlayer.repeatMode = Player.REPEAT_MODE_OFF
            exoPlayer.seekTo(0, 0L)
        }
    }

    fun releaseResources() {
        player?.release()
        player = null
    }

    private fun resIdToUri(resId: Int): Uri {
        return Uri.Builder()
            .scheme("android.resource")
            .path(resId.toString())
            .build()
    }
}
