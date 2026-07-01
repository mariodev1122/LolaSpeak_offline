package com.lolaspeak.lolaspeak.components

import android.animation.ValueAnimator
import android.content.Context
import android.util.AttributeSet
import android.view.LayoutInflater
import android.view.ViewGroup
import android.view.animation.LinearInterpolator
import android.widget.RelativeLayout
import androidx.cardview.widget.CardView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.ComponentGradientProgressBinding
import com.lolaspeak.lolaspeak.helpers.UIHelper

class GradientProgress @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0,
) : RelativeLayout(context, attrs, defStyleAttr) {

    private val binding = ComponentGradientProgressBinding.inflate(
        LayoutInflater.from(context),
        this,
        true,
    )
    private var previousProgress: Float = 0f
    private var progress: Float = 0f

    init {
        clipChildren = false
        clipToPadding = false
        context.obtainStyledAttributes(attrs, R.styleable.GradientProgress, defStyleAttr, 0).apply {
            progress = getFloat(R.styleable.GradientProgress_gpProgress, 0f)
            setGradientDrawable(getResourceId(R.styleable.GradientProgress_gradientDrawable, R.drawable.background_progress_gradient))
            val radiusPx = UIHelper.dip2px(context, getFloat(R.styleable.GradientProgress_gpRadius, 2f))
            binding.gradientProgressContainer.layoutParams = binding.gradientProgressContainer.layoutParams.apply {
                height = radiusPx * 2
            }
            val radius = radiusPx.toFloat()
            binding.gradientProgressProgress.radius = radius
            binding.gradientProgressBackground.radius = radius
            binding.gradientProgressBackground.setCardBackgroundColor(
                getColor(R.styleable.GradientProgress_gpBackgroundColor, context.getColor(R.color.interface_int04)),
            )
            recycle()
        }
    }

    @JvmOverloads
    fun setProgress(value: Float, durationMs: Long = 0, onChange: ((Int) -> Unit)? = null) {
        previousProgress = progress
        progress = value.coerceIn(0f, 100f)
        drawProgress(durationMs, onChange)
    }

    private fun drawProgress(duration: Long, onChange: ((Int) -> Unit)?) {
        ValueAnimator.ofFloat(previousProgress, progress).apply {
            addUpdateListener { animator ->
                val animated = animator.animatedValue as Float
                val width = binding.gradientProgressContainer.width
                val targetWidth = (width * animated / 100f).toInt()
                binding.gradientProgressProgress.layoutParams =
                    binding.gradientProgressProgress.layoutParams.apply {
                        this.width = targetWidth
                    }
                onChange?.invoke(animated.toInt())
            }
            interpolator = LinearInterpolator()
            this.duration = duration
            start()
        }
    }

    fun setGradientDrawable(gradientId: Int) {
        binding.gradient.setBackgroundResource(gradientId)
    }

    companion object {
        const val TAG = "GradientProgress"
    }
}
