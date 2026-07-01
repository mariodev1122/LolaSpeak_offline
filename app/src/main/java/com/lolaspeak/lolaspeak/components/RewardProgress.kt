package com.lolaspeak.lolaspeak.components

import android.animation.Animator
import android.animation.ObjectAnimator
import android.animation.ValueAnimator
import android.content.Context
import android.graphics.drawable.Drawable
import android.util.AttributeSet
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.FrameLayout
import android.widget.ProgressBar
import androidx.core.content.ContextCompat
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.RewardProgressComponentBinding
import kotlin.math.cos
import kotlin.math.roundToInt
import kotlin.math.sin

class RewardProgress @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0,
) : FrameLayout(context, attrs, defStyleAttr), Animator.AnimatorListener {

    private val binding: RewardProgressComponentBinding =
        RewardProgressComponentBinding.inflate(LayoutInflater.from(context), this, true)
    private var progressValue: Int = 0
    private var listener: OnRewardProgressListener? = null
    private var parentWasNotified: Boolean = false
    var duration: Int = 1000

    init {
        context.obtainStyledAttributes(attrs, R.styleable.RewardProgress, defStyleAttr, 0).apply {
            val description = getString(R.styleable.RewardProgress_progressDescription)
                ?: context.getString(R.string.screen_reward_practice_correct)
            binding.progressDescription.text = description
            val drawable = getDrawable(R.styleable.RewardProgress_progressDrawable)
                ?: ContextCompat.getDrawable(context, R.drawable.bg_oscar_progress)
            binding.progressBar.progressDrawable = drawable
            drawable?.let {
                val width = it.intrinsicWidth
                val height = it.intrinsicHeight
                if (width > 0 || height > 0) {
                    binding.progressBar.layoutParams = binding.progressBar.layoutParams.apply {
                        this.width = width
                        this.height = height
                    }
                    requestLayout()
                }
            }
            recycle()
        }
    }

    fun setProgress(value: Int) {
        if (value < 0 || value == progressValue) {
            listener?.let {
                val position = getPositionOfProgress(progressValue.toDouble())
                it.onProgressAnimationEnd(position.first, position.second)
            }
            binding.progressLabel.text = progressValue.toString()
            return
        }
        progressValue = value
        onProgressChanged()
    }

    fun getProgress(): Int = progressValue

    fun get_progress(): Int = progressValue

    private fun onProgressChanged() {
        parentWasNotified = false
        ObjectAnimator.ofInt(
            binding.progressBar,
            "progress",
            binding.progressBar.progress,
            progressValue * 1000,
        ).apply {
            addUpdateListener { animation ->
                val animated = (animation.animatedValue as Int) / 1000f
                binding.progressLabel.text = animated.roundToInt().toString()
                if (animated >= progressValue - 2 && !parentWasNotified) {
                    parentWasNotified = true
                    listener?.let {
                        val position = getPositionOfProgress(progressValue.toDouble())
                        it.onProgressAnimationEnd(position.first, position.second)
                    }
                }
            }
            this.duration = duration.toLong()
            addListener(this@RewardProgress)
            start()
        }
    }

    private fun getPositionOfProgress(percent: Double): Pair<Double, Double> {
        val angle = 90 - (percent * 360 / 100)
        val radius = binding.progressBar.layoutParams.width / 2.0
        return Pair(
            (cos(Math.toRadians(angle)) + 1) * radius,
            (1 - sin(Math.toRadians(angle))) * radius,
        )
    }

    fun setListener(listener: OnRewardProgressListener?) {
        this.listener = listener
    }

    override fun onAnimationStart(animation: Animator) = Unit
    override fun onAnimationEnd(animation: Animator) = Unit
    override fun onAnimationCancel(animation: Animator) = Unit
    override fun onAnimationRepeat(animation: Animator) = Unit

    fun interface OnRewardProgressListener {
        fun onProgressAnimationEnd(x: Double, y: Double)
    }

    companion object {
        const val TAG = "ReviewProgress"
    }
}
