package com.lolaspeak.lolaspeak.modules.watch.interactor

import com.danikula.videocache.HttpProxyCacheServer
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworkingInput
import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultData
import com.lolaspeak.lolaspeak.modules.profile.networking.ProfileNetworkingInput
import com.lolaspeak.lolaspeak.modules.watch.model.WatchPackItem
import com.lolaspeak.lolaspeak.modules.watch.model.WatchPackItemCoverShape
import com.lolaspeak.lolaspeak.modules.watch.model.WatchPackItemType
import com.lolaspeak.lolaspeak.modules.watch.model.WatchPackItemVideo
import com.lolaspeak.lolaspeak.modules.watch.networking.WatchNetworkingInput
import com.lolaspeak.lolaspeak.modules.watch.presenter.WatchPresenterInput
import com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardResultResponse
import com.lolaspeak.lolaspeak.networking.model.watchpacks.RecommendedWatchVideo
import com.lolaspeak.lolaspeak.networking.model.watchpacks.WatchPacksData
import com.lolaspeak.lolaspeak.networking.model.youtubevideo.YoutubeVideo
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import com.lolaspeak.lolaspeak.services.leaderboard.LeaderboardMyXpServiceInput
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.async
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class WatchInteractor(
    private val presenter: WatchPresenterInput,
    private val localStorage: LocalStorageInput,
    private val proxy: HttpProxyCacheServer,
    private val watchNetworking: WatchNetworkingInput,
    private val profileNetworking: ProfileNetworkingInput,
    private val leaderboardNetworking: LeaderboardNetworkingInput,
    private val leaderboardMyXpService: LeaderboardMyXpServiceInput,
    private val mixpanelAnalytics: MixpanelAnalyticsInput,
) : WatchInteractorInput, CoroutineScope by MainScope() {

    private var initializationJob: Job? = null
    private var isInitialized = false

    override fun onResume() {
        mixpanelAnalytics.WATCH_TAB_OPENED()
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
            val achievementsProgressDeferred = async { profileNetworking.getAchievementsProgress() }
            val leaderboardResultDeferred = async { leaderboardNetworking.checkLeaderboardResult() }
            val achievementsProgress = achievementsProgressDeferred.await()
            val leaderboardResult = leaderboardResultDeferred.await()
            if (achievementsProgress != null) {
                val earnedAwards = achievementsProgress.completed.map { AchievementItem(it) }
                withContext(Dispatchers.Main) {
                    achievementsProgress.currentStreak?.let { presenter.presentStreakDayCompleted(it) }
                    for (achievementItem in earnedAwards) {
                        presenter.presentAchievement(achievementItem)
                        mixpanelAnalytics.ACHIEVEMENTS_VIEW_ACHIEVEMENT(
                            Source.WATCH,
                            achievementItem.kind,
                            achievementItem.level,
                        )
                    }
                }
            }
            val resultData = leaderboardResult?.data
            if (resultData != null) {
                presenter.presentLeaderboardResult(LeaderboardResultData(resultData))
            }
        }
    }

    override fun initialize() {
        if (!isInitialized) {
            presenter.presentLoaderState(true)
        }
        initializationJob?.cancel()
        initializationJob = launch(Dispatchers.IO) {
            val watchPacksData = watchNetworking.getWatchPacks() ?: return@launch
            isInitialized = true
            val watchPackItems = buildWatchPackItems(watchPacksData)
            watchPacksData.recommendedVideos.forEach { video ->
                val coverVideo = video.coverVideo
                if (!coverVideo.isNullOrEmpty()) {
                    video.coverVideo = proxy.getProxyUrl(coverVideo)
                }
            }
            withContext(Dispatchers.Main) {
                presenter.presentWatchList(watchPackItems, watchPacksData.recommendedVideos)
                presenter.presentLoaderState(false)
            }
        }
    }

    override fun requestInbox() {
        presenter.presentInbox()
    }

    override fun requestRecommendedVideo(video: RecommendedWatchVideo) {
        if (video.available) {
            presenter.presentWatchVideo(video.id)
        } else {
            presenter.presentPaywall(Source.WATCH)
        }
    }

    override fun requestProfile() {
        presenter.presentProfile()
    }

    override fun requestPaywallFromBadge() {
        presenter.presentPaywall(Source.PAYWALL_BADGE)
    }

    override fun requestGiftPurchaseScreen() {
        presenter.presentGiftPurchaseScreen()
    }

    override fun requestWatchVideo(watchPackItemVideo: WatchPackItemVideo) {
        if (watchPackItemVideo.isAvailable) {
            presenter.presentWatchVideo(watchPackItemVideo.tipId)
        } else if (watchPackItemVideo.type == WatchPackItemType.GIFTS) {
            presenter.presentLockedGiftContentHint()
        } else {
            presenter.presentPaywall(Source.WATCH)
        }
    }

    override fun requestWatchPack(watchPackId: Int, watchPackName: String) {
        mixpanelAnalytics.WATCH_PACK_OPENED(watchPackName)
        presenter.presentWatchPack(watchPackId)
    }

    override fun requestYoutubeVideo(youtubeVideo: YoutubeVideo) {
        presenter.presentYoutubeVideo(youtubeVideo)
    }

    override fun requestYoutubePack() {
        presenter.presentYoutubePack()
    }

    override fun requestRecent() {
        presenter.presentRecent()
    }

    private fun buildWatchPackItems(watchPacksData: WatchPacksData): List<WatchPackItem> {
        val items = watchPacksData.watchPacks.map { WatchPackItem(it) }.toMutableList()
        /* // TODO: removed youtube items from Watch screen
        val youtubeVideo = watchPacksData.youtubeVideos.firstOrNull()
        if (youtubeVideo != null) {
            val youtubeItem = WatchPackItem(
                completedCount = 0,
                coverShape = WatchPackItemCoverShape.ROUND,
                id = 0,
                isWholeCollection = true,
                name = "",
                totalCount = watchPacksData.youtubeVideosCount,
                type = WatchPackItemType.YOUTUBE,
                videos = emptyList(),
                youtubeVideo = youtubeVideo,
            )
            if (items.size > 1) {
                items.add(1, youtubeItem)
            } else {
                items.add(youtubeItem)
            }
        }
        */
        return items
    }
}
