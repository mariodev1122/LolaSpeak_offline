package com.lolaspeak.lolaspeak.components

import android.animation.ObjectAnimator
import android.animation.ValueAnimator
import android.content.Context
import android.util.AttributeSet
import android.view.LayoutInflater
import android.widget.LinearLayout
import com.lolaspeak.lolaspeak.databinding.PronunciationProgressComponentBinding
import com.lolaspeak.lolaspeak.extensions.isRtl
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory

class PronunciationProgress @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0,
) : LinearLayout(context, attrs, defStyleAttr) {

    private val binding = PronunciationProgressComponentBinding.inflate(
        LayoutInflater.from(context),
        this,
        true,
    )
    private var animationDuration: Int = 1000
    private var progressValue: Int = 0
    private var progressAnimation: ObjectAnimator? = null

    init {
        binding.root.background = BackgroundFactory.normalTextInput(context, 58f, 1f)
    }

    fun setDuration(value: Int) {
        animationDuration = value
    }

    fun getDuration(): Int = animationDuration

    fun get_progress(): Int = progressValue

    fun setProgress(value: Int) {
        if (value < 0 || value == progressValue) {
            updateLabel(progressValue)
            return
        }
        progressValue = value
        onProgressChanged()
    }

    private fun onProgressChanged() {
        progressAnimation?.end()
        progressAnimation = ObjectAnimator.ofInt(
            binding.progressBar,
            "progress",
            binding.progressBar.progress,
            progressValue * 1000,
        ).apply {
            addUpdateListener { animation ->
                val animated = (animation.animatedValue as Int) / 1000
                updateLabel(animated)
            }
            this.duration = animationDuration.toLong()
            start()
        }
    }

    private fun updateLabel(value: Int) {
        binding.progressLabel.text = if (resources.isRtl) {
            "%$value"
        } else {
            "$value%"
        }
    }
}
