package com.lolaspeak.lolaspeak.networking.model.chatpractice

import com.google.gson.annotations.SerializedName

data class FreeSpeakingChatDetails(
    @SerializedName("chat_id")
    val chatId: Int,
    val completed: Boolean,
    val description: String?,
    val image: String?,
    @SerializedName("is_new")
    val isNew: Boolean,
    @SerializedName("max_users_phrase_count")
    val maxUsersPhraseCount: Int?,
    val messages: List<FreeSpeakingChatMessage>,
    @SerializedName("small_image")
    val smallImage: String?,
    @SerializedName("smallest_image")
    val smallestImage: String?,
    val task: String?,
    @SerializedName("task_translate")
    val taskTranslation: String?,
    @SerializedName("total_tasks")
    val totalTasks: Int,
    @SerializedName("total_tasks_completed")
    val totalTasksCompleted: Int,
    @SerializedName("voice_type")
    val voiceType: String?
)
