package com.lolaspeak.lolaspeak.components

import android.content.Context
import android.media.MediaPlayer
import android.net.Uri
import android.util.AttributeSet
import android.view.LayoutInflater
import android.view.View
import android.widget.LinearLayout
import com.lolaspeak.lolaspeak.databinding.PracticeCounterComponentBinding

class PracticeCounterComponent @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0,
) : LinearLayout(context, attrs, defStyleAttr) {

    private val binding: PracticeCounterComponentBinding =
        PracticeCounterComponentBinding.inflate(LayoutInflater.from(context), this, true)

    init {
        binding.counterVideoView.setOnPreparedListener { mediaPlayer ->
            val videoView = binding.counterVideoView
            val scaleRatio = (mediaPlayer.videoWidth.toFloat() / mediaPlayer.videoHeight) /
                (videoView.width.toFloat() / videoView.height)
            if (scaleRatio >= 1f) {
                videoView.scaleX = scaleRatio
            } else {
                videoView.scaleY = 1f / scaleRatio
            }
            videoView.start()
        }
    }

    fun start(title: String, subtitle: String, filepath: String, callback: Callback) {
        binding.counterTitle.text = title
        binding.counterSubtitle.text = subtitle
        binding.counterVideoView.setVideoURI(Uri.parse(filepath))
        binding.counterVideoView.setOnCompletionListener {
            callback.onCompleted()
            binding.counterVideoView.visibility = GONE
        }
        binding.counterCloseButton.setOnClickListener {
            binding.counterVideoView.stopPlayback()
            callback.onCloseClicked()
        }
        binding.counterSkipButton.setOnClickListener {
            binding.counterVideoView.stopPlayback()
            callback.onSkipClicked()
            binding.counterVideoView.visibility = GONE
        }
    }

    interface Callback {
        fun onSkipClicked()
        fun onCloseClicked()
        fun onCompleted()
    }
}
