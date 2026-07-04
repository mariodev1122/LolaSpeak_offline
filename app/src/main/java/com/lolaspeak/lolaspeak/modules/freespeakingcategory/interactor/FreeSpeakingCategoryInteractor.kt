package com.lolaspeak.lolaspeak.modules.freespeakingcategory.interactor

import com.lolaspeak.lolaspeak.modules.freespeakingcategory.model.FreeSpeakingCategoryTopicItem
import com.lolaspeak.lolaspeak.modules.freespeakingcategory.networking.FreeSpeakingCategoryNetworkingInput
import com.lolaspeak.lolaspeak.modules.freespeakingcategory.presenter.FreeSpeakingCategoryPresenterInput
import com.lolaspeak.lolaspeak.modules.paywall.model.PaywallType
import com.lolaspeak.lolaspeak.networking.model.speak.FreeSpeakingCategoryTopicsResponse
import com.lolaspeak.lolaspeak.networking.model.speak.FreeSpeakingTopicItem
import com.lolaspeak.lolaspeak.networking.model.speak.aicontent.GeneratedAiChatItem
import com.lolaspeak.lolaspeak.networking.model.speak.aicontent.GeneratedAiChatListResponse
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.leaderboard.LeaderboardMyXpServiceInput
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import com.lolaspeak.lolaspeak.services.paywall.PaywallServiceInput
import com.lolaspeak.lolaspeak.services.paywall.model.SubscriptionData
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.async
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class FreeSpeakingCategoryInteractor(
    private val presenter: FreeSpeakingCategoryPresenterInput,
    private val topicsNetworking: FreeSpeakingCategoryNetworkingInput,
    private val mixpanelAnalytics: MixpanelAnalyticsInput,
    private val localStorage: LocalStorageInput,
    private val paywallService: PaywallServiceInput,
    private val leaderboardMyXpService: LeaderboardMyXpServiceInput,
    private val categoryId: Int,
    private val categoryName: String,
    private val categoryImage: String,
    private val isMyTopics: Boolean,
) : FreeSpeakingCategoryInteractorInput, CoroutineScope by MainScope() {

    private var completedTopicsCount: Int = -1
    private var selectedFreeSpeakingTopicId: Int = 0
    private var initializationJob: Job? = null

    override fun close() {
        presenter.close()
    }

    override fun onResume() {
        mixpanelAnalytics.SPEAK_AI_CHATS_TOPIC_VIEW(categoryId)
        initialize()
        checkXpChange()
    }

    private fun initialize() {
        initializationJob?.cancel()
        initializationJob = launch(Dispatchers.IO) {
            if (isMyTopics) {
                val generatedDeferred = async {
                    topicsNetworking.getGeneratedAiChatList() as? GeneratedAiChatListResponse
                }
                val subscriptionDeferred = async {
                    paywallService.getSubscriptionData() as? SubscriptionData
                }
                val response = generatedDeferred.await()
                if (response == null) {
                    withContext(Dispatchers.Main) { close() }
                    return@launch
                }
                val isSubscribed = subscriptionDeferred.await()?.isSubscribed == true
                val items = response.data.map { it.toTopicItem(isSubscribed) }
                withContext(Dispatchers.Main) {
                    presenter.presentMyTopicsList(items)
                    presenter.presentLoaderState(false)
                }
            } else {
                val topicsDeferred = async {
                    topicsNetworking.getFreeSpeakingTopics(categoryId) as? FreeSpeakingCategoryTopicsResponse
                }
                val subscriptionDeferred = async {
                    paywallService.getSubscriptionData() as? SubscriptionData
                }
                val response = topicsDeferred.await()
                if (response == null) {
                    withContext(Dispatchers.Main) { close() }
                    return@launch
                }
                val isSubscribed = subscriptionDeferred.await()?.isSubscribed == true
                val items = response.data.map { it.toTopicItem(isSubscribed) }
                withContext(Dispatchers.Main) {
                    presenter.presentTopicsList(categoryImage, categoryName, items)
                    presenter.presentLoaderState(false)
                }
            }
        }
    }

    private fun checkXpChange() {
        launch(Dispatchers.IO) {
            leaderboardMyXpService.checkXpChange()
        }
    }

    override fun requestTopic(item: FreeSpeakingCategoryTopicItem) {
        selectedFreeSpeakingTopicId = item.id
        if (item.available) {
            presenter.presentTopic(
                item.id,
                localStorage.selectedChatDifficulty.toString(),
                isMyTopics,
            )
            return
        }
        val paywallType = paywallService.getCurrentPaywallInfo()?.paywallType
        if (paywallType == null || paywallType == PaywallType.NONE) return
        if (paywallType == PaywallType.WINBACK_OFFER) {
            presenter.presentWinbackOffer()
        } else {
            presenter.presentPaywall()
        }
    }

    private fun FreeSpeakingTopicItem.toTopicItem(isSubscribed: Boolean): FreeSpeakingCategoryTopicItem {
        return FreeSpeakingCategoryTopicItem(
            available = isSubscribed || showFirst || progress.completed,
            completedTopics = progress.goalsPassed,
            description = description.orEmpty(),
            id = id,
            image = image.orEmpty(),
            totalTopics = goalsCount,
        )
    }

    private fun GeneratedAiChatItem.toTopicItem(isSubscribed: Boolean): FreeSpeakingCategoryTopicItem {
        return FreeSpeakingCategoryTopicItem(
            available = isSubscribed || showFirst || progress.completed,
            completedTopics = progress.goalsPassed,
            description = description.orEmpty(),
            id = id,
            image = image.orEmpty(),
            totalTopics = goalsCount,
        )
    }
}
