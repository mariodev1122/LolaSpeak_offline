package com.lolaspeak.lolaspeak.modules.achievementlist.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.AchievementListItemBinding
import com.lolaspeak.lolaspeak.databinding.AchievementSeeMoreItemBinding
import com.lolaspeak.lolaspeak.databinding.LoscarAwardsListItemBinding
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementKind
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementState
import com.lolaspeak.lolaspeak.networking.DownloadImageTask
import java.util.Locale
import kotlin.math.roundToInt

class AchievementListAdapter(
    private val onSeeMoreClicked: (AchievementKind) -> Unit = {},
    private val onItemClicked: (AchievementItem) -> Unit = {},
    private val centerItems: Boolean = false,
) : ListAdapter<AchievementItem, RecyclerView.ViewHolder>(AchievementsDiffCallBack()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        return when (viewType) {
            TYPE_ITEM_LOSCAR_AWARD -> LoscarAwardsViewHolder(
                LoscarAwardsListItemBinding.inflate(inflater, parent, false),
            )
            TYPE_ITEM_ACHIEVEMENT -> AchievementViewHolder(
                AchievementListItemBinding.inflate(inflater, parent, false),
            )
            else -> SeeMoreItemViewHolder(
                AchievementSeeMoreItemBinding.inflate(inflater, parent, false),
            )
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val item = getItem(position)
        when (holder) {
            is LoscarAwardsViewHolder -> holder.bind(item)
            is AchievementViewHolder -> holder.bind(item)
            is SeeMoreItemViewHolder -> holder.bind(item)
        }
    }

    override fun getItemViewType(position: Int): Int {
        val item = getItem(position)
        return when {
            item.isSeeMoreItem -> TYPE_ITEM_SEE_MORE
            item.kind == AchievementKind.LOSCAR_AWARDS -> TYPE_ITEM_LOSCAR_AWARD
            else -> TYPE_ITEM_ACHIEVEMENT
        }
    }

    val inProgressItemPosition: Int
        get() {
            val index = currentList.indexOfFirst { it.progress < 1f }
            return when {
                index == -1 || index == 0 -> 0
                else -> index - 1
            }
        }

    private inner class SeeMoreItemViewHolder(
        private val binding: AchievementSeeMoreItemBinding,
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: AchievementItem) {
            val clickListener = View.OnClickListener {
                onSeeMoreClicked(item.kind)
            }
            binding.borderView.setOnClickListener(clickListener)
            binding.seeMoreText.setOnClickListener(clickListener)

            val topMarginDp = if (item.kind == AchievementKind.LOSCAR_AWARDS) 52f else 14f
            (binding.borderView.layoutParams as ConstraintLayout.LayoutParams).apply {
                topMargin = UIHelper.dip2px(itemView.context, topMarginDp)
                binding.borderView.layoutParams = this
            }

            val leftMarginDp = if (item.kind == AchievementKind.LOSCAR_AWARDS) 0f else 16f
            (binding.borderView.layoutParams as ConstraintLayout.LayoutParams).apply {
                leftMargin = UIHelper.dip2px(itemView.context, leftMarginDp)
                binding.borderView.layoutParams = this
            }
        }
    }

    private inner class LoscarAwardsViewHolder(
        private val binding: LoscarAwardsListItemBinding,
    ) : RecyclerView.ViewHolder(binding.root) {

        init {
            if (centerItems) {
                binding.root.layoutParams.width = ViewGroup.LayoutParams.MATCH_PARENT
            }
        }

        fun bind(item: AchievementItem) {
            itemView.setOnClickListener {
                itemView.performHapticFeedback()
                onItemClicked(item)
            }
            binding.loscarProgress.setImageLevel((item.progress * 10000).roundToInt())
            DownloadImageTask(binding.courseLogo).execute(item.image, null)
        }
    }

    private inner class AchievementViewHolder(
        private val binding: AchievementListItemBinding,
    ) : RecyclerView.ViewHolder(binding.root) {

        init {
            if (centerItems) {
                binding.root.layoutParams.width = ViewGroup.LayoutParams.MATCH_PARENT
            }
            itemView.context?.let { context ->
                binding.progressBackgroundView.background =
                    BackgroundFactory.INSTANCE.normalTextInput(context, 6f, 1f)
            }
        }

        fun bind(item: AchievementItem) {
            itemView.setOnClickListener {
                if (item.state == AchievementState.COMPLETED) {
                    itemView.performHapticFeedback()
                }
                onItemClicked(item)
            }

            DownloadImageTask(binding.achievementLogo).execute(item.image, null)

            if (item.kind == AchievementKind.UNSPEAKABLE) {
                binding.achievementUnit.text = itemView.resources
                    .getString(R.string.screen_words_progress_amount_learned)
                    .lowercase(Locale.ROOT)
            } else {
                val pluralRes = when (item.kind) {
                    AchievementKind.LORD_OF_TIME -> R.plurals.common_plural_minutes
                    AchievementKind.PRONUNCIATION_GURU -> R.plurals.common_plural_phrases
                    AchievementKind.SPEAKING_MASTER -> R.plurals.common_plural_words
                    AchievementKind.STREAKS_POWER -> R.plurals.common_plural_days
                    else -> 0
                }
                if (pluralRes != 0) {
                    val quantity = if (item.currentAmount == 0 || item.state == AchievementState.COMPLETED) {
                        item.totalAmount
                    } else {
                        100
                    }
                    binding.achievementUnit.text = itemView.resources
                        .getQuantityString(pluralRes, quantity, "")
                        .trim()
                }
            }

            val progress = when (item.state) {
                AchievementState.STARTED -> item.progress * 100f
                AchievementState.COMPLETED -> 100f
                AchievementState.LOCKED -> 0f
            }
            binding.achievementProgress.setProgress(progress, 0L, null)

            when (item.state) {
                AchievementState.STARTED -> {
                    if (item.currentAmount > 0) {
                        binding.slash.visibility = View.VISIBLE
                        binding.achievementCurrent.visibility = View.VISIBLE
                        binding.achievementCurrent.text = item.currentAmount.toString()
                        binding.achievementTotal.visibility = View.VISIBLE
                        binding.achievementTotal.text = item.totalAmount.toString()
                    } else {
                        binding.slash.visibility = View.GONE
                        binding.achievementCurrent.visibility = View.GONE
                        binding.achievementTotal.visibility = View.VISIBLE
                        binding.achievementTotal.text = item.totalAmount.toString()
                    }
                }
                AchievementState.COMPLETED -> {
                    binding.slash.visibility = View.GONE
                    binding.achievementTotal.visibility = View.GONE
                    binding.achievementCurrent.visibility = View.VISIBLE
                    binding.achievementCurrent.text = item.totalAmount.toString()
                }
                AchievementState.LOCKED -> {
                    binding.slash.visibility = View.GONE
                    binding.achievementCurrent.visibility = View.GONE
                    binding.achievementTotal.visibility = View.VISIBLE
                    binding.achievementTotal.text = item.totalAmount.toString()
                }
            }
        }
    }

    private class AchievementsDiffCallBack : DiffUtil.ItemCallback<AchievementItem>() {
        override fun areItemsTheSame(oldItem: AchievementItem, newItem: AchievementItem): Boolean {
            return oldItem.courseId == newItem.courseId && oldItem.level == newItem.level
        }

        override fun areContentsTheSame(oldItem: AchievementItem, newItem: AchievementItem): Boolean {
            return oldItem == newItem
        }
    }

    private companion object {
        private const val TYPE_ITEM_LOSCAR_AWARD = 0
        private const val TYPE_ITEM_ACHIEVEMENT = 1
        private const val TYPE_ITEM_SEE_MORE = 2
    }
}
