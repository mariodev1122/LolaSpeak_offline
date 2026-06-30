package com.lolaspeak.lolaspeak.modules.journey.interactor

import com.lolaspeak.lolaspeak.components.FiveStarRateModal
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind
import com.lolaspeak.lolaspeak.modules.journey.model.JourneyData
import com.lolaspeak.lolaspeak.modules.journey.model.JourneyFlowData
import com.lolaspeak.lolaspeak.modules.journey.model.JourneyFlowType
import com.lolaspeak.lolaspeak.modules.journey.model.JourneyItem
import com.lolaspeak.lolaspeak.modules.journey.model.JourneyItemState
import com.lolaspeak.lolaspeak.modules.journey.model.JourneyItemType
import com.lolaspeak.lolaspeak.modules.journey.model.JourneyNextSectionItem
import com.lolaspeak.lolaspeak.modules.journey.model.NewJourneyItemFeedback
import com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworkingInput
import com.lolaspeak.lolaspeak.modules.journey.presenter.JourneyPresenterInput
import com.lolaspeak.lolaspeak.modules.leaderboard.model.LeaderboardZone
import com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworkingInput
import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultData
import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultLeague
import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultUser
import com.lolaspeak.lolaspeak.modules.profile.model.LeaderboardButtonsData
import com.lolaspeak.lolaspeak.modules.profile.networking.ProfileNetworkingInput
import com.lolaspeak.lolaspeak.modules.readingchats.model.ChatDifficulty
import com.lolaspeak.lolaspeak.networking.model.achievements.AchievementsProgressData
import com.lolaspeak.lolaspeak.networking.model.feedbacks.JourneyItemFeedbackRequestData
import com.lolaspeak.lolaspeak.networking.model.feedbacks.NewJourneyItemFeedbackRequestData
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyResponse
import com.lolaspeak.lolaspeak.networking.model.journey.JourneySection
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyUnit
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyUnitItem
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyUpdates
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest
import com.lolaspeak.lolaspeak.networking.model.journey_v4.JourneyNextSection
import com.lolaspeak.lolaspeak.networking.model.journey_v4.JourneyResponseV4
import com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardMyXpResponse
import com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardResultData as NetworkLeaderboardResultData
import com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardResultResponse
import com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.PracticeRateSource
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.JourneySectionType
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.LeaderboardSource
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import com.lolaspeak.lolaspeak.services.leaderboard.LeaderboardMyXpServiceInput
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import com.lolaspeak.lolaspeak.services.paywall.PaywallServiceInput
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigServiceInput
import com.lolaspeak.lolaspeak.services.user.User
import com.lolaspeak.lolaspeak.services.user.UserInput
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import kotlin.math.abs
import kotlin.math.sign

class JourneyInteractor(
    private val presenter: JourneyPresenterInput,
    private val localStorage: LocalStorageInput,
    private val paywallService: PaywallServiceInput,
    private val journeyNetworking: JourneyNetworkingInput,
    private val profileNetworking: ProfileNetworkingInput,
    private val leaderboardNetworking: LeaderboardNetworkingInput,
    private val remoteConfigService: RemoteConfigServiceInput,
    private val leaderboardMyXpService: LeaderboardMyXpServiceInput,
    private val mixpanelAnalytics: MixpanelAnalyticsInput,
    private val internalAnalytics: InternalAnalyticsInput,
    private val internalAnalyticsV2: InternalAnalyticsV2Input,
) : JourneyInteractorInput, CoroutineScope by MainScope() {

    private val user: UserInput = User()
    private var journeyFlowData: JourneyFlowData? = null
    private var journeyItems: List<JourneyItem> = emptyList()
    private val shownJourneyNotifications = mutableSetOf<JourneyItemType>()
    private var isJourneyScreenVisible: Boolean = false
    private var journeyTabOpenedEventTracked: Boolean = false
    private var highlightedIndex: Int = -1
    private var highlightedItem: JourneyItem? = null
    private var initializationJob: Job? = null
    private var lastEpisodeId: Int? = null
    private var lastCourseId: Int? = null
    private var lastOpenedJourneyItem: JourneyItem? = null
    private var visibleSectionNumber: Int = -1
    private var isFirstScroll: Boolean = true
    private var returningFromPractice: Boolean = false
    private var canShowWidgetPicker: Boolean = false
    private var selectedSectionId: Int = -1
    private var inProgressSectionId: Int = -1
    private var currentSectionName: String = ""
    private var currentSectionImage: String = ""
    private var currentSectionLessons: Int = 0
    private var nextSectionItem: JourneyNextSectionItem? = null
    private var journeyItemTypeSettingsMode: FiveStarRateModal.JourneyItemTypeSettingsMode =
        FiveStarRateModal.JourneyItemTypeSettingsMode.HIDDEN

    private var isFirstJourneyLoad: Boolean = true

    override fun onViewCreated() {
        presenter.notifyFirstLoadStarted()
        isFirstJourneyLoad = true
    }

    override fun onPause() {
        isJourneyScreenVisible = false
    }

    override fun onResume() {
        isJourneyScreenVisible = true
        initializationJob?.cancel()
        initializationJob = launch(Dispatchers.IO) {
            val leaderboardMyXp = leaderboardNetworking.getLeaderboardMyXp() as? LeaderboardMyXpResponse
            if (leaderboardMyXp != null) {
                val previousXp = leaderboardMyXpService.myXpData?.userXp
                val currentXp = leaderboardMyXp.data.userXp
                val xpDelta = if (previousXp != null && currentXp != null && currentXp > previousXp) {
                    currentXp - previousXp
                } else {
                    null
                }
                val buttonsData = LeaderboardButtonsData(leaderboardMyXp)
                withContext(Dispatchers.Main) {
                    presenter.presentLeaderboardButton(buttonsData, xpDelta)
                }
                leaderboardMyXpService.myXpData = leaderboardMyXp.data
            }
            withContext(Dispatchers.Main) {
                presenter.presentHeader(journeyFlowData?.currentFlow == JourneyFlowType.V3)
            }
            updateAllJourneyItems(isFirstLoad = isFirstJourneyLoad)
        }
    }

    override fun selectedEnglishLevelChanged() {
        isFirstScroll = true
        presenter.presentCurrentPosition()
        launch(Dispatchers.IO) {
            isFirstScroll = true
            selectedSectionId = -1
            inProgressSectionId = -1
            updateAllJourneyItems(isFirstLoad = false)
        }
    }

    override fun setCanShowWidgetPicker(canShowWidgetPicker: Boolean) {
        this.canShowWidgetPicker = canShowWidgetPicker
    }

    override fun setReturnedFromPractice() {
        returningFromPractice = true
    }

    override fun setCurrentSectionId(selectedSectionId: Int) {
        if (selectedSectionId == -1 || selectedSectionId == this.selectedSectionId) return
        this.selectedSectionId = selectedSectionId
        presenter.presentJourneyItems(emptyList())
        presenter.presentNextSections(emptyList())
        presenter.presentLoaderState(true)
    }

    private suspend fun checkCurrentItem() = coroutineScope {
        val item = highlightedItem ?: return@coroutineScope
        val updates = journeyNetworking.checkJourneyUpdates(
            item.unitId,
            item.type.name,
            item.state.name,
        ) as? JourneyUpdates ?: return@coroutineScope
        if (!updates.modified) return@coroutineScope
        launch {
            internalAnalytics.eventJourneysItemFinished(item.type.name)
        }
        withContext(Dispatchers.Main) {
            showJourneyItems()
        }
    }

    private suspend fun updateAllJourneyItems(isFirstLoad: Boolean) {
        if (journeyFlowData == null) {
            journeyFlowData = journeyNetworking.getJourneyFlowVersion() as? JourneyFlowData
        }
        val newJourney = journeyFlowData?.currentFlow == JourneyFlowType.V3
        val journeyData = if (newJourney) {
            val response = if (selectedSectionId != -1) {
                journeyNetworking.getJourneysNewFlow(selectedSectionId) as? JourneyResponseV4
            } else {
                journeyNetworking.getJourneysNewFlow() as? JourneyResponseV4
            } ?: run {
                finishJourneyLoad(isFirstLoad)
                return
            }
            currentSectionName = response.journeySections.currentSection.name
            currentSectionImage = response.journeySections.currentSection.image.orEmpty()
            currentSectionLessons = response.journeySections.currentSection.units
                .flatMap { it.items }
                .size
            nextSectionItem = response.journeySections.nextSection.toPresentationItem()
            journeyItemTypeSettingsMode = if (response.journeySections.itemTypesDisablingAllowed) {
                FiveStarRateModal.JourneyItemTypeSettingsMode.SETTINGS_BUTTON_ONLY
            } else {
                FiveStarRateModal.JourneyItemTypeSettingsMode.HIDDEN
            }
            JourneyData(response)
        } else {
            val response = journeyNetworking.getJourneysOldFlow() as? JourneyResponse ?: run {
                finishJourneyLoad(isFirstLoad)
                return
            }
            updateStatusButtonsOldFlow(response)
            JourneyData(response)
        }
        val tempJourneyItems = buildJourneyItems(journeyData.journeySections, newJourney)
        journeyItems = tempJourneyItems
        highlightedIndex = tempJourneyItems.indexOfFirst {
            it.state == JourneyItemState.CURRENT || it.state == JourneyItemState.LOCKED
        }
        highlightedItem = tempJourneyItems.getOrNull(highlightedIndex)
        val imagesToCache = tempJourneyItems
            .filter { it.largePreviewImage.isNotEmpty() }
            .map { it.largePreviewImage }
            .distinct()
        withContext(Dispatchers.Main) {
            presenter.preloadPreviewImages(imagesToCache)
        }
        val allItemsCompleted = getAllItemsCompleted(tempJourneyItems)
        trackJourneyTabOpenedEvent(newJourney, allItemsCompleted)
        if (returningFromPractice) {
            returningFromPractice = false
            if (newJourney) checkNewJourneyFeedbackNeeded() else checkOldJourneyFeedbackNeeded()
        }
        withContext(Dispatchers.Main) {
            if (journeyData.congratulationNeeded) {
                showUnitCompletedCongratulation(
                    journeyData.unitsPassedCount,
                    false,
                    0,
                    "",
                    "",
                    0,
                )
            } else if (isJourneyScreenVisible) {
                checkNewAchievements()
            }
            presenter.presentStreakButton(journeyData.streaksCount, journeyData.streakActivated)
            presenter.presentCurrentSectionName(currentSectionName)
            showJourneyItems()
            presenter.presentLoaderState(false)
        }
        finishJourneyLoad(isFirstLoad)
        isFirstJourneyLoad = false
        checkLockedItem()
        checkCurrentItem()
    }

    private suspend fun finishJourneyLoad(isFirstLoad: Boolean) {
        withContext(Dispatchers.Main) {
            if (isFirstLoad) {
                presenter.notifyFirstLoadCompleted()
            } else {
                presenter.hideParentLoader()
            }
        }
    }

    private suspend fun updateStatusButtonsOldFlow(response: JourneyResponse) {
        withContext(Dispatchers.Main) {
            presenter.presentStreakButton(response.streaksCount, response.streakActivated)
        }
    }

    private fun buildJourneyItems(sections: List<JourneySection>, newJourney: Boolean): List<JourneyItem> {
        val items = mutableListOf<JourneyItem>()
        var unitNumber = 0
        for (section in sections) {
            for (unit in section.units) {
                unitNumber++
                items.add(createUnitItem(section, unit, unitNumber, newJourney))
                for (unitItem in unit.items) {
                    items.add(unitItem.toJourneyItem(section, unit, unitNumber, newJourney))
                }
            }
        }
        return items
    }

    private fun createUnitItem(
        section: JourneySection,
        unit: JourneyUnit,
        unitNumber: Int,
        newJourney: Boolean,
    ): JourneyItem {
        val unitState = when {
            unit.completed -> JourneyItemState.COMPLETED
            unit.items.any { JourneyItemState.parse(it.state) == JourneyItemState.CURRENT } ->
                JourneyItemState.CURRENT
            unit.items.any { JourneyItemState.parse(it.state) == JourneyItemState.LOCKED } ->
                JourneyItemState.LOCKED
            else -> JourneyItemState.FUTURE
        }
        return JourneyItem(
            courseId = Integer.valueOf(0),
            coverImage = "",
            coverVideo = "",
            englishLevel = "",
            id = unit.id,
            improveEpisodesPronunciation = false,
            isGuidedSpeaking = false,
            isLoscarMode = false,
            itemId = unit.id,
            largePreviewImage = "",
            largePreviewVideo = "",
            sectionName = section.name,
            sectionNumber = section.position,
            type = if (newJourney) JourneyItemType.UNIT_NEW else JourneyItemType.UNIT,
            unitId = unit.id,
            unitName = unit.name,
            unitNumber = unitNumber,
            useReadAndSpeakMode = false,
            state = unitState,
        )
    }

    private fun JourneyUnitItem.toJourneyItem(
        section: JourneySection,
        unit: JourneyUnit,
        unitNumber: Int,
        newJourney: Boolean,
    ): JourneyItem = JourneyItem(
        courseId = courseId.toInt(),
        coverImage = coverImage,
        coverVideo = coverVideo,
        englishLevel = englishLevel,
        id = id,
        improveEpisodesPronunciation = improveEpisodesPronunciation,
        isGuidedSpeaking = isGuidedSpeaking,
        isLoscarMode = isLoscarMode,
        itemId = itemId,
        largePreviewImage = largePreviewImage,
        largePreviewVideo = largePreviewVideo,
        sectionName = section.name,
        sectionNumber = section.position,
        type = JourneyItemType.parseFromJourney(type, isGuidedSpeaking, newJourney),
        unitId = unit.id,
        unitName = unit.name,
        unitNumber = unitNumber,
        useReadAndSpeakMode = useReadAndSpeakMode,
        state = JourneyItemState.parse(state),
        started = started,
    )

    private fun JourneyNextSection.toPresentationItem(): JourneyNextSectionItem {
        return JourneyNextSectionItem(
            available = true,
            description = description,
            id = id,
            image = image,
            name = name,
            position = position,
            showViewAllButton = true,
            totalLessons = numberOfItems,
        )
    }

    private fun getAllItemsCompleted(items: List<JourneyItem>): Boolean {
        val contentItems = items.filter {
            it.type != JourneyItemType.UNIT && it.type != JourneyItemType.UNIT_NEW
        }
        if (contentItems.isEmpty()) return true
        return contentItems.all {
            it.state == JourneyItemState.COMPLETED || it.state == JourneyItemState.COMPLETED_LOCKED
        }
    }

    private fun trackJourneyTabOpenedEvent(newJourney: Boolean, allItemsCompleted: Boolean) {
        if (!isJourneyScreenVisible || journeyTabOpenedEventTracked) return
        journeyTabOpenedEventTracked = true
        if (newJourney) {
            val sectionType = if (allItemsCompleted) JourneySectionType.OLD else JourneySectionType.CURRENT
            mixpanelAnalytics.JOURNEY_TAB_OPENED(sectionType)
        } else {
            mixpanelAnalytics.JOURNEY_TAB_OPENED(JourneySectionType.OLD)
        }
    }

    private fun checkLockedItem() {
        if (isJourneyScreenVisible && highlightedItem?.state == JourneyItemState.LOCKED) {
            presenter.presentLockedJourneyContentHint()
        }
    }

    private fun showUnitCompletedCongratulation(
        unitsPassedCount: Int,
        showSectionCompleted: Boolean,
        sectionNumber: Int,
        sectionName: String,
        sectionImage: String,
        sectionLessons: Int,
    ) {
        mixpanelAnalytics.JOURNEY_UNIT_COMPLETED()
        if (showSectionCompleted) {
            mixpanelAnalytics.JOURNEY_SECTION_COMPLETED()
        }
        presenter.presentUnitCompleted(
            unitsPassedCount,
            showSectionCompleted,
            sectionNumber,
            sectionName,
            sectionImage,
            sectionLessons,
        )
    }

    private fun showJourneyItems() {
        presenter.presentJourneyItems(journeyItems)
        val nextSections = nextSectionItem?.let { listOf(it) } ?: emptyList()
        presenter.presentNextSections(nextSections)
        presenter.presentCurrentPosition()
        requestJourneyFlowNotification()
    }

    private fun checkNewJourneyFeedbackNeeded() {
        val wordsPracticeCount = localStorage.getWordsPracticeCount(user.id)
        val shouldShowWidget = (wordsPracticeCount - 1) % 15 == 0 &&
            !localStorage.getDailyWordsWidgetModalShown(user.id, wordsPracticeCount)
        val lastType = lastOpenedJourneyItem?.type
        if (canShowWidgetPicker && shouldShowWidget &&
            (lastType == JourneyItemType.WORDS || lastType == JourneyItemType.WORDS_IN_PROGRESS)
        ) {
            localStorage.setDailyWordsWidgetModalShown(user.id, wordsPracticeCount, true)
            presenter.presentDailyWordsWidgetModal()
            return
        }
        showFiveStarRateFeedback()
    }

    private fun checkOldJourneyFeedbackNeeded() {
        val lastItem = lastOpenedJourneyItem
        if (lastItem?.unitNumber == 1 && lastItem.sectionNumber == 1 && lastItem.type == JourneyItemType.EPISODES) {
            return
        }
        if (lastItem?.unitNumber == 1 && lastItem.sectionNumber == 1 && lastItem.type == JourneyItemType.TIPS) {
            if (!localStorage.getOneOffUserFeedbackShown(user.id)) {
                localStorage.setOneOffUserFeedbackShown(user.id, true)
                val nextItem = journeyItems.getOrNull(1)
                presenter.presentFeedbackModal(
                    FeedbackDialogKind.FEEDBACK_EPISODE,
                    nextItem?.id ?: 0,
                    nextItem?.courseId?.toInt() ?: 0,
                )
                return
            }
            showFiveStarRateFeedback()
            return
        }
        if (lastEpisodeId != null && lastCourseId != null) {
            if (!localStorage.getCourseUserFeedbackShown(user.id, lastCourseId.toString())) {
                launch(Dispatchers.IO) {
                    val completed = journeyNetworking.checkCourseIsCompleted(lastCourseId!!)
                    if (completed != null) {
                        withContext(Dispatchers.Main) {
                            showFiveStarRateFeedback()
                        }
                    }
                }
                return
            }
        }
        showFiveStarRateFeedback()
    }

    override fun sendFiveStarRateResult(result: Int, requestJourneySettings: Boolean, requestToDisableItemType: Boolean) {
        val lastItem = lastOpenedJourneyItem ?: run {
            trackPracticeRateEvent(result)
            return
        }
        val flow = journeyFlowData?.currentFlow
        when {
            flow != JourneyFlowType.V3 -> {
                launch(Dispatchers.IO) {
                    journeyNetworking.startStreakChallenge()
                }
            }
            result > 3 || requestJourneySettings -> {
                launch(Dispatchers.IO) {
                    journeyNetworking.startStreakChallenge()
                }
                if (requestJourneySettings) requestJourneySettingsActivity()
            }
            else -> {
                presenter.presentNewJourneyItemTextFeedback(
                    NewJourneyItemFeedback(
                        currentGlobalPosition = -1,
                        episodeTips = lastItem.type == JourneyItemType.TIPS,
                        itemId = lastItem.itemId,
                        rate = result,
                        unitId = lastItem.unitId,
                    ),
                )
                if (requestToDisableItemType) {
                    launch(Dispatchers.IO) {
                        journeyNetworking.startStreakChallenge()
                    }
                }
            }
        }
        trackPracticeRateEvent(result)
    }

    override fun sendFiveStarRateSkip() {
        if (lastOpenedJourneyItem != null && journeyFlowData?.currentFlow == JourneyFlowType.V3) {
            launch(Dispatchers.IO) {
                journeyNetworking.startStreakChallenge()
            }
        }
        trackPracticeRateEvent(null)
    }

    private fun trackPracticeRateEvent(rate: Int?) {
        launch(Dispatchers.IO) {
            val item = lastOpenedJourneyItem ?: return@launch
            internalAnalyticsV2.practiceRate(
                PracticeRateSource.JOURNEY,
                rate,
                item.unitId,
                item.type.settingsValue,
            )
        }
    }

    override fun requestProfile(scrollToStreak: Boolean) = presenter.presentProfile(scrollToStreak)

    override fun requestSelectedWordsPractice(wordsToLearn: List<Integer>) {
        val lastItem = lastOpenedJourneyItem ?: return
        if (lastItem.type == JourneyItemType.WORDS) {
            lastItem.started = true
            presenter.presentWordsPractice(lastItem.id, JourneyWordsProgressRequest.TYPE_WORDS)
        }
    }

    override fun trackDailyWordsWidgetModalResult(result: Boolean) {
        if (result) {
            mixpanelAnalytics.WIDGET_ADD(Source.JOURNEY)
        } else {
            mixpanelAnalytics.WIDGET_SKIP(Source.JOURNEY)
        }
    }

    override fun requestSectionsList() = presenter.presentSectionsList()

    override fun requestNextSection(nextSection: JourneyNextSectionItem) {
        if (nextSection.available) {
            setCurrentSectionId(nextSection.id)
            onResume()
        } else {
            presenter.presentFutureJourneyContentHint()
        }
    }

    override fun onFirstPaywallClosed() {
        val firstContentItem = journeyItems.firstOrNull {
            it.type != JourneyItemType.UNIT && it.type != JourneyItemType.UNIT_NEW
        } ?: return
        openJourneyItem(firstContentItem)
    }

    override fun trackFiveStarRateExtendedUIEvent() {
        lastOpenedJourneyItem?.let {
            mixpanelAnalytics.JOURNEY_SETTINGS_EXTENDED_FEEDBACK_MODAL(it.type.settingsValue)
        }
    }

    override fun requestLeaderboard() {
        mixpanelAnalytics.LEADERBOARD_TABLE_VIEW(LeaderboardSource.JOURNEY_HEADER)
        presenter.presentLeaderboard()
    }

    override fun requestCompetitionStart(source: LeaderboardSource) {
        mixpanelAnalytics.LEADERBOARD_JOIN_VIEW(source)
        presenter.presentCompetitionStart()
    }

    override fun requestGiftPurchaseScreen() = presenter.presentGiftPurchaseScreen()

    override fun showFiveStarRateFeedback() {
        val itemType = lastOpenedJourneyItem?.type ?: return
        presenter.presentFiveStarRateModal(
            journeyItemTypeSettingsMode,
            itemType,
        )
    }

    private fun checkNewAchievements() {
        launch(Dispatchers.IO) {
            val achievementsProgressDeferred = async {
                profileNetworking.getAchievementsProgress() as? AchievementsProgressData
            }
            val leaderboardResultDeferred = async {
                leaderboardNetworking.checkLeaderboardResult() as? LeaderboardResultResponse
            }
            val achievementsProgress = achievementsProgressDeferred.await() ?: return@launch
            val leaderboardResult = leaderboardResultDeferred.await()
            val earnedAwards = achievementsProgress.completed.map { AchievementItem(it) }
            withContext(Dispatchers.Main) {
                achievementsProgress.currentStreak?.let { presenter.presentStreakDayCompleted(it) }
                for (achievementItem in earnedAwards) {
                    presenter.presentAchievement(achievementItem)
                    mixpanelAnalytics.ACHIEVEMENTS_VIEW_ACHIEVEMENT(
                        Source.JOURNEY,
                        achievementItem.kind,
                        achievementItem.level,
                    )
                }
            }
            val resultData = leaderboardResult?.data ?: return@launch
            withContext(Dispatchers.Main) {
                presenter.presentLeaderboardResult(resultData.toPresentationModel())
            }
        }
    }

    private fun requestJourneyFlowNotification() {
        if (!isJourneyScreenVisible) return
        if (journeyFlowData?.currentFlow == JourneyFlowType.V3) return
        val item = highlightedItem ?: return
        if (shownJourneyNotifications.contains(item.type)) return
        presenter.presentJourneyFlowNotification(item.type)
        shownJourneyNotifications.add(item.type)
    }

    override fun requestSectionDataOld(firstVisibleItemPosition: Int) {
        if (journeyFlowData?.currentFlow != JourneyFlowType.V2) return
        val item = journeyItems.getOrNull(firstVisibleItemPosition) ?: return
        val hadPreviousSection = visibleSectionNumber != -1
        if (visibleSectionNumber != item.sectionNumber) {
            visibleSectionNumber = item.sectionNumber
            presenter.presentSectionDataOld(item.sectionNumber, item.sectionName, hadPreviousSection)
        }
    }

    override fun requestScrollToCurrentItem(fromPosition: Int) {
        val previousItem = journeyItems.getOrNull(highlightedIndex - 1)
        val isUnitItem = previousItem?.type == JourneyItemType.UNIT ||
            previousItem?.type == JourneyItemType.UNIT_NEW
        var targetIndex = highlightedIndex
        if (isUnitItem) targetIndex--
        if (isFirstScroll) {
            isFirstScroll = false
            presenter.presentInstantScrollToPosition(targetIndex, isUnitItem)
            return
        }
        val scrollDirection = sign((targetIndex - fromPosition).toFloat()).toInt()
        if (abs(targetIndex - fromPosition) < 20) {
            presenter.presentSmoothScrollToPosition(targetIndex, isUnitItem)
        } else {
            presenter.presentInstantScrollToPosition(targetIndex - scrollDirection * 20, isUnitItem)
            presenter.presentSmoothScrollToPosition(targetIndex, isUnitItem)
        }
    }

    override fun requestJourneySettingsActivity() = presenter.presentJourneySettingsActivity()

    override fun openJourneyItem(item: JourneyItem) {
        when (item.state) {
            JourneyItemState.CURRENT, JourneyItemState.COMPLETED -> when (item.type) {
                JourneyItemType.WORDS, JourneyItemType.WORDS_IN_PROGRESS -> openWords(item)
                JourneyItemType.EPISODES -> openEpisode(item)
                JourneyItemType.TIPS -> openEpisodeTips(item)
                JourneyItemType.PHRASES -> openPronunciation(item)
                JourneyItemType.WATCH_VIDEO -> openWatchVideo(item)
                JourneyItemType.CHATS, JourneyItemType.GUIDED_SPEAKING, JourneyItemType.FREE_SPEAKING ->
                    openChatPractice(item)
                else -> Unit
            }
            JourneyItemState.LOCKED, JourneyItemState.COMPLETED_LOCKED ->
                presenter.presentPaywall(Source.JOURNEY)
            JourneyItemState.FUTURE -> presenter.presentFutureJourneyContentHint()
            else -> Unit
        }
    }

    override fun requestPaywall(source: Source) = presenter.presentPaywall(source)

    private fun openWords(journeyItem: JourneyItem) {
        lastOpenedJourneyItem = journeyItem
        if (journeyItem.started) {
            val type = if (journeyItem.type == JourneyItemType.WORDS) {
                JourneyWordsProgressRequest.TYPE_WORDS
            } else {
                JourneyWordsProgressRequest.TYPE_WORDS_IN_PROGRESS
            }
            presenter.presentWordsPractice(journeyItem.id, type)
        } else {
            presenter.presentWordsToLearn(journeyItem.id)
        }
    }

    private fun openEpisode(journeyItem: JourneyItem) {
        lastEpisodeId = journeyItem.id
        lastCourseId = journeyItem.courseId?.toInt()
        lastOpenedJourneyItem = journeyItem
        val unitId = if (journeyFlowData?.currentFlow == JourneyFlowType.V3) null else journeyItem.unitId
        presenter.presentEpisode(
            journeyItem.id,
            unitId,
            journeyItem.isLoscarMode,
            journeyItem.useReadAndSpeakMode,
            journeyItem.improveEpisodesPronunciation,
        )
    }

    private fun openEpisodeTips(journeyItem: JourneyItem) {
        lastOpenedJourneyItem = journeyItem
        val unitId = if (journeyFlowData?.currentFlow == JourneyFlowType.V3) null else journeyItem.unitId
        launch(Dispatchers.IO) {
            if (journeyFlowData?.currentFlow == JourneyFlowType.V3) {
                journeyNetworking.saveJourneyV3ItemProgress(journeyItem.itemId, true)
            }
            withContext(Dispatchers.Main) {
                presenter.presentEpisodeTips(journeyItem.id, unitId)
            }
        }
    }

    private fun openPronunciation(journeyItem: JourneyItem) {
        lastOpenedJourneyItem = journeyItem
        val unitId = if (journeyFlowData?.currentFlow == JourneyFlowType.V3) null else journeyItem.unitId
        presenter.presentPronunciation(journeyItem.id, unitId)
    }

    private fun openWatchVideo(journeyItem: JourneyItem) {
        lastOpenedJourneyItem = journeyItem
        val unitId = if (journeyFlowData?.currentFlow == JourneyFlowType.V3) null else journeyItem.unitId
        launch(Dispatchers.IO) {
            if (journeyFlowData?.currentFlow == JourneyFlowType.V3) {
                journeyNetworking.saveJourneyV3ItemProgress(journeyItem.itemId, true)
            }
            withContext(Dispatchers.Main) {
                presenter.presentWatchVideo(journeyItem.id, unitId)
            }
        }
    }

    private fun openChatPractice(journeyItem: JourneyItem) {
        lastOpenedJourneyItem = journeyItem
        val difficulty = if (journeyItem.isGuidedSpeaking) {
            ChatDifficulty.GUIDED_SPEAKING.toString()
        } else {
            journeyItem.englishLevel
        }
        presenter.presentChatPractice(
            journeyItem.id,
            difficulty,
            journeyItem.type == JourneyItemType.FREE_SPEAKING,
        )
    }
}

private fun NetworkLeaderboardResultData.toPresentationModel(): LeaderboardResultData {
    return LeaderboardResultData(
        lowerLeague = LeaderboardResultLeague(lowerLeague.image, lowerLeague.name),
        newLeague = LeaderboardResultLeague(newLeague.image, newLeague.name),
        position = position,
        upperLeague = LeaderboardResultLeague(upperLeague.image, upperLeague.name),
        user = LeaderboardResultUser(user.avatar, user.username),
        zone = LeaderboardZone.parse(zone),
    )
}
