package com.lolaspeak.lolaspeak.modules.episodes.component

import android.content.Context
import android.graphics.drawable.Drawable
import android.util.AttributeSet
import android.view.LayoutInflater
import android.widget.LinearLayout
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.EpisodeProgressIconsViewBinding
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory

class EpisodeProgressIconsView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0,
) : LinearLayout(context, attrs, defStyleAttr) {

    private val binding = EpisodeProgressIconsViewBinding.inflate(LayoutInflater.from(context), this, true)
    private val indicatorActive: Drawable =
        BackgroundFactory.segmentedProgressCurrent(context, 0f, 0f)
    private val indicatorDisabled: Drawable =
        BackgroundFactory.segmentedProgressNormal(context, 0f, 0f)

    fun clean() {
        binding.training.setImageResource(R.drawable.ic_training_disabled)
        binding.trainingIndicator.background = indicatorDisabled
        binding.pronunciation.setImageResource(R.drawable.ic_pronunciation_disabled)
        binding.pronunciationIndicator.background = indicatorDisabled
        binding.tips.setImageResource(R.drawable.ic_tips_disabled)
        binding.tipsIndicator.background = indicatorDisabled
        binding.action.setImageResource(R.drawable.ic_action_disabled)
        binding.actionIndicator.background = indicatorDisabled
    }

    fun setTipsAreAvailable(isAvailable: Boolean) {
        binding.tipsContainer.visibility = if (isAvailable) VISIBLE else GONE
    }

    @JvmOverloads
    fun activate(
        practiceFinished: Boolean,
        quality: Int? = null,
        pronunciationPassed: Boolean,
        tipsPassed: Boolean,
    ) {
        binding.training.setImageResource(
            if (practiceFinished) R.drawable.ic_training_completed else R.drawable.ic_training_disabled,
        )
        binding.trainingIndicator.background = if (practiceFinished) indicatorActive else indicatorDisabled

        val pronunciationComplete = practiceFinished && pronunciationPassed
        binding.pronunciation.setImageResource(
            if (pronunciationComplete) R.drawable.ic_pronunciation_completed else R.drawable.ic_pronunciation_disabled,
        )
        binding.pronunciationIndicator.background =
            if (pronunciationComplete) indicatorActive else indicatorDisabled

        val tipsComplete = practiceFinished && tipsPassed
        binding.tips.setImageResource(
            if (tipsComplete) R.drawable.ic_tips_completed else R.drawable.ic_tips_disabled,
        )
        binding.tipsIndicator.background = if (tipsComplete) indicatorActive else indicatorDisabled

        val qualityValue = quality ?: 0
        val actionComplete = qualityValue >= 80
        binding.action.setImageResource(
            if (actionComplete) R.drawable.ic_action_completed else R.drawable.ic_action_disabled,
        )
        binding.actionIndicator.background = if (actionComplete) indicatorActive else indicatorDisabled
    }
}
