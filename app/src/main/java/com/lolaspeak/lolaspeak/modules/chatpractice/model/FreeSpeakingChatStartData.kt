package com.lolaspeak.lolaspeak.modules.chatpractice.model


data class FreeSpeakingChatStartData(
    val chatId: Int,
    val completed: Boolean,
    val completedTasks: Int,
    val description: String,
    val isNew: Boolean,
    val localTTSVoiceType: ChatVoiceType,
    val maxUsersPhraseCount: Int,
    val messages: List<ChatMessageItem>,
    val nextPhrase: NextPhraseItem,
    val partnerName: String,
    val task: FreeSpeakingTask,
    val totalTasks: Int
)
