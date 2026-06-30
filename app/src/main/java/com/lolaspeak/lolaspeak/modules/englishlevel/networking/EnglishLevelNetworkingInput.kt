package com.lolaspeak.lolaspeak.modules.englishlevel.networking

import com.lolaspeak.lolaspeak.networking.model.users.UsersLevelResponse

interface EnglishLevelNetworkingInput {
    suspend fun getUsersLevel(): UsersLevelResponse?
    suspend fun saveUsersLevel(level: String)
}
