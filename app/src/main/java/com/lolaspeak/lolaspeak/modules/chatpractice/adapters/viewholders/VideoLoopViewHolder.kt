package com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders

import android.animation.Animator
import android.animation.ValueAnimator
import android.graphics.drawable.Drawable
import android.net.Uri
import android.view.View
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.exoplayer.ExoPlayer
import com.bumptech.glide.Glide
import com.bumptech.glide.request.target.CustomTarget
import com.bumptech.glide.request.transition.Transition
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.ChatVideoLoopItemBinding
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.chatpractice.adapters.ChatMessageAdapter
import com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatMessageItem

class VideoLoopViewHolder(
    private val binding: ChatVideoLoopItemBinding,
    private val adapter: ChatMessageAdapter,
) : ChatMessageAdapter.ChatItemViewHolder(binding.root) {

    private var item: ChatMessageItem? = null
    private var player: ExoPlayer? = null

    init {
        itemView.context?.let { context ->
            binding.continueButton.background =
                BackgroundFactory.INSTANCE.primaryButton(context, 0f, 0f)
        }
    }

    override fun bind(item: ChatMessageItem) {
        this.item = item
        if (item.autoplay) {
            binding.root.context?.let { context ->
                binding.continueButton.layoutParams =
                    binding.continueButton.layoutParams.apply {
                        height = UIHelper.dip2px(context, 56f)
                    }
            }
            binding.continueButton.visibility = View.VISIBLE
        } else {
            binding.continueButton.visibility = View.GONE
        }
        binding.continueButton.setOnClickListener {
            adapter.onMessagePlaybackCompleted(bindingAdapterPosition)
            binding.continueButton.visibility = View.INVISIBLE
            binding.continueButton.post {
                animateContinueButtonCollapse()
            }
        }
        Glide.with(binding.coverImage)
            .load(item.coverImage)
            .into(object : CustomTarget<Drawable>() {
                override fun onResourceReady(resource: Drawable, transition: Transition<in Drawable>?) {
                    val context = binding.coverImage.context ?: return
                    val (width, height) = UIHelper.INSTANCE.calculateSizeToFit(
                        UIHelper.dip2px(context, resource.intrinsicWidth.toFloat()),
                        UIHelper.dip2px(context, resource.intrinsicHeight.toFloat()),
                        UIHelper.dip2px(context, 300f),
                        UIHelper.dip2px(context, 425f),
                    )
                    binding.coverImage.layoutParams =
                        binding.coverImage.layoutParams.apply {
                            this.width = width
                            this.height = height
                        }
                    binding.coverImage.setImageDrawable(resource)
                }

                override fun onLoadCleared(placeholder: Drawable?) = Unit
            })
        binding.root.context?.let { context ->
            player = ExoPlayer.Builder(context).build().apply {
                repeatMode = Player.REPEAT_MODE_ONE
                volume = 0f
                setVideoTextureView(binding.videoTexture)
            }
        }
    }

    private fun animateContinueButtonCollapse() {
        ValueAnimator.ofInt(binding.continueButton.measuredHeight, 0)
            .setDuration(200L)
            .apply {
                addUpdateListener { animator ->
                    binding.continueButton.layoutParams =
                        binding.continueButton.layoutParams.apply {
                            height = animator.animatedValue as Int
                        }
                }
                addListener(object : Animator.AnimatorListener {
                    override fun onAnimationStart(animation: Animator) = Unit
                    override fun onAnimationCancel(animation: Animator) = Unit
                    override fun onAnimationRepeat(animation: Animator) = Unit
                    override fun onAnimationEnd(animation: Animator) {
                        binding.continueButton.visibility = View.GONE
                    }
                })
                start()
            }
    }

    fun pauseVideo() {
        val exoPlayer = player ?: return
        if (exoPlayer.isPlaying) {
            exoPlayer.stop()
        }
    }

    fun playVideo() {
        val currentItem = item ?: return
        val mediaItem = MediaItem.fromUri(Uri.parse(currentItem.videoSource))
        player?.apply {
            setMediaItem(mediaItem)
            prepare()
            play()
        }
    }

    fun releaseResources() {
        binding.coverImage.setImageResource(R.color.transparent)
        player?.clearVideoSurface()
        player?.stop()
        player?.release()
        player = null
    }
}
