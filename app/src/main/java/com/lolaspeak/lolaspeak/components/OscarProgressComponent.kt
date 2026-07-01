package com.lolaspeak.lolaspeak.components

import android.animation.ObjectAnimator
import android.content.Context
import android.util.AttributeSet
import android.view.LayoutInflater
import android.widget.LinearLayout
import com.lolaspeak.lolaspeak.databinding.OscarProgressComponentBinding

class OscarProgressComponent @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0,
) : LinearLayout(context, attrs, defStyleAttr) {

    private val binding = OscarProgressComponentBinding.inflate(LayoutInflater.from(context), this, true)
    private var lastProgress = 0

    fun setProgress(progress: Int) {
        lastProgress = progress
        binding.image.setImageLevel(progress * 100)
    }

    @JvmOverloads
    fun setProgress(progress: Int, duration: Int) {
        ObjectAnimator.ofInt(lastProgress, progress).apply {
            this.duration = duration.toLong()
            addUpdateListener { animator ->
                setProgress(animator.animatedValue as Int)
            }
            start()
        }
        lastProgress = progress
    }
}
