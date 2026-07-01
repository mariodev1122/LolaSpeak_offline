package com.lolaspeak.lolaspeak.components

import android.content.Context
import android.util.AttributeSet
import android.view.LayoutInflater
import android.widget.ImageView
import androidx.constraintlayout.widget.ConstraintLayout
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.DiscreteArcProgressBinding

class DiscreteArcProgress @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0,
) : ConstraintLayout(context, attrs, defStyleAttr) {

    private val binding = DiscreteArcProgressBinding.inflate(LayoutInflater.from(context), this)

    init {
        context.obtainStyledAttributes(attrs, R.styleable.DiscreteArcProgress, defStyleAttr, 0).apply {
            setLabel(getString(R.styleable.DiscreteArcProgress_dapLabel))
            setIcon(getResourceId(R.styleable.DiscreteArcProgress_dapIcon, 0))
            setProgress(getInt(R.styleable.DiscreteArcProgress_dapValue, 0))
            recycle()
        }
    }

    fun setLabel(text: String?) {
        binding.label.text = text ?: ""
    }

    fun setIcon(drawableResource: Int) {
        binding.icon.setImageResource(drawableResource)
    }

    @JvmOverloads
    fun setProgress(value: Int, onAnimationComplete: (() -> Unit)? = null) {
        val drawables = listOf(
            R.drawable.discrete_progress_1,
            R.drawable.discrete_progress_2,
            R.drawable.discrete_progress_3,
            R.drawable.discrete_progress_4,
        )
        binding.progressContainer.removeAllViews()
        repeat(value) { index ->
            val imageView = ImageView(context).apply {
                setImageResource(drawables[index])
                alpha = 0f
            }
            binding.progressContainer.addView(imageView)
            imageView.animate()
                .alpha(1f)
                .setStartDelay((index + 1) * FADE_ANIMATION_DURATION)
                .setDuration(FADE_ANIMATION_DURATION)
                .withLayer()
                .start()
        }
        postDelayed({ onAnimationComplete?.invoke() }, value * FADE_ANIMATION_DURATION)
    }

    companion object {
        private const val FADE_ANIMATION_DURATION = 400L
    }
}
