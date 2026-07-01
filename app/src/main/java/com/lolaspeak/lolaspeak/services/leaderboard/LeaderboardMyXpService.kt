package com.lolaspeak.lolaspeak.services.leaderboard

import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworkingInput
import com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardMyXpData
import com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardMyXpResponse
import java.lang.ref.WeakReference
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class LeaderboardMyXpService(
    private val activity: WeakReference<LocalizedActivity>,
    private val leaderboardNetworking: LeaderboardNetworkingInput,
) : LeaderboardMyXpServiceInput {

    override var myXpData: LeaderboardMyXpData?
        get() = storedMyXpData
        set(value) {
            storedMyXpData = value
        }

    override suspend fun checkXpChange() {
        val response = leaderboardNetworking.getLeaderboardMyXp() as? LeaderboardMyXpResponse ?: return
        val localizedActivity = activity.get() ?: return
        if (!response.assigned) return
        val newData = response.data ?: return

        var notificationShown = false
        val previousXp = myXpData

        if (previousXp != null) {
            val xpDelta = newData.userXp - previousXp.userXp
            if (xpDelta > 0) {
                val newPosition = newData.userPosition
                notificationShown = withContext(Dispatchers.Main) {
                    val image = myXpData?.league?.image.orEmpty()
                    if (newPosition < previousXp.userPosition) {
                        localizedActivity.displayXpNotification(image, xpDelta, newPosition)
                    } else {
                        localizedActivity.displayXpNotification(image, xpDelta)
                    }
                }
            }
        }

        if (previousXp == null || notificationShown) {
            myXpData = newData
        }
    }

    private companion object {
        private var storedMyXpData: LeaderboardMyXpData? = null
    }
}
