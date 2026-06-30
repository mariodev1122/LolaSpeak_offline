package com.lolaspeak.lolaspeak.modules.leaderboarduser.interactor

import com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworkingInput
import com.lolaspeak.lolaspeak.modules.leaderboarduser.presenter.LeaderboardUserPresenterInput
import com.lolaspeak.lolaspeak.networking.model.common.OkResponse
import com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardAvatarResponse
import com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardUsernameResponse
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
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
            val avatarDeferred = async { networking.generateLeaderboardAvatar() as? LeaderboardAvatarResponse }
            val usernameDeferred = async { networking.generateLeaderboardUsername() as? LeaderboardUsernameResponse }
            val avatarResponse = avatarDeferred.await()
            val usernameResponse = usernameDeferred.await()
            if (avatarResponse != null) {
                avatarUrl = avatarResponse.avatar
            }
            if (usernameResponse != null) {
                username = usernameResponse.username
            }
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
            networking.startLeaderboardCompetition()
            withContext(Dispatchers.Main) {
                presenter.close()
            }
        }
    }

    override fun requestSaveChanges() {
        launch(Dispatchers.IO) {
            val success = saveChanges()
            if (success) {
                withContext(Dispatchers.Main) {
                    presenter.close()
                }
            }
        }
    }

    private suspend fun saveChanges(): Boolean = coroutineScope {
        val avatarJob = async {
            if (avatarChanged) {
                networking.saveLeaderboardAvatar(avatarUrl) as? OkResponse != null
            } else {
                true
            }
        }
        val usernameJob = async {
            if (usernameChanged) {
                networking.saveLeaderboardUsername(username) as? OkResponse != null
            } else {
                true
            }
        }
        avatarJob.await() && usernameJob.await()
    }

    override fun requestGenerateAvatar() {
        launch(Dispatchers.IO) {
            val response = networking.generateLeaderboardAvatar() as? LeaderboardAvatarResponse
            if (response != null) {
                avatarUrl = response.avatar
                avatarChanged = true
                withContext(Dispatchers.Main) {
                    presenter.presentAvatar(avatarUrl)
                }
            }
        }
    }

    override fun requestGenerateUsername() {
        launch(Dispatchers.IO) {
            val response = networking.generateLeaderboardUsername() as? LeaderboardUsernameResponse
            if (response != null) {
                username = response.username
                usernameChanged = true
                withContext(Dispatchers.Main) {
                    presenter.presentUsername(username)
                }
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
