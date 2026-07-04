package com.lolaspeak.lolaspeak.modules.profile.model

enum class UserStreakState {
    ACTIVE,
    FUTURE,
    MISSED;

    companion object {
        fun parse(value: String): UserStreakState = when (value) {
            "ACTIVE" -> ACTIVE
            "MISSED" -> MISSED
            "FUTURE" -> FUTURE
            else -> FUTURE
        }
    }
}
