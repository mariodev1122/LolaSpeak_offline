package com.lolaspeak.lolaspeak.modules.firstlaunch.networking

import com.lolaspeak.lolaspeak.networking.model.common.OkResponse
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.FirstLaunchResponse
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.HowDidYouFindAndAgeResponse
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.HowsResponse
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.StruggleResponse
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.WhysResponse

interface FirstLaunchNetworkingInput {

    suspend fun getData(): FirstLaunchResponse?
    suspend fun getFirstLaunchHows(): HowsResponse?
    suspend fun getFirstLaunchWhys(): WhysResponse?
    suspend fun getHowDidYouFindAndAge(): HowDidYouFindAndAgeResponse?
    suspend fun getStruggles(): StruggleResponse?
    suspend fun saveAge(age: Int)
    suspend fun saveFavoriteTopics(topics: List<Int>)
    suspend fun saveFirstLaunchHows(hows: List<Int>)
    suspend fun saveFirstLaunchWhys(whys: List<Int>)
    suspend fun saveHowYouFind(howFind: Int)
    suspend fun saveNotifications(enable: Boolean, time: String)
    suspend fun saveOnboardingFinished(id: String): OkResponse?
    suspend fun savePracticeGoal(goal: String)
    suspend fun saveUserStruggles(struggles: List<Int>)
    suspend fun saveUsername(name: String)
    suspend fun saveUsersLevel(level: String)
}
