package com.lolaspeak.lolaspeak.components

import android.animation.ValueAnimator
import android.content.Context
import android.content.res.TypedArray
import android.util.AttributeSet
import android.view.LayoutInflater
import android.view.View
import android.view.animation.LinearInterpolator
import android.widget.FrameLayout
import androidx.core.view.children
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.helpers.UIHelper
import kotlin.math.log10
import kotlin.math.max
import kotlin.math.min

class ScalingAmplitudeCirclesView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0,
) : FrameLayout(context, attrs, defStyleAttr) {

    private var minSize = UIHelper.dip2px(context, 72f)
    private var sizeDifference = UIHelper.dip2px(context, 48f)
    private val maxSize: Int
    private val views: List<View>
    private var amplitudeAnimator: ValueAnimator? = null
    private var volume = 0f
    private var previousVolume = 0f

    init {
        clipChildren = false
        clipToPadding = false
        val typedArray = context.obtainStyledAttributes(attrs, R.styleable.ScalingAmplitudeCirclesView, defStyleAttr, 0)
        minSize = max(
            typedArray.getDimensionPixelSize(R.styleable.ScalingAmplitudeCirclesView_minCircleSize, minSize),
            1,
        )
        sizeDifference = typedArray.getDimensionPixelSize(
            R.styleable.ScalingAmplitudeCirclesView_sizeDifference,
            sizeDifference,
        )
        val layoutRes = typedArray.getResourceId(
            R.styleable.ScalingAmplitudeCirclesView_circleLayout,
            R.layout.scaling_amplitude_circles_view,
        )
        typedArray.recycle()
        LayoutInflater.from(context).inflate(layoutRes, this)
        views = children.toList()
        maxSize = minSize + views.size * sizeDifference
        for (view in views) {
            val layoutParams = view.layoutParams ?: continue
            layoutParams.width = minSize
            layoutParams.height = minSize
            view.layoutParams = layoutParams
            view.pivotX = minSize / 2f
            view.pivotY = minSize / 2f
        }
        resetVisualAppearance()
    }

    fun setAmplitude(value: Int) {
        val animator = amplitudeAnimator ?: return
        volume = (20f * log10(max(value - MIN_AMPLITUDE, 1) / 32767f) + 40f)
        if (volume.isNaN() || volume < 0f) {
            volume = 0f
        }
        if (volume > previousVolume) {
            animator.cancel()
            animator.setFloatValues(previousVolume, volume)
            animator.start()
        } else {
            animator.cancel()
            animator.setFloatValues(previousVolume, 0f)
            animator.start()
        }
    }

    fun startAnimation() {
        stopAnimation()
        createAnimator()
    }

    private fun createAnimator() {
        previousVolume = 0f
        amplitudeAnimator = ValueAnimator.ofFloat(0f, volume).apply {
            interpolator = LinearInterpolator()
            duration = ANIMATION_DURATION
            addUpdateListener { animator ->
                val animatedVolume = animator.animatedValue as Float
                val baseSize = min(
                    minSize + ((animatedVolume / 5) * sizeDifference).toInt(),
                    maxSize,
                )
                views.forEachIndexed { index, view ->
                    val circleSize = max(baseSize - index * sizeDifference, minSize)
                    val scale = if (minSize > 0) circleSize.toFloat() / minSize else 1f
                    view.scaleX = scale
                    view.scaleY = scale
                }
                previousVolume = animatedVolume
            }
            start()
        }
    }

    fun stopAnimation() {
        amplitudeAnimator?.cancel()
        amplitudeAnimator = null
        resetVisualAppearance()
    }

    private fun resetVisualAppearance() {
        for (view in views) {
            view.scaleX = 1f
            view.scaleY = 1f
        }
    }

    companion object {
        private const val ANIMATION_DURATION = 300L
        private const val MIN_AMPLITUDE = 500
    }
}
