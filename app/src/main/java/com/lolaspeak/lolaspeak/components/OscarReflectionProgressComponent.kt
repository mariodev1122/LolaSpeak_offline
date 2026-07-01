package com.lolaspeak.lolaspeak.components

import android.animation.ObjectAnimator
import android.content.Context
import android.util.AttributeSet
import android.view.LayoutInflater
import android.widget.LinearLayout
import com.lolaspeak.lolaspeak.databinding.OscarReflectionProgressComponentBinding

class OscarReflectionProgressComponent @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0,
) : LinearLayout(context, attrs, defStyleAttr) {

    private val binding = OscarReflectionProgressComponentBinding.inflate(LayoutInflater.from(context), this, true)
    private var lastProgress = 0

    init {
        updateProgress(0)
    }

    private fun updateProgress(progress: Int) {
        lastProgress = progress
        binding.image.setImageLevel(10000 - progress * 100)
    }

    fun setProgress(progress: Int) {
        updateProgress(progress)
    }

    @JvmOverloads
    fun setProgress(progress: Int, duration: Int) {
        ObjectAnimator.ofInt(lastProgress, progress).apply {
            this.duration = duration.toLong()
            addUpdateListener { animator ->
                updateProgress(animator.animatedValue as Int)
            }
            start()
        }
        lastProgress = progress
    }
}
