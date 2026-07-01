package com.lolaspeak.lolaspeak.components

import android.content.Context
import android.util.AttributeSet
import android.view.LayoutInflater
import android.view.View
import android.widget.LinearLayout
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.OscarModalComponentBinding
import com.lolaspeak.lolaspeak.extensions.isRtl
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import kotlin.math.min

class OscarModalComponent @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0,
) : LinearLayout(context, attrs, defStyleAttr) {

    private val binding = OscarModalComponentBinding.inflate(LayoutInflater.from(context), this, true)
    private var onEarnedLoscarClicked: (() -> Unit)? = null

    init {
        binding.oscarContainerProgressWidget.setOnClickListener { showProgressView(isWidget = false) }
        binding.oscarContainerWidget.setOnClickListener { showUnlockedView(isWidget = false) }
        binding.closeOscarContainerProgressView.setOnClickListener { showProgressView(isWidget = true) }
        binding.closeOscarContainerView.setOnClickListener { showUnlockedView(isWidget = true) }
        binding.oscarContainerProgressWidgetContainer.foreground =
            BackgroundFactory.listItemNormal(context, 0f, 0f)
        binding.oscarContainerWidgetContainer.foreground =
            BackgroundFactory.listItemNormal(context, 0f, 0f)
    }

    fun updateBottomPadding(bottomPadding: Int) {
        val layoutParams = binding.bottomSpacer.layoutParams
        layoutParams.height = bottomPadding
        binding.bottomSpacer.layoutParams = layoutParams
    }

    fun setOnEarnedLoscarClickedListener(listener: () -> Unit) {
        onEarnedLoscarClicked = listener
    }

    private fun showProgressView(isWidget: Boolean) {
        binding.bottomSpacer.visibility = VISIBLE
        if (isWidget) {
            binding.oscarContainerProgressWidget.visibility = VISIBLE
            binding.oscarContainerProgressView.visibility = GONE
        } else {
            binding.oscarContainerProgressWidget.visibility = GONE
            binding.oscarContainerProgressView.visibility = VISIBLE
        }
    }

    private fun showUnlockedView(isWidget: Boolean) {
        binding.bottomSpacer.visibility = VISIBLE
        if (isWidget) {
            binding.oscarContainerWidget.visibility = VISIBLE
            binding.oscarContainerView.visibility = GONE
        } else {
            binding.oscarContainerWidget.visibility = GONE
            binding.oscarContainerView.visibility = VISIBLE
        }
    }

    private fun hideAll() {
        binding.bottomSpacer.visibility = GONE
        binding.oscarContainerProgressWidget.visibility = GONE
        binding.oscarContainerWidget.visibility = GONE
        binding.oscarContainerView.visibility = GONE
        binding.oscarContainerProgressView.visibility = GONE
    }

    private fun progressCalculate(count: Int, total: Int, hasOscar: Boolean): Int {
        if (hasOscar) {
            return 100
        }
        if (total == 0) {
            return 0
        }
        return min((count * 100.0 / total).toInt(), 100)
    }

    fun configure(
        oscarModeUnlocked: Boolean,
        episodesOscarModeCountTotal: Int,
        episodesCountTotal: Int,
        hasOscar: Boolean,
        isWidget: Boolean,
    ) {
        hideAll()
        val progress = progressCalculate(episodesOscarModeCountTotal, episodesCountTotal, hasOscar)
        binding.oscarProgress.setProgress(progress)
        binding.oscarProgressWidget.setProgress(progress)

        val countLabel = if (resources.isRtl) {
            "$episodesCountTotal/$episodesOscarModeCountTotal"
        } else {
            "$episodesOscarModeCountTotal/$episodesCountTotal"
        }
        val oscarModeTitle = context.getString(R.string.episode_info_oscar_mode_title)
        val miniWidgetDescriptionTemplate =
            context.getString(R.string.screen_episodes_modal_episode_oscar_progress_miniwidget)
        val completedDescription =
            context.getString(R.string.screen_episodes_modal_episode_oscar_progress_description_completed)

        binding.oscarContainerProgressWidgetDescription.text = if (progress == 100) {
            completedDescription
        } else {
            String.format(miniWidgetDescriptionTemplate, countLabel, oscarModeTitle)
        }

        val title = if (progress == 100) {
            context.getString(R.string.screen_episodes_modal_episode_oscar_progress_title_bravo)
        } else {
            context.getString(R.string.screen_episodes_modal_episode_oscar_progress_title)
        }
        binding.oscarContainerProgressWidgetTitle.text = title

        val fullDescriptionTemplate =
            context.getString(R.string.screen_episodes_modal_episode_oscar_progress_description)
        binding.oscarContainerProgressViewDescription.text = if (progress == 100) {
            completedDescription
        } else {
            String.format(fullDescriptionTemplate, countLabel, oscarModeTitle)
        }
        binding.oscarContainerProgressViewTitle.text = title

        val unlockedDescriptionTemplate =
            context.getString(R.string.screen_episodes_modal_episode_oscar_unlocked_description)
        binding.oscarContainerViewDescription.text =
            String.format(unlockedDescriptionTemplate, oscarModeTitle)

        val unlockedMiniWidgetTemplate =
            context.getString(R.string.screen_episodes_modal_episode_oscar_unlocked_miniwidget)
        binding.oscarContainerWidgetDescription.text =
            String.format(unlockedMiniWidgetTemplate, oscarModeTitle)

        when {
            oscarModeUnlocked && progress == 0 -> showUnlockedView(isWidget)
            progress > 0 -> showProgressView(isWidget)
        }

        if (progress == 100) {
            val earnedClickListener = OnClickListener { onEarnedLoscarClicked?.invoke() }
            binding.oscarContainerProgressWidget.setOnClickListener(earnedClickListener)
            binding.oscarContainerProgressView.setOnClickListener(earnedClickListener)
        }
    }
}
