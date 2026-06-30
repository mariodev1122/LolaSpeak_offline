package com.lolaspeak.lolaspeak.modules.halloffame.activity

import android.os.Bundle
import android.os.Parcelable
import android.util.DisplayMetrics
import android.view.View
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.LinearSmoothScroller
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.components.RecyclerViewSpacerItemDecoration
import com.lolaspeak.lolaspeak.databinding.ActivityHallOfFameBinding
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementKind
import com.lolaspeak.lolaspeak.modules.achievementlist.adapters.AchievementListAdapter
import com.lolaspeak.lolaspeak.modules.halloffame.HallOfFameConfigurator
import com.lolaspeak.lolaspeak.modules.halloffame.components.HallOfFameAchievementsContainer
import com.lolaspeak.lolaspeak.modules.halloffame.interactor.HallOfFameInteractorInput
import com.lolaspeak.lolaspeak.modules.halloffame.router.HallOfFameRouterInput

class HallOfFameActivity : LocalizedActivity(), HallOfFameActivityInput {

    private lateinit var interactor: HallOfFameInteractorInput
    private lateinit var router: HallOfFameRouterInput
    private lateinit var binding: ActivityHallOfFameBinding
    private lateinit var loscarAwardsAdapter: AchievementListAdapter
    private lateinit var lordOfTimeAdapter: AchievementListAdapter
    private lateinit var pronunciationGuruAdapter: AchievementListAdapter
    private lateinit var speakingMasterAdapter: AchievementListAdapter
    private lateinit var streakPowerAdapter: AchievementListAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHallOfFameBinding.inflate(layoutInflater)
        setContentView(binding.root)
        HallOfFameConfigurator.configure(this)
        configureView()
    }

    fun configure(interactor: HallOfFameInteractorInput, router: HallOfFameRouterInput) {
        this.interactor = interactor
        this.router = router
    }

    private fun configureView() {
        binding.closeButton.setOnClickListener { interactor.close() }
        loscarAwardsAdapter = configureAchievementSection(
            container = binding.loscarAwardsContainer,
            recyclerView = binding.loscarAwardsRecyclerView,
            kind = AchievementKind.LOSCAR_AWARDS,
            horizontalSpacing = 44,
        )
        lordOfTimeAdapter = configureAchievementSection(
            container = binding.lordOfTimeContainer,
            recyclerView = binding.lordOfTimeRecyclerView,
            kind = AchievementKind.LORD_OF_TIME,
            horizontalSpacing = 8,
        )
        pronunciationGuruAdapter = configureAchievementSection(
            container = binding.pronunciationGuruContainer,
            recyclerView = binding.pronunciationGuruRecyclerView,
            kind = AchievementKind.PRONUNCIATION_GURU,
            horizontalSpacing = 8,
        )
        speakingMasterAdapter = configureAchievementSection(
            container = binding.speakingMasterContainer,
            recyclerView = binding.speakingMasterRecyclerView,
            kind = AchievementKind.SPEAKING_MASTER,
            horizontalSpacing = 8,
        )
        streakPowerAdapter = configureAchievementSection(
            container = binding.streakPowerContainer,
            recyclerView = binding.streakPowerRecyclerView,
            kind = AchievementKind.STREAKS_POWER,
            horizontalSpacing = 8,
        )
    }

    private fun configureAchievementSection(
        container: HallOfFameAchievementsContainer,
        recyclerView: RecyclerView,
        kind: AchievementKind,
        horizontalSpacing: Int,
    ): AchievementListAdapter {
        container.setOnHeaderClickListener {
            container.performHapticFeedback()
            interactor.openAchievementList(kind)
        }
        recyclerView.addItemDecoration(getItemDecoration(horizontalSpacing))
        recyclerView.layoutManager = getLinearLayoutManager()
        val adapter = AchievementListAdapter(
            { interactor.openAchievementList(kind) },
            { item: AchievementItem -> interactor.openAchievement(item) },
            false,
        )
        recyclerView.adapter = adapter
        return adapter
    }

    private fun getLinearLayoutManager() = LinearLayoutManager(this, RecyclerView.HORIZONTAL, false)

    private fun getItemDecoration(horizontalSpacing: Int) =
        RecyclerViewSpacerItemDecoration(0, UIHelper.dip2px(this, horizontalSpacing.toFloat()), false)

    private fun smoothScrollToPosition(recyclerView: RecyclerView, position: Int) {
        val smoothScroller = object : LinearSmoothScroller(this) {
            override fun getHorizontalSnapPreference() = SNAP_TO_START
            override fun calculateSpeedPerPixel(displayMetrics: DisplayMetrics) =
                100.0f / displayMetrics.densityDpi
        }
        recyclerView.postDelayed({
            smoothScroller.targetPosition = position
            (recyclerView.layoutManager as? LinearLayoutManager)?.startSmoothScroll(smoothScroller)
        }, 300L)
    }

    private fun scrollAdapterToInProgress(recyclerView: RecyclerView, adapter: AchievementListAdapter) {
        smoothScrollToPosition(recyclerView, adapter.inProgressItemPosition)
    }

    override fun displayLoscarAwards(loscarAwardsItems: List<AchievementItem>) {
        loscarAwardsAdapter.submitList(loscarAwardsItems)
        scrollAdapterToInProgress(binding.loscarAwardsRecyclerView, loscarAwardsAdapter)
    }

    override fun displayCourse(courseId: Int) {
        router.openCourse(courseId)
    }

    override fun displayLordOfTime(lordOfTimeItems: List<AchievementItem>) {
        lordOfTimeAdapter.submitList(lordOfTimeItems)
        scrollAdapterToInProgress(binding.lordOfTimeRecyclerView, lordOfTimeAdapter)
    }

    override fun displayPronunciationGuru(pronunciationGuruItems: List<AchievementItem>) {
        pronunciationGuruAdapter.submitList(pronunciationGuruItems)
        scrollAdapterToInProgress(binding.pronunciationGuruRecyclerView, pronunciationGuruAdapter)
    }

    override fun displaySpeakingMaster(speakingMasterItems: List<AchievementItem>) {
        speakingMasterAdapter.submitList(speakingMasterItems)
        scrollAdapterToInProgress(binding.speakingMasterRecyclerView, speakingMasterAdapter)
    }

    override fun displayStreakPower(streakPowerItems: List<AchievementItem>) {
        streakPowerAdapter.submitList(streakPowerItems)
        scrollAdapterToInProgress(binding.streakPowerRecyclerView, streakPowerAdapter)
    }

    override fun displayAchievementsList(achievements: List<Parcelable>) {
        router.openAchievementsList(achievements)
    }

    override fun displayAchievement(item: AchievementItem, isNew: Boolean) {
        router.openAchievement(item, isNew)
    }

    override fun onResume() {
        super.onResume()
        interactor.onResume()
        scrollAdapterToInProgress(binding.loscarAwardsRecyclerView, loscarAwardsAdapter)
        scrollAdapterToInProgress(binding.lordOfTimeRecyclerView, lordOfTimeAdapter)
        scrollAdapterToInProgress(binding.pronunciationGuruRecyclerView, pronunciationGuruAdapter)
        scrollAdapterToInProgress(binding.speakingMasterRecyclerView, speakingMasterAdapter)
        scrollAdapterToInProgress(binding.streakPowerRecyclerView, streakPowerAdapter)
    }

    override fun close() {
        router.close()
    }

    override fun displayLoaderState(visible: Boolean) {
        binding.loader.visibility = if (visible) View.VISIBLE else View.GONE
    }
}
