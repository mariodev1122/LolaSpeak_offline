package com.lolaspeak.lolaspeak.components

import android.content.Context
import android.util.AttributeSet
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.StreakChallengeDayItemBinding
import com.lolaspeak.lolaspeak.databinding.UsersStreakActivityDayBinding
import com.lolaspeak.lolaspeak.databinding.UsersStreakComponentBinding
import com.lolaspeak.lolaspeak.extensions.dayOfWeek
import com.lolaspeak.lolaspeak.extensions.isToday
import com.lolaspeak.lolaspeak.extensions.layoutDirectionSign
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.languages.helpers.UserLanguageHelper
import com.lolaspeak.lolaspeak.modules.profile.model.UserStreakState
import com.lolaspeak.lolaspeak.networking.model.streak.StreakData
import java.text.DateFormatSymbols
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class UsersStreakComponent @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0,
) : FrameLayout(context, attrs, defStyleAttr) {

    private enum class DisplayMode {
        PROFILE,
        ACHIEVEMENT,
    }

    private val binding: UsersStreakComponentBinding
    private val activityDaysAdapter = ActivityDaysAdapter()
    private var onShareClickListener: (() -> Unit)? = null
    private var onChangeIconClickListener: (() -> Unit)? = null
    private var displayMode = DisplayMode.PROFILE

    init {
        binding = UsersStreakComponentBinding.inflate(LayoutInflater.from(context), this, true)
        binding.challengeStartedTextView.visibility = GONE
        binding.activityDaysRecyclerView.layoutManager = GridLayoutManager(context, 7, GridLayoutManager.VERTICAL, false)
        binding.activityDaysRecyclerView.adapter = activityDaysAdapter
        binding.chooseIconButton.setOnClickListener {
            onChangeIconClickListener?.invoke()
        }

        context.obtainStyledAttributes(attrs, R.styleable.UsersStreakComponent, defStyleAttr, 0).apply {
            val modeIndex = getInt(R.styleable.UsersStreakComponent_displayMode, -1)
            if (modeIndex >= 0) {
                displayMode = DisplayMode.entries[modeIndex]
            }
            recycle()
        }

        val (flameSize, streakTopMargin, recyclerTopMargin) = when (displayMode) {
            DisplayMode.PROFILE -> {
                binding.root.background = BackgroundFactory.INSTANCE.cardViewNormal(context, 24f, 1f)
                binding.freezeContainer.visibility = VISIBLE
                binding.daysOnStreak.textSize = 40f
                binding.shareStreakButtonCenter.visibility = GONE
                binding.shareStreakButtonTop.visibility = VISIBLE
                binding.shareStreakButtonTop.background =
                    BackgroundFactory.INSTANCE.secondaryButton(context, 12f, 1f)
                binding.shareStreakButtonTop.setOnClickListener {
                    onShareClickListener?.invoke()
                }
                Triple(
                    UIHelper.dip2px(context, 72f),
                    UIHelper.dip2px(context, -10f),
                    UIHelper.dip2px(context, 24f),
                )
            }

            DisplayMode.ACHIEVEMENT -> {
                binding.freezeContainer.visibility = GONE
                binding.daysOnStreak.textSize = 64f
                binding.shareStreakButtonTop.visibility = GONE
                binding.shareStreakButtonCenter.visibility = VISIBLE
                binding.shareStreakButtonCenter.setOnClickListener {
                    onShareClickListener?.invoke()
                }
                val topMargin = UIHelper.dip2px(context, 32f)
                (binding.shareStreakButtonCenter.layoutParams as LinearLayout.LayoutParams).topMargin = topMargin
                (binding.streakDaysChallengeText.layoutParams as LinearLayout.LayoutParams).topMargin =
                    UIHelper.dip2px(context, 24f)
                Triple(
                    UIHelper.dip2px(context, 100f),
                    UIHelper.dip2px(context, -20f),
                    topMargin,
                )
            }
        }

        binding.flameIcon.layoutParams = binding.flameIcon.layoutParams.apply {
            width = flameSize
            height = flameSize
        }
        (binding.daysOnStreak.layoutParams as LinearLayout.LayoutParams).topMargin = streakTopMargin
        (binding.activityDaysRecyclerView.layoutParams as LinearLayout.LayoutParams).topMargin =
            recyclerTopMargin
    }

    fun setOnShareClickListener(listener: () -> Unit) {
        onShareClickListener = listener
    }

    fun setOnChangeIconClickListener(listener: () -> Unit) {
        onChangeIconClickListener = listener
    }

    fun setData(
        streaksCount: Int,
        freezeCount: Int,
        streaks: List<StreakData>,
        challengeStreaksDays: List<Int>,
        challengeStreaksProgress: Int,
    ) {
        binding.daysOnStreak.text = streaksCount.toString()
        val quantityString = resources.getQuantityString(
            R.plurals.common_plural_days_without_digit_capitalized,
            streaksCount,
        )
        binding.daysOnStreakTitle.text = resources.getString(
            R.string.screen_profile_progress_streak_title,
            quantityString,
        )
        binding.freezeTextView.text = freezeCount.toString()
        activityDaysAdapter.submitList(streaks)
        binding.challengeStreaksProgressView.post {
            renderChallengeProgress(challengeStreaksDays, challengeStreaksProgress)
        }
    }

    private fun renderChallengeProgress(
        challengeStreaksDays: List<Int>,
        challengeStreaksProgress: Int,
    ) {
        val maxDay = challengeStreaksDays.lastOrNull() ?: return
        if (maxDay == 0) {
            return
        }

        val markerSize = UIHelper.dip2px(context, 34f)
        binding.challengeStreaksProgressView.setProgress(
            (challengeStreaksProgress / maxDay.toFloat()) * 100,
            0L,
            null,
        )
        binding.challengeStreaksDaysContainerFront.removeAllViews()
        binding.challengeStreaksDaysContainerBack.removeAllViews()

        val progressWidth = binding.challengeStreaksProgressView.width
        val inflater = LayoutInflater.from(context)
        var progress = challengeStreaksProgress

        challengeStreaksDays.forEach { day ->
            val translationX = (progressWidth * (day / maxDay.toFloat())) +
                UIHelper.dip2px(context, if (day == 0) 0f else -6f) * resources.layoutDirectionSign

            val dayBinding = StreakChallengeDayItemBinding.inflate(
                inflater,
                binding.challengeStreaksDaysContainerFront,
                true,
            )
            dayBinding.root.translationX = translationX
            dayBinding.dayTextView.text = day.toString()
            dayBinding.iconView.setBackgroundResource(
                if (progress < day) R.drawable.ic_gift_locked else R.drawable.ic_gift_unlocked,
            )

            View(context).apply {
                this.translationX = translationX
                layoutParams = FrameLayout.LayoutParams(markerSize, markerSize)
                setBackgroundResource(R.drawable.ic_gift_background)
                binding.challengeStreaksDaysContainerBack.addView(this)
            }
        }
    }

    fun showIconButton(iconRes: Int) {
        binding.chooseIconButton.visibility = VISIBLE
        binding.iconImageView.setImageResource(iconRes)
    }

    fun hideIconButton() {
        binding.chooseIconButton.visibility = GONE
    }

    fun showChallengeStartedText() {
        binding.challengeStartedTextView.visibility = VISIBLE
        (binding.streakDaysChallengeText.layoutParams as LinearLayout.LayoutParams).topMargin =
            UIHelper.dip2px(context, 24f)
    }

    private class ActivityDaysAdapter :
        ListAdapter<StreakData, ActivityDaysAdapter.ActivityDayViewHolder>(ActivityDaysDiffCallback()) {

        private val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.US)

        private val weekdayNames: List<String> by lazy {
            DateFormatSymbols(Locale(UserLanguageHelper.ENG_LANG_CODE)).shortWeekdays.map { weekday ->
                if (weekday.length <= 1) "" else weekday.substring(0, 2)
            }
        }

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ActivityDayViewHolder {
            val binding = UsersStreakActivityDayBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false,
            )
            return ActivityDayViewHolder(binding, weekdayNames, dateFormat)
        }

        override fun onBindViewHolder(holder: ActivityDayViewHolder, position: Int) {
            holder.bind(getItem(position))
        }

        class ActivityDayViewHolder(
            private val binding: UsersStreakActivityDayBinding,
            private val weekdayNames: List<String>,
            private val dateFormat: SimpleDateFormat,
        ) : RecyclerView.ViewHolder(binding.root) {

            fun bind(item: StreakData) {
                binding.dayIcon.setImageResource(
                    when {
                        item.isFreeze -> R.drawable.users_streak_day_freeze_bg
                        else -> when (parseStreakState(item.state)) {
                            UserStreakState.ACTIVE -> R.drawable.users_streak_day_active_bg
                            UserStreakState.MISSED -> R.drawable.users_streak_day_missed_bg
                            UserStreakState.FUTURE -> R.drawable.users_streak_day_future_bg
                        }
                    },
                )

                val parsedDate = dateFormat.parse(item.date)
                binding.dayLabel.text = parsedDate?.let { date ->
                    weekdayNames[date.dayOfWeek]
                }
                binding.dayLabel.setTextColor(
                    itemView.context.getColor(
                        if (parsedDate?.isToday == true) {
                            R.color.interface_int01
                        } else {
                            R.color.interface_int03
                        },
                    ),
                )
            }

            private fun parseStreakState(value: String): UserStreakState {
                return when (value) {
                    "ACTIVE" -> UserStreakState.ACTIVE
                    "MISSED" -> UserStreakState.MISSED
                    else -> UserStreakState.FUTURE
                }
            }
        }

        private class ActivityDaysDiffCallback : DiffUtil.ItemCallback<StreakData>() {
            override fun areItemsTheSame(oldItem: StreakData, newItem: StreakData): Boolean {
                return oldItem.date == newItem.date
            }

            override fun areContentsTheSame(oldItem: StreakData, newItem: StreakData): Boolean {
                return oldItem == newItem
            }
        }
    }
}
