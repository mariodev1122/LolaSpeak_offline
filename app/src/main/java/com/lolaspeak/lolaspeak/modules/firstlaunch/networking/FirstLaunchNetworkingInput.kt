package com.lolaspeak.lolaspeak.modules.firstlaunch.networking

import com.lolaspeak.lolaspeak.networking.model.common.OkResponse
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.FirstLaunchResponse
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.HowDidYouFindAndAgeResponse
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.HowsResponse
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.StruggleResponse
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.WhysResponse
import kotlin.Unit
import kotlin.coroutines.Continuation

interface FirstLaunchNetworkingInput {

    suspend fun getData(): FirstLaunchResponse?
    suspend fun getFirstLaunchHows(): HowsResponse?
    suspend fun getFirstLaunchWhys(): WhysResponse?
    suspend fun getHowDidYouFindAndAge(): HowDidYouFindAndAgeResponse?
    suspend fun getStruggles(): StruggleResponse?
    suspend fun saveAge(i: Int)
    suspend fun saveFavoriteTopics(list: List<Int>)
    suspend fun saveFirstLaunchHows(list: List<Int>)
    suspend fun saveFirstLaunchWhys(list: List<Int>)
    suspend fun saveHowYouFind(i: Int)
    suspend fun saveNotifications(z: Boolean, str: String)
    suspend fun saveOnboardingFinished(str: String): OkResponse?
    suspend fun savePracticeGoal(str: String)
    suspend fun saveUserStruggles(list: List<Int>)
    suspend fun saveUsername(str: String)
    suspend fun saveUsersLevel(str: String)
}
