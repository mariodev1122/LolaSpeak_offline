package com.lolaspeak.lolaspeak.networking.model.speak


data class FreeSpeakingData(
    val available: Boolean,
    val data: List<FreeSpeakingTopicItem>
)
