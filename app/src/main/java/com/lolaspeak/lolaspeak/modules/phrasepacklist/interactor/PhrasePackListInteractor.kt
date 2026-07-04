package com.lolaspeak.lolaspeak.modules.phrasepacklist.interactor

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentCategory
import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilter
import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilterKind
import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilterRequest
import com.lolaspeak.lolaspeak.modules.paywall.model.PaywallType
import com.lolaspeak.lolaspeak.modules.phrasepacklist.model.PhrasePackListItem
import com.lolaspeak.lolaspeak.modules.phrasepacklist.networking.PhrasePackListNetworkingInput
import com.lolaspeak.lolaspeak.modules.phrasepacklist.presenter.PhrasePackListPresenterInput
import com.lolaspeak.lolaspeak.modules.profile.networking.ProfileNetworkingInput
import com.lolaspeak.lolaspeak.networking.model.achievements.AchievementsProgressData
import com.lolaspeak.lolaspeak.networking.model.speak.PhrasePack
import com.lolaspeak.lolaspeak.networking.model.speak.PhrasePacksResponse
import com.lolaspeak.lolaspeak.networking.model.speak.SpeakPhrasesPacksCategory
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.leaderboard.LeaderboardMyXpServiceInput
import com.lolaspeak.lolaspeak.services.paywall.PaywallServiceInput
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class PhrasePackListInteractor(
    private val presenter: PhrasePackListPresenterInput,
    private val phrasePackListNetworking: PhrasePackListNetworkingInput,
    private val profileNetworking: ProfileNetworkingInput,
    private val paywallService: PaywallServiceInput,
    private val leaderboardMyXpService: LeaderboardMyXpServiceInput,
    private val mixpanelAnalytics: MixpanelAnalyticsInput,
) : PhrasePackListInteractorInput, CoroutineScope by MainScope() {

    private var categories: List<SpeakPhrasesPacksCategory> = emptyList()
    private var phrasePacks: List<PhrasePack> = emptyList()
    private var levelFilter: String? = null
    private var categoryFilter: Int? = null
    private var initializationJob: Job? = null

    private fun initialize() {
        initializationJob?.cancel()
        initializationJob = launch(Dispatchers.IO) {
            val response = phrasePackListNetworking.getPhrasePacks() as? PhrasePacksResponse
            if (response != null) {
                categories = response.phrasesPacksCategories
                phrasePacks = response.phrasePacks
                withContext(Dispatchers.Main) {
                    showPhrasePacks()
                }
            } else {
                close()
            }
        }
    }

    override fun onResume() {
        mixpanelAnalytics.SPEAK_PRONUNCIATION_VIEW()
        initialize()
        checkXpChange()
        checkNewAchievements()
    }

    private fun checkXpChange() {
        launch(Dispatchers.IO) {
            leaderboardMyXpService.checkXpChange()
        }
    }

    private fun checkNewAchievements() {
        launch(Dispatchers.IO) {
            val data = profileNetworking.getAchievementsProgress() as? AchievementsProgressData ?: return@launch
            val earnedAwards = data.completed.map { AchievementItem(it) }
            withContext(Dispatchers.Main) {
                data.currentStreak?.let { presenter.presentStreakDayCompleted(it) }
                for (achievement in earnedAwards) {
                    presenter.presentAchievement(achievement)
                }
            }
        }
    }

    private fun showPhrasePacks() {
        val filtered = phrasePacks.filter { pack ->
            val levelMatches = levelFilter?.let { pack.level == it } ?: true
            val categoryMatches = categoryFilter?.let { filter ->
                pack.categories.any { category -> category == filter }
            } ?: true
            levelMatches && categoryMatches
        }
        val items = filtered.mapIndexed { index, pack ->
            PhrasePackListItem(
                available = pack.available,
                categories = pack.categories,
                completed = pack.completed,
                completedPhrasesCount = pack.completedPhrasesCount,
                cover = pack.cover.orEmpty(),
                id = pack.id,
                level = pack.level,
                phrasesCount = pack.phrasesCount,
                position = index,
                title = pack.title,
            )
        }
        presenter.presentPhrasePacks(items)
    }

    override fun requestPhrasePack(pack: PhrasePackListItem) {
        if (pack.available) {
            presenter.presentPhrasePack(pack.id)
        } else {
            showPaywall()
        }
    }

    private fun showPaywall() {
        val paywallType = paywallService.getCurrentPaywallInfo()?.paywallType ?: return
        if (paywallType == PaywallType.NONE) return
        if (paywallType == PaywallType.WINBACK_OFFER) {
            presenter.presentWinbackOffer()
        } else {
            presenter.presentPaywall()
        }
    }

    override fun requestContentFilterPicker(contentFilterKind: ContentFilterKind) {
        val categoryItems = categories.map { category ->
            ContentCategory(
                categoryId = category.id.toString(),
                id = category.id.toString(),
                image = category.cover.orEmpty(),
                position = 0,
                title = category.title.orEmpty(),
            )
        }
        presenter.presentContentFilterPicker(ContentFilterRequest(categoryItems, contentFilterKind))
        when (contentFilterKind) {
            ContentFilterKind.LEVEL -> mixpanelAnalytics.SPEAK_PRONUNCIATION_LEVEL_FILTER_VIEW()
            ContentFilterKind.CATEGORY -> mixpanelAnalytics.SPEAK_PRONUNCIATION_TOPIC_FILTER_VIEW()
        }
    }

    override fun updateContentFilter(contentFilter: ContentFilter) {
        presenter.presentContentFilter(contentFilter)
        when (contentFilter.kind) {
            ContentFilterKind.LEVEL -> {
                levelFilter = contentFilter.id
                mixpanelAnalytics.SPEAK_PRONUNCIATION_LEVEL_FILTER_APPLY(contentFilter.id)
            }
            ContentFilterKind.CATEGORY -> {
                val categoryId = contentFilter.id.toIntOrNull() ?: -1
                categoryFilter = categoryId
                mixpanelAnalytics.SPEAK_PRONUNCIATION_TOPIC_FILTER_APPLY(categoryId)
            }
        }
        showPhrasePacks()
    }

    override fun removeContentFilters() {
        levelFilter = null
        categoryFilter = null
        mixpanelAnalytics.SPEAK_PRONUNCIATION_FILTER_RESET()
        showPhrasePacks()
    }

    override fun close() {
        presenter.close()
    }
}
