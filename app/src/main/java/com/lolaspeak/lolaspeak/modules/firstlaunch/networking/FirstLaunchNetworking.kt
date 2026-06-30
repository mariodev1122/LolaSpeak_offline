package com.lolaspeak.lolaspeak.modules.firstlaunch.networking

import android.util.Log
import com.lolaspeak.lolaspeak.networking.NetworkApiService
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.AgeRequest
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.HowDidYouFindRequest
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.HowsRequest
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.NotificationRequest
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.PracticeGoalRequest
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.StrugglesRequest
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.TopicsRequest
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.UsernameRequest
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.UsersLevelRequest
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.WhysRequest

class FirstLaunchNetworking(
    private val apiService: NetworkApiService,
) : FirstLaunchNetworkingInput {

    override suspend fun getData(): Any {
        return (try {
            apiService.getFirstLaunchData()
        } catch (e: Exception) {
            null
        }) as Any
    }

    override suspend fun getFirstLaunchHows(): Any {
        return (try {
            apiService.getFirstLaunchHows()
        } catch (e: Exception) {
            null
        }) as Any
    }

    override suspend fun getFirstLaunchWhys(): Any {
        return (try {
            apiService.getFirstLaunchWhys()
        } catch (e: Exception) {
            null
        }) as Any
    }

    override suspend fun getHowDidYouFindAndAge(): Any {
        return (try {
            apiService.getHowDidYouFindAndAge()
        } catch (e: Exception) {
            null
        }) as Any
    }

    override suspend fun getStruggles(): Any {
        return (try {
            apiService.getStruggles()
        } catch (e: Exception) {
            null
        }) as Any
    }

    override suspend fun saveAge(i: Int): Any {
        try {
            apiService.saveAge(AgeRequest(i))
        } catch (_: Exception) {
        }
        return Unit as Any
    }

    override suspend fun saveFavoriteTopics(list: List<Integer>): Any {
        try {
            apiService.saveFavoriteTopics(TopicsRequest(list))
        } catch (_: Exception) {
        }
        return Unit as Any
    }

    override suspend fun saveFirstLaunchHows(list: List<Integer>): Any {
        try {
            apiService.saveFirstLaunchHows(HowsRequest(list.map { it.toInt() }))
        } catch (_: Exception) {
        }
        return Unit as Any
    }

    override suspend fun saveFirstLaunchWhys(list: List<Integer>): Any {
        try {
            apiService.saveFirstLaunchWhys(WhysRequest(list.map { it.toInt() }))
        } catch (_: Exception) {
        }
        return Unit as Any
    }

    override suspend fun saveHowYouFind(i: Int): Any {
        try {
            apiService.saveHowDidYouFind(HowDidYouFindRequest(i))
        } catch (_: Exception) {
        }
        return Unit as Any
    }

    override suspend fun saveNotifications(z: Boolean, str: String): Any {
        try {
            apiService.saveNotifications(NotificationRequest(z, str))
        } catch (_: Exception) {
        }
        return Unit as Any
    }

    override suspend fun saveOnboardingFinished(str: String): Any {
        return try {
            val response = apiService.saveOnboardingFinished()
            Log.d(">>>>>", "saveOnboardingFinished sent, id: $str, ok: ${response.ok}")
            response
        } catch (e: Exception) {
            Log.d(">>>>>", "saveOnboardingFinished failed, id: $str, error: ${e.message}")
            null
        } as Any
    }

    override suspend fun savePracticeGoal(str: String): Any {
        try {
            apiService.savePracticeGoal(PracticeGoalRequest(str))
        } catch (_: Exception) {
        }
        return Unit as Any
    }

    override suspend fun saveUserStruggles(list: List<Integer>): Any {
        try {
            apiService.saveUserStruggles(StrugglesRequest(list.map { it.toInt() }))
        } catch (_: Exception) {
        }
        return Unit as Any
    }

    override suspend fun saveUsername(str: String): Any {
        try {
            apiService.saveUsername(UsernameRequest(str))
        } catch (_: Exception) {
        }
        return Unit as Any
    }

    override suspend fun saveUsersLevel(str: String): Any {
        try {
            apiService.saveUsersLevel(UsersLevelRequest(str))
        } catch (_: Exception) {
        }
        return Unit as Any
    }
}
