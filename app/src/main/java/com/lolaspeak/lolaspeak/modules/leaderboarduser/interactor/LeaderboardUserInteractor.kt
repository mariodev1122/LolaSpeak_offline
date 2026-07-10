package com.lolaspeak.lolaspeak.modules.leaderboarduser.interactor

import com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworkingInput
import com.lolaspeak.lolaspeak.modules.leaderboarduser.presenter.LeaderboardUserPresenterInput
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.LeaderboardSource
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.async
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class LeaderboardUserInteractor(
    private val presenter: LeaderboardUserPresenterInput,
    private val networking: LeaderboardNetworkingInput,
    private val mixpanelAnalytics: MixpanelAnalyticsInput,
    private val internalAnalyticsV2: InternalAnalyticsV2Input,
    private val isEditMode: Boolean,
    private var avatarUrl: String,
    private var username: String,
) : LeaderboardUserInteractorInput, CoroutineScope by MainScope() {

    private var avatarChanged = false
    private var usernameChanged = false

    override fun initialize() {
        if (isEditMode) {
            mixpanelAnalytics.LEADERBOARD_USER_INFO_VIEW()
            presenter.presentEditMode()
            presenter.presentAvatar(avatarUrl)
            presenter.presentUsername(username)
            return
        }
        presenter.presentOnboardingMode()
        launch(Dispatchers.IO) {
            val avatarDeferred = async { networking.generateLeaderboardAvatar() }
            val usernameDeferred = async { networking.generateLeaderboardUsername() }
            avatarChanged = true
            avatarUrl = avatarDeferred.await()?.avatar ?: ""
            usernameChanged = true
            username = usernameDeferred.await()?.username ?: ""
            withContext(Dispatchers.Main) {
                presenter.presentAvatar(avatarUrl)
                presenter.presentUsername(username)
            }
        }
    }

    override fun requestToClose() {
        presenter.close()
    }

    override fun requestGenerateScreen() {
        mixpanelAnalytics.LEADERBOARD_USER_INFO_VIEW()
        presenter.presentGenerateScreen()
    }

    override fun requestInvitationScreen() {
        presenter.presentInvitationScreen()
    }

    override fun requestCompetitionStart() {
        launch(Dispatchers.IO) {
            if (saveChanges()) {
                val result = networking.startLeaderboardCompetition()
                if (result?.ok == true) {
                    mixpanelAnalytics.LEADERBOARD_TABLE_VIEW(LeaderboardSource.JOIN)
                    withContext(Dispatchers.Main) {
                        presenter.presentLeaderboardScreen()
                    }
                }
            }
        }
    }

    override fun requestSaveChanges() {
        launch(Dispatchers.IO) {
            if (saveChanges()) {
                withContext(Dispatchers.Main) {
                    presenter.close()
                }
            }
        }
    }

    private suspend fun saveChanges(): Boolean {
        var avatarResult = true
        if (avatarChanged) {
            avatarResult = networking.saveLeaderboardAvatar(avatarUrl)?.ok == true
        }
        var usernameResult = true
        if (usernameChanged) {
            usernameResult = networking.saveLeaderboardUsername(username)?.ok == true
        }
        mixpanelAnalytics.LEADERBOARD_USER_INFO_SAVE()
        return avatarResult && usernameResult
    }

    override fun requestGenerateAvatar() {
        launch(Dispatchers.IO) {
            val avatar = networking.generateLeaderboardAvatar()?.avatar
            if (!avatar.isNullOrEmpty()) {
                avatarChanged = true
                avatarUrl = avatar
                withContext(Dispatchers.Main) {
                    presenter.presentAvatar(avatarUrl)
                }
            }
        }
    }

    override fun requestGenerateUsername() {
        launch(Dispatchers.IO) {
            val generatedUsername = networking.generateLeaderboardUsername()?.username
            if (!generatedUsername.isNullOrEmpty()) {
                usernameChanged = true
                username = generatedUsername
                withContext(Dispatchers.Main) {
                    presenter.presentUsername(username)
                }
                mixpanelAnalytics.LEADERBOARD_USER_INFO_GENERATE_NAME()
            }
        }
    }

    override fun trackLeaderboardJoinCloseEvent() {
        mixpanelAnalytics.LEADERBOARD_JOIN_CLOSE()
    }

    override fun trackLeaderboardUserInfoCloseEvent() {
        mixpanelAnalytics.LEADERBOARD_USER_INFO_CLOSE()
    }
}
