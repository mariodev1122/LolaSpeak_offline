package com.lolaspeak.lolaspeak.modules.firstlaunch.networking

import android.util.Log
import com.lolaspeak.lolaspeak.networking.NetworkApiService
import com.lolaspeak.lolaspeak.networking.model.common.OkResponse
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.AgeRequest
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.FirstLaunchResponse
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.HowDidYouFindAndAgeResponse
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.HowDidYouFindRequest
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.HowsRequest
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.HowsResponse
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.NotificationRequest
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.PracticeGoalRequest
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.StruggleResponse
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.StrugglesRequest
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.TopicsRequest
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.UsernameRequest
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.UsersLevelRequest
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.WhysRequest
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.WhysResponse

class FirstLaunchNetworking(
    private val apiService: NetworkApiService,
) : FirstLaunchNetworkingInput {

    override suspend fun getData(): FirstLaunchResponse? {
        return (try {
            apiService.getFirstLaunchData()
        } catch (_: Exception) {
            null
        })
    }

    override suspend fun getFirstLaunchHows(): HowsResponse? {
        return (try {
            apiService.getFirstLaunchHows()
        } catch (_: Exception) {
            null
        })
    }

    override suspend fun getFirstLaunchWhys(): WhysResponse? {
        return (try {
            apiService.getFirstLaunchWhys()
        } catch (_: Exception) {
            null
        })
    }

    override suspend fun getHowDidYouFindAndAge(): HowDidYouFindAndAgeResponse? {
        return (try {
            apiService.getHowDidYouFindAndAge()
        } catch (_: Exception) {
            null
        })
    }

    override suspend fun getStruggles(): StruggleResponse? {
        return (try {
            apiService.getStruggles()
        } catch (_: Exception) {
            null
        })
    }

    override suspend fun saveAge(age: Int) {
        try {
            apiService.saveAge(AgeRequest(age))
        } catch (_: Exception) {
        }
        return
    }

    override suspend fun saveFavoriteTopics(topics: List<Int>) {
        try {
            apiService.saveFavoriteTopics(TopicsRequest(topics))
        } catch (_: Exception) {
        }
        return
    }

    override suspend fun saveFirstLaunchHows(hows: List<Int>) {
        try {
            apiService.saveFirstLaunchHows(HowsRequest(hows))
        } catch (_: Exception) {
        }
        return
    }

    override suspend fun saveFirstLaunchWhys(whys: List<Int>) {
        try {
            apiService.saveFirstLaunchWhys(WhysRequest(whys))
        } catch (_: Exception) {
        }
        return
    }

    override suspend fun saveHowYouFind(howFind: Int) {
        try {
            apiService.saveHowDidYouFind(HowDidYouFindRequest(howFind))
        } catch (_: Exception) {
        }
        return
    }

    override suspend fun saveNotifications(enable: Boolean, time: String) {
        try {
            apiService.saveNotifications(NotificationRequest(enable, time))
        } catch (_: Exception) {
        }
        return
    }

    override suspend fun saveOnboardingFinished(id: String): OkResponse? {
        return try {
            val response = apiService.saveOnboardingFinished()
            Log.d(">>>>>", "saveOnboardingFinished sent, id: $id, ok: ${response.ok}")
            response
        } catch (e: Exception) {
            Log.d(">>>>>", "saveOnboardingFinished failed, id: $id, error: ${e.message}")
            null
        }
    }

    override suspend fun savePracticeGoal(goal: String) {
        try {
            apiService.savePracticeGoal(PracticeGoalRequest(goal))
        } catch (_: Exception) {
        }
        return
    }

    override suspend fun saveUserStruggles(struggles: List<Int>) {
        try {
            apiService.saveUserStruggles(StrugglesRequest(struggles))
        } catch (_: Exception) {
        }
        return
    }

    override suspend fun saveUsername(name: String) {
        try {
            apiService.saveUsername(UsernameRequest(name))
        } catch (_: Exception) {
        }
        return
    }

    override suspend fun saveUsersLevel(level: String) {
        try {
            apiService.saveUsersLevel(UsersLevelRequest(level))
        } catch (_: Exception) {
        }
    }
}
