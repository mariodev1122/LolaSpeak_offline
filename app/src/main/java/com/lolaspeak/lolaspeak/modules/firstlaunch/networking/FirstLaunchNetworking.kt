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
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun getFirstLaunchHows(): HowsResponse? {
        return (try {
            apiService.getFirstLaunchHows()
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun getFirstLaunchWhys(): WhysResponse? {
        return (try {
            apiService.getFirstLaunchWhys()
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun getHowDidYouFindAndAge(): HowDidYouFindAndAgeResponse? {
        return (try {
            apiService.getHowDidYouFindAndAge()
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun getStruggles(): StruggleResponse? {
        return (try {
            apiService.getStruggles()
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun saveAge(i: Int) {
        try {
            apiService.saveAge(AgeRequest(i))
        } catch (_: Exception) {
        }
        return
    }

    override suspend fun saveFavoriteTopics(list: List<Int>) {
        try {
            apiService.saveFavoriteTopics(TopicsRequest(list))
        } catch (_: Exception) {
        }
        return
    }

    override suspend fun saveFirstLaunchHows(list: List<Int>) {
        try {
            apiService.saveFirstLaunchHows(HowsRequest(list))
        } catch (_: Exception) {
        }
        return
    }

    override suspend fun saveFirstLaunchWhys(list: List<Int>) {
        try {
            apiService.saveFirstLaunchWhys(WhysRequest(list))
        } catch (_: Exception) {
        }
        return
    }

    override suspend fun saveHowYouFind(i: Int) {
        try {
            apiService.saveHowDidYouFind(HowDidYouFindRequest(i))
        } catch (_: Exception) {
        }
        return
    }

    override suspend fun saveNotifications(z: Boolean, str: String) {
        try {
            apiService.saveNotifications(NotificationRequest(z, str))
        } catch (_: Exception) {
        }
        return
    }

    override suspend fun saveOnboardingFinished(str: String): OkResponse? {
        return try {
            val response = apiService.saveOnboardingFinished()
            Log.d(">>>>>", "saveOnboardingFinished sent, id: $str, ok: ${response.ok}")
            response
        } catch (e: Exception) {
            Log.d(">>>>>", "saveOnboardingFinished failed, id: $str, error: ${e.message}")
            null
        }
    }

    override suspend fun savePracticeGoal(str: String) {
        try {
            apiService.savePracticeGoal(PracticeGoalRequest(str))
        } catch (_: Exception) {
        }
        return
    }

    override suspend fun saveUserStruggles(list: List<Int>) {
        try {
            apiService.saveUserStruggles(StrugglesRequest(list))
        } catch (_: Exception) {
        }
        return
    }

    override suspend fun saveUsername(str: String) {
        try {
            apiService.saveUsername(UsernameRequest(str))
        } catch (_: Exception) {
        }
        return
    }

    override suspend fun saveUsersLevel(str: String) {
        try {
            apiService.saveUsersLevel(UsersLevelRequest(str))
        } catch (_: Exception) {
        }
    }
}
