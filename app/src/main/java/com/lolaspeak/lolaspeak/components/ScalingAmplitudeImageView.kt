package com.lolaspeak.lolaspeak.components

import android.animation.ValueAnimator
import android.content.Context
import android.util.AttributeSet
import androidx.appcompat.widget.AppCompatImageView
import androidx.core.view.doOnLayout
import kotlin.math.log10
import kotlin.ranges.coerceIn

class ScalingAmplitudeImageView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0,
) : AppCompatImageView(context, attrs, defStyleAttr) {

    private var amplitudeAnimator: ValueAnimator? = null
    private var volume = 0f
    private var previousVolume = 0f

    init {
        doOnLayout { translationY = height / 2f }
    }

    private fun calculateNormalizedAmplitude(rawValue: Int): Float {
        if (rawValue < MIN_AMPLITUDE_THRESHOLD) {
            return 0f
        }
        return ((log10(rawValue + 1f) - LOG_VALUE_AT_MIN_THRESHOLD) / 1.8151999f).coerceIn(0f, 1f)
    }

    fun setAmplitude(value: Int) {
        volume = calculateNormalizedAmplitude(value)
        val animator = amplitudeAnimator ?: return
        if (volume > previousVolume) {
            val delta = (volume - previousVolume).coerceIn(-0.2f, 0.2f)
            if (delta > 0f) {
                animator.cancel()
                animator.setFloatValues(previousVolume, previousVolume + delta)
                animator.start()
                return
            }
        }
        animator.cancel()
        animator.setFloatValues(previousVolume, volume)
        animator.start()
    }

    fun startAnimation() {
        stopAnimation()
        createAnimator()
    }

    private fun createAnimator() {
        previousVolume = 0f
        amplitudeAnimator = ValueAnimator.ofFloat(0f, volume).apply {
            duration = ANIMATION_DURATION
            addUpdateListener { animator ->
                val animatedVolume = animator.animatedValue as Float
                translationY = (height / 2f) * (1 - animatedVolume)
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
        translationY = height / 2f
    }

    companion object {
        const val ANIMATION_DURATION = 100L
        private const val LOG_VALUE_AT_MIN_THRESHOLD = 2.6998f
        private const val MIN_AMPLITUDE_THRESHOLD = 500
    }
}
