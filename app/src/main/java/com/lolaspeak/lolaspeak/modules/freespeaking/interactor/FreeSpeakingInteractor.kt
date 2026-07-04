package com.lolaspeak.lolaspeak.modules.freespeaking.interactor

import com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingCategoryItem
import com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingListType
import com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingProgramItem
import com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingProgramItemState
import com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingProgramSection
import com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingSelectedTopicItem
import com.lolaspeak.lolaspeak.modules.freespeaking.model.ProgramSectionsScrollingParams
import com.lolaspeak.lolaspeak.modules.freespeaking.networking.FreeSpeakingNetworkingInput
import com.lolaspeak.lolaspeak.modules.freespeaking.presenter.FreeSpeakingPresenterInput
import com.lolaspeak.lolaspeak.modules.freespeakingcategory.networking.FreeSpeakingCategoryNetworkingInput
import com.lolaspeak.lolaspeak.modules.paywall.model.PaywallType
import com.lolaspeak.lolaspeak.networking.model.speak.FreeSpeakingByTopicsResponse
import com.lolaspeak.lolaspeak.networking.model.speak.FreeSpeakingCategory
import com.lolaspeak.lolaspeak.networking.model.speak.FreeSpeakingProgramResponse
import com.lolaspeak.lolaspeak.networking.model.speak.FreeSpeakingTopicItem
import com.lolaspeak.lolaspeak.networking.model.speak.aicontent.GeneratedAiChatItem
import com.lolaspeak.lolaspeak.networking.model.speak.aicontent.GeneratedAiChatListResponse
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.leaderboard.LeaderboardMyXpServiceInput
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import com.lolaspeak.lolaspeak.services.paywall.PaywallServiceInput
import com.lolaspeak.lolaspeak.services.paywall.model.SubscriptionData
import com.lolaspeak.lolaspeak.services.user.User
import com.lolaspeak.lolaspeak.services.user.UserInput
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.async
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.util.concurrent.atomic.AtomicBoolean

class FreeSpeakingInteractor(
    private val presenter: FreeSpeakingPresenterInput,
    private val freeSpeakingNetworking: FreeSpeakingNetworkingInput,
    private val freeSpeakingCategoryNetworking: FreeSpeakingCategoryNetworkingInput,
    private val paywallService: PaywallServiceInput,
    private val leaderboardMyXpService: LeaderboardMyXpServiceInput,
    private val mixpanelAnalytics: MixpanelAnalyticsInput,
    private val localStorage: LocalStorageInput,
) : FreeSpeakingInteractorInput, CoroutineScope by MainScope() {

    private val user: UserInput = User()
    private var initializationJob: Job? = null
    private var completedTopicItemsCount: Int = -1
    private var freeSpeakingByTopicAvailable: Boolean = false
    private var freeSpeakingSelectedTopicItems: List<FreeSpeakingSelectedTopicItem> = emptyList()
    private var currentSelectedTopicItemId: Int = 0
    private var lastPracticedTopicItemId: Int = 0
    private var listType: FreeSpeakingListType = FreeSpeakingListType.PROGRAM
    private val isFirstLoad: AtomicBoolean = AtomicBoolean(true)
    private var expandedSectionIndex: Int = -1
    private var speakingProgramSections: List<FreeSpeakingProgramSection> = emptyList()
    private var lastCurrentItemIndex: Int = -1

    override fun onResume() {
        mixpanelAnalytics.SPEAK_AI_CHATS_VIEW()
        initialize()
        checkXpChange()
    }

    private fun initialize() {
        initializationJob?.cancel()
        initializationJob = launch(Dispatchers.IO) {
            val updateTopicsJob = async { updateTopics() }
            val updateProgramJob = async { updateProgram() }
            updateTopicsJob.await()
            updateProgramJob.await()
            withContext(Dispatchers.Main) {
                presenter.presentLoaderState(false)
                checkFeedbackNeeded()
            }
        }
    }

    private suspend fun updateTopics() {
        val topicsResponseDeferred = async {
            freeSpeakingNetworking.getFreeSpeakingByTopics() as? FreeSpeakingByTopicsResponse
        }
        val myTopicsResponseDeferred = async {
            freeSpeakingCategoryNetworking.getGeneratedAiChatList() as? GeneratedAiChatListResponse
        }
        val topicsResponse = topicsResponseDeferred.await() ?: return
        val myTopicsResponse = myTopicsResponseDeferred.await()
        val subscriptionData = paywallService.getSubscriptionData() as? SubscriptionData
        val isSubscribed = subscriptionData?.isSubscribed == true
        freeSpeakingByTopicAvailable = topicsResponse.freeSpeaking.available && isSubscribed

        val normalCategories = topicsResponse.categories
            .sortedBy { it.position }
            .map { it.toCategoryItem() }

        val showMyTopics = myTopicsResponse?.data?.isNotEmpty() == true
        val allCategoryItems = buildList {
            if (showMyTopics) {
                add(
                    FreeSpeakingCategoryItem.createMyTopicsItem().copy(
                        id = MY_TOPICS_CATEGORY_ID,
                        completedTopics = myTopicsResponse?.data?.count { it.progress.completed } ?: 0,
                        totalTopics = myTopicsResponse?.data?.size ?: 0,
                    ),
                )
            }
            addAll(normalCategories)
        }

        val topicIdToCategory = topicsResponse.categories.flatMap { category ->
            category.topics.map { topic -> topic.id to category }
        }.toMap()

        val selectedFromTopics = topicsResponse.freeSpeaking.data.map { topic ->
            topic.toSelectedTopicItem(
                category = topicIdToCategory[topic.id],
                isSubscribed = isSubscribed,
            )
        }
        val selectedFromAi = myTopicsResponse?.data?.map { aiChat ->
            aiChat.toSelectedTopicItem(isSubscribed = isSubscribed)
        }.orEmpty()

        freeSpeakingSelectedTopicItems = selectedFromTopics + selectedFromAi
        if (currentSelectedTopicItemId == 0 && freeSpeakingSelectedTopicItems.isNotEmpty()) {
            currentSelectedTopicItemId = freeSpeakingSelectedTopicItems.first().id
        }

        withContext(Dispatchers.Main) {
            updateStartTopicItemButton()
            val currentPosition = freeSpeakingSelectedTopicItems.indexOfFirst { it.id == currentSelectedTopicItemId }
            presenter.presentSelectedTopicItems(freeSpeakingSelectedTopicItems, currentPosition)
            presenter.presentCategoryItems(allCategoryItems)
        }
    }

    private suspend fun updateProgram() {
        val responseDeferred = async {
            freeSpeakingNetworking.getFreeSpeakingProgram() as? FreeSpeakingProgramResponse
        }
        val subscriptionDataDeferred = async {
            paywallService.getSubscriptionData() as? SubscriptionData
        }
        val response = responseDeferred.await() ?: return
        val subscriptionData = subscriptionDataDeferred.await()
        val isSubscribed = subscriptionData?.isSubscribed == true

        var currentItemIndex = -1
        var currentItem: FreeSpeakingProgramItem? = null
        val flatItems = mutableListOf<FreeSpeakingProgramItem>()

        speakingProgramSections = response.data.map { section ->
            val items = section.items.map { networkItem ->
                val isCurrent = !networkItem.progress.completed &&
                    networkItem.available &&
                    (isSubscribed || !networkItem.locked)
                val uiItem = FreeSpeakingProgramItem(
                    id = networkItem.id,
                    description = networkItem.description.orEmpty(),
                    goalsCount = networkItem.goalsCount,
                    goalsPassed = networkItem.progress.goalsPassed,
                    image = networkItem.image.orEmpty(),
                    completed = networkItem.progress.completed,
                    state = when {
                        networkItem.locked && !isSubscribed -> FreeSpeakingProgramItemState.LOCKED
                        !networkItem.available -> FreeSpeakingProgramItemState.FUTURE
                        isCurrent && currentItem == null -> FreeSpeakingProgramItemState.CURRENT
                        else -> FreeSpeakingProgramItemState.NORMAL
                    },
                )
                if (uiItem.state == FreeSpeakingProgramItemState.CURRENT) {
                    currentItem = uiItem
                    currentItemIndex = flatItems.size
                }
                flatItems.add(uiItem)
                uiItem
            }
            FreeSpeakingProgramSection(
                id = section.id,
                name = section.name.orEmpty(),
                image = section.image.orEmpty(),
                available = section.available,
                completed = section.completed,
                locked = section.locked,
                expanded = false,
                items = items,
            )
        }

        if (isFirstLoad.getAndSet(false) || expandedSectionIndex == -1) {
            expandedSectionIndex = speakingProgramSections.indexOfLast { section ->
                section.items.any { it.state == FreeSpeakingProgramItemState.NORMAL }
            }.takeIf { it >= 0 }
                ?: speakingProgramSections.indexOfFirst { section ->
                    section.items.any { it.state == FreeSpeakingProgramItemState.CURRENT }
                }
        }

        speakingProgramSections = speakingProgramSections.mapIndexed { index, section ->
            section.copy(expanded = index == expandedSectionIndex)
        }

        val scrollingParams = ProgramSectionsScrollingParams(
            isScrollingNeeded = expandedSectionIndex != -1,
            scrollToSectionIndex = expandedSectionIndex,
            scrollToItemIndex = getCurrentItemIndexInExpandedSection(),
        )
        lastCurrentItemIndex = currentItemIndex

        withContext(Dispatchers.Main) {
            presenter.presentProgramSections(speakingProgramSections, scrollingParams)
        }
    }

    private fun FreeSpeakingCategory.toCategoryItem(): FreeSpeakingCategoryItem {
        return FreeSpeakingCategoryItem(
            id = id,
            name = name.orEmpty(),
            image = image.orEmpty(),
            completedTopics = progress.completed,
            totalTopics = progress.total,
            isMyTopicsItem = false,
        )
    }

    private fun FreeSpeakingTopicItem.toSelectedTopicItem(
        category: FreeSpeakingCategory?,
        isSubscribed: Boolean,
    ): FreeSpeakingSelectedTopicItem {
        val available = isSubscribed || showFirst || progress.completed
        return FreeSpeakingSelectedTopicItem(
            id = id,
            description = description.orEmpty(),
            image = image.orEmpty(),
            smallImage = smallImage.orEmpty(),
            goalsCount = goalsCount,
            goalsPassed = progress.goalsPassed,
            completed = progress.completed,
            available = available,
            started = progress.goalsPassed > 0,
            categoryName = category?.name.orEmpty(),
            categoryImage = category?.image.orEmpty(),
            categorySmallImage = category?.smallImage.orEmpty(),
        )
    }

    private fun GeneratedAiChatItem.toSelectedTopicItem(isSubscribed: Boolean): FreeSpeakingSelectedTopicItem {
        val available = isSubscribed || showFirst || progress.completed
        return FreeSpeakingSelectedTopicItem(
            id = id,
            description = description.orEmpty(),
            image = image.orEmpty(),
            smallImage = smallImage.orEmpty(),
            goalsCount = goalsCount,
            goalsPassed = progress.goalsPassed,
            completed = progress.completed,
            available = available,
            started = progress.goalsPassed > 0,
            categoryName = "",
            categoryImage = "",
            categorySmallImage = "",
        )
    }

    private fun getCurrentItemIndexInExpandedSection(): Int {
        val expandedSection = speakingProgramSections.firstOrNull { it.expanded } ?: return -1
        return expandedSection.items.indexOfFirst { it.state == FreeSpeakingProgramItemState.CURRENT }
    }

    private fun checkFeedbackNeeded() {
        val topicsCompleted = freeSpeakingSelectedTopicItems.count { it.completed }
        val programCompleted = speakingProgramSections.flatMap { it.items }.count { it.completed }
        val totalCompleted = topicsCompleted + programCompleted
        if (!localStorage.getFreeSpeakingFeedbackShown(user.id) &&
            completedTopicItemsCount == 0 &&
            totalCompleted == 1
        ) {
            localStorage.setFreeSpeakingFeedbackShown(user.id, true)
            presenter.presentFeedbackModal(lastPracticedTopicItemId)
        }
        completedTopicItemsCount = totalCompleted
    }

    override fun close() {
        presenter.close()
    }

    private fun checkXpChange() {
        launch(Dispatchers.IO) {
            leaderboardMyXpService.checkXpChange()
        }
    }

    override fun requestCategoryTopicItemsList(item: FreeSpeakingCategoryItem) {
        if (item.isMyTopicsItem) {
            presenter.presentMyTopicItemsList()
        } else {
            presenter.presentCategoryTopicItemsList(item)
        }
    }

    override fun setCurrentFreeSpeakingTopic(position: Int) {
        val topic = freeSpeakingSelectedTopicItems.getOrNull(position) ?: return
        if (topic.id == currentSelectedTopicItemId) return
        currentSelectedTopicItemId = topic.id
        updateStartTopicItemButton()
    }

    private fun updateStartTopicItemButton() {
        val selectedTopic = freeSpeakingSelectedTopicItems.firstOrNull { it.id == currentSelectedTopicItemId }
        presenter.presentStartTopicItemButton(freeSpeakingByTopicAvailable, selectedTopic?.started == true)
    }

    override fun startSelectedTopicItem() {
        if (freeSpeakingByTopicAvailable) {
            lastPracticedTopicItemId = currentSelectedTopicItemId
            presenter.presentChatPractice(currentSelectedTopicItemId, localStorage.selectedChatDifficulty.toString())
        } else {
            showPaywall()
        }
    }

    override fun requestFreeSpeakingProgram() {
        if (listType != FreeSpeakingListType.PROGRAM) {
            listType = FreeSpeakingListType.PROGRAM
            presenter.presentFreeSpeakingProgram()
        }
    }

    override fun requestFreeSpeakingTopics() {
        if (listType != FreeSpeakingListType.TOPICS) {
            listType = FreeSpeakingListType.TOPICS
            presenter.presentFreeSpeakingTopics()
        }
    }

    override fun onSectionSelected(index: Int) {
        expandedSectionIndex = if (index == expandedSectionIndex) -1 else index
        speakingProgramSections = speakingProgramSections.mapIndexed { sectionIndex, section ->
            section.copy(expanded = sectionIndex == expandedSectionIndex)
        }
        presenter.presentProgramSections(
            speakingProgramSections,
            ProgramSectionsScrollingParams(
                isScrollingNeeded = expandedSectionIndex != -1,
                scrollToSectionIndex = expandedSectionIndex,
                scrollToItemIndex = getCurrentItemIndexInExpandedSection(),
            ),
        )
    }

    override fun requestProgramItem(item: FreeSpeakingProgramItem) {
        when (item.state) {
            FreeSpeakingProgramItemState.NORMAL, FreeSpeakingProgramItemState.CURRENT -> {
                lastPracticedTopicItemId = item.id
                presenter.presentChatPractice(item.id, localStorage.selectedChatDifficulty.toString())
            }
            FreeSpeakingProgramItemState.FUTURE -> presenter.presentLockedContentHint()
            FreeSpeakingProgramItemState.LOCKED -> showPaywall()
        }
    }

    private fun showPaywall() {
        when (paywallService.getCurrentPaywallInfo()?.paywallType) {
            PaywallType.WINBACK_OFFER -> presenter.presentWinbackOffer()
            PaywallType.NONE, null -> Unit
            else -> presenter.presentPaywall()
        }
    }

    private companion object {
        const val MY_TOPICS_CATEGORY_ID = -1
    }
}
