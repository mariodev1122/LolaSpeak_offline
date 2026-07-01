package com.lolaspeak.lolaspeak.modules.leaderboard.components

import android.animation.ObjectAnimator
import android.content.Context
import android.util.AttributeSet
import android.view.LayoutInflater
import android.view.View
import android.view.animation.LinearInterpolator
import android.widget.ImageView
import android.widget.LinearLayout
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.content.ContextCompat
import androidx.core.view.doOnLayout
import androidx.core.view.isVisible
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager2.widget.ViewPager2
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.LeaderboardComponentBinding
import com.lolaspeak.lolaspeak.extensions.getFullScreenSize
import com.lolaspeak.lolaspeak.extensions.layoutDirectionSign
import com.lolaspeak.lolaspeak.helpers.RecyclerViewCollapsingHeaderHelper
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.leaderboard.adapters.LeaderboardLeagueItemAdapter
import com.lolaspeak.lolaspeak.modules.leaderboard.adapters.LeaderboardUserItemAdapter
import com.lolaspeak.lolaspeak.modules.leaderboard.model.LeaderboardLeagueItem
import com.lolaspeak.lolaspeak.modules.leaderboard.model.LeaderboardUserItem
import com.lolaspeak.lolaspeak.modules.leaderboard.model.LeaderboardZone
import com.lolaspeak.lolaspeak.networking.DownloadImageTask
import java.util.Date
import kotlin.math.abs

class LeaderboardComponent @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0,
) : ConstraintLayout(context, attrs, defStyleAttr) {

    val binding: LeaderboardComponentBinding =
        LeaderboardComponentBinding.inflate(LayoutInflater.from(context), this)

    private val leaderboardLeagueItemAdapter = LeaderboardLeagueItemAdapter()
    private val leaderboardUserItemAdapter = LeaderboardUserItemAdapter()
    private var collapsedTriggerHeight = UIHelper.dip2px(context, 96f)

    private val starImageAnimator: ObjectAnimator
    private val starImageCollapsedAnimator: ObjectAnimator

    init {
        starImageAnimator = ObjectAnimator.ofFloat(binding.starImage, View.ROTATION, 0f, 360f).apply {
            duration = 30000L
            repeatCount = ObjectAnimator.INFINITE
            interpolator = LinearInterpolator()
            start()
        }
        starImageCollapsedAnimator = ObjectAnimator.ofFloat(
            binding.starImageCollapsed,
            View.ROTATION,
            0f,
            360f,
        ).apply {
            duration = 30000L
            repeatCount = ObjectAnimator.INFINITE
            interpolator = LinearInterpolator()
            start()
        }
        binding.leaguesViewPager.adapter = leaderboardLeagueItemAdapter
        binding.leaguesViewPager.isUserInputEnabled = false
        (binding.leaguesViewPager.getChildAt(0) as RecyclerView).overScrollMode = RecyclerView.OVER_SCROLL_NEVER
        val minScale = 0.45f
        val pageMargin = UIHelper.dip2px(context, ((1 - minScale) * 70f) / 2f)
        val translationFactor = (context.getFullScreenSize().width / 2f - UIHelper.dip2px(context, 107.45f)) / 3f
        binding.leaguesViewPager.setPageTransformer { page, position ->
            val clampedPosition = position.coerceIn(-1f, 1f)
            val scale = (1 - abs(clampedPosition)) + minScale * abs(clampedPosition)
            page.scaleX = scale
            page.scaleY = scale
            val translationX = (clampedPosition * pageMargin - 2 * position * pageMargin) + position * translationFactor
            page.translationX = translationX * resources.layoutDirectionSign
        }
        binding.usersRecyclerView.layoutManager = LinearLayoutManager(context)
        binding.usersRecyclerView.itemAnimator = null
        binding.usersRecyclerView.adapter = leaderboardUserItemAdapter
    }

    fun setTopPadding(topPadding: Int) {
        val ctx = context ?: return
        binding.usersRecyclerView.apply {
            setPadding(
                paddingLeft,
                UIHelper.dip2px(ctx, 230f) + topPadding,
                paddingRight,
                paddingBottom,
            )
        }
        binding.expandedHeader.apply {
            setPadding(paddingLeft, topPadding, paddingRight, paddingBottom)
            layoutParams = layoutParams.apply {
                height = UIHelper.dip2px(ctx, 230f) + topPadding
            }
        }
        binding.collapsedHeaderContent.apply {
            setPadding(paddingLeft, topPadding, paddingRight, paddingBottom)
            layoutParams = layoutParams.apply {
                height = UIHelper.dip2px(ctx, 80f) + topPadding
            }
        }
        collapsedTriggerHeight = UIHelper.dip2px(ctx, 96f) + topPadding
    }

    fun initCollapsableHeader() {
        RecyclerViewCollapsingHeaderHelper.setup(
            binding.usersRecyclerView,
            binding.expandedHeader,
            binding.collapsedHeader,
            collapsedTriggerHeight,
        )
    }

    fun setData(
        endTimestamp: Long,
        leagues: List<LeaderboardLeagueItem>,
        users: List<LeaderboardUserItem>,
    ) {
        val timeLeft = endTimestamp - Date().time
        val timeLeftText = when {
            timeLeft < 3_600_000 -> {
                val minutes = (timeLeft / 60_000).toInt()
                resources.getQuantityString(R.plurals.common_plural_minutes_left, minutes, minutes)
            }
            timeLeft < 86_400_000 -> {
                val hours = (timeLeft / 3_600_000).toInt()
                resources.getQuantityString(R.plurals.common_plural_hours_left, hours, hours)
            }
            else -> {
                val days = (timeLeft / 86_400_000).toInt()
                resources.getQuantityString(R.plurals.common_plural_days_left, days, days)
            }
        }
        val mutableUsers = users.toMutableList()
        val meUser = users.firstOrNull { it.me }

        binding.timeLeftView.text = timeLeftText

        if (leagues.isNotEmpty()) {
            binding.leaguesViewPager.offscreenPageLimit = leagues.size
            val currentLeagueIndex = leagues.indexOfFirst { it.current }.takeIf { it >= 0 } ?: 0
            val currentLeague = leagues.getOrNull(currentLeagueIndex)
            val leagueName = currentLeague?.name.orEmpty()
            binding.leagueTitle.text = leagueName
            binding.leagueTitleCollapsed.text = leagueName
            DownloadImageTask(binding.leagueImageCollapsed).execute(currentLeague?.image, null)
            leaderboardLeagueItemAdapter.submitList(leagues) {
                binding.leaguesViewPager.setCurrentItem(currentLeagueIndex, false)
            }
        }

        binding.hintTextView.isVisible = false
        binding.noXpItemView.root.isVisible = false

        if (meUser != null && context != null) {
            if (meUser.xp == 0) {
                binding.hintTextView.setText(R.string.screen_leaderboard_complete_lesson)
                binding.hintTextView.setTextColor(ContextCompat.getColor(context, R.color.m_white_08))
                binding.hintTextView.isVisible = true
                mutableUsers.remove(meUser)
                mutableUsers.replaceAllIndexed { index, user ->
                    user.copy(position = index + 1)
                }
                binding.noXpItemView.root.isVisible = true
                binding.noXpItemView.noXpNameTextView.text = resources.getString(
                    R.string.screen_leaderboard_you,
                    meUser.name,
                )
                DownloadImageTask(binding.noXpItemView.noXpAvatarView).execute(meUser.avatar, null)
            } else {
                when {
                    meUser.position in 4..5 -> {
                        binding.hintTextView.setText(R.string.screen_leaderboard_in_the_top_5)
                        binding.hintTextView.setTextColor(ContextCompat.getColor(context, R.color.m_white_08))
                        binding.hintTextView.isVisible = true
                    }
                    meUser.zone == LeaderboardZone.DEMOTION -> {
                        binding.hintTextView.setText(R.string.screen_leaderboard_close_to_dropping_out)
                        binding.hintTextView.setTextColor(ContextCompat.getColor(context, R.color.warnings_red))
                        binding.hintTextView.isVisible = true
                    }
                }
            }
        }

        val promotionUsers = mutableUsers.filter { it.zone == LeaderboardZone.PROMOTION }.toMutableList()
        val middleUsers = mutableUsers.filter { it.zone == LeaderboardZone.MIDDLE }
        val demotionUsers = mutableUsers.filter { it.zone == LeaderboardZone.DEMOTION }.toMutableList()

        if (promotionUsers.isNotEmpty()) {
            promotionUsers.add(LeaderboardUserItem(-1, LeaderboardZone.PROMOTION))
            promotionUsers.forEachIndexed { index, user ->
                user.topColorFraction = index.toFloat() / promotionUsers.size
                user.bottomColorFraction = (index + 1).toFloat() / promotionUsers.size
            }
        }
        if (demotionUsers.isNotEmpty()) {
            demotionUsers.add(0, LeaderboardUserItem(-2, LeaderboardZone.DEMOTION))
            demotionUsers.forEachIndexed { index, user ->
                user.topColorFraction = index.toFloat() / demotionUsers.size
                user.bottomColorFraction = (index + 1).toFloat() / demotionUsers.size
            }
        }

        val combinedUsers = promotionUsers + middleUsers + demotionUsers
        leaderboardUserItemAdapter.submitList(combinedUsers) {
            if (meUser == null || meUser.xp == 0) return@submitList
            val userIndex = combinedUsers.indexOf(meUser)
            if (userIndex == -1) return@submitList
            this@LeaderboardComponent.doOnLayout {
                centerUserItem(binding.usersRecyclerView, userIndex)
            }
        }
    }

    private fun centerUserItem(recyclerView: RecyclerView, position: Int) {
        val linearLayoutManager = recyclerView.layoutManager as? LinearLayoutManager ?: return
        var targetPosition = position
        if (position >= linearLayoutManager.findFirstVisibleItemPosition()) {
            targetPosition = position + 2
        }
        recyclerView.smoothScrollToPosition(targetPosition)
    }

    override fun onDetachedFromWindow() {
        super.onDetachedFromWindow()
        starImageAnimator.cancel()
        starImageCollapsedAnimator.cancel()
    }

    private inline fun <T> MutableList<T>.replaceAllIndexed(transform: (Int, T) -> T) {
        for (index in indices) {
            this[index] = transform(index, this[index])
        }
    }
}
