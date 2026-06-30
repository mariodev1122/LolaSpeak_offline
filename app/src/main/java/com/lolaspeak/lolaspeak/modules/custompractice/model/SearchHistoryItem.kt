package com.lolaspeak.lolaspeak.modules.custompractice.model

import com.lolaspeak.lolaspeak.networking.model.speak.aicontent.GeneratedAiContentResponse

data class SearchHistoryItem private constructor(
    val position: Int,
    val page: Int,
    val id: Int,
    val ids: List<Int>,
    val image: String,
    val title: String,
    val type: AiContentType,
    val started: Boolean,
    val total: Int,
    val completed: Int,
    val available: Boolean,
) {
    companion object {
        fun create(position: Int, page: Int, data: GeneratedAiContentResponse): SearchHistoryItem? {
            val available = data.available
            val contentType = AiContentType.parse(data.contentType)
            val content = data.content ?: return null

            return when (contentType) {
                AiContentType.AI_CHAT -> {
                    val aiChatItem = content.aiChatItem ?: return null
                    SearchHistoryItem(
                        position = position,
                        page = page,
                        id = aiChatItem.id,
                        ids = emptyList(),
                        image = aiChatItem.image.orEmpty(),
                        title = content.title,
                        type = contentType,
                        started = aiChatItem.progress != null,
                        total = aiChatItem.goalsCount,
                        completed = aiChatItem.progress?.goalsPassed ?: 0,
                        available = available,
                    )
                }
                AiContentType.PHRASES -> {
                    val item = content.aiPronunciationItem ?: return null
                    SearchHistoryItem(
                        position = position,
                        page = page,
                        id = item.id,
                        ids = item.ids.map { it.toInt() },
                        image = "",
                        title = content.title,
                        type = contentType,
                        started = item.started,
                        total = item.progress?.total ?: 0,
                        completed = item.progress?.completed ?: 0,
                        available = available,
                    )
                }
                AiContentType.GRAMMAR_EXERCISE -> {
                    val item = content.aiGrammarExerciseItem ?: return null
                    val completed = if (item.started) item.progress?.completed ?: 0 else 0
                    SearchHistoryItem(
                        position = position,
                        page = page,
                        id = item.id,
                        ids = item.ids.map { it.toInt() },
                        image = "",
                        title = content.title,
                        type = contentType,
                        started = item.started,
                        total = item.progress?.total ?: 0,
                        completed = completed,
                        available = available,
                    )
                }
                AiContentType.GRAMMAR_SPEAKING -> {
                    val item = content.aiGrammarSpeakingItem ?: return null
                    SearchHistoryItem(
                        position = position,
                        page = page,
                        id = item.id,
                        ids = item.ids.map { it.toInt() },
                        image = "",
                        title = content.title,
                        type = contentType,
                        started = item.started,
                        total = item.progress?.total ?: 0,
                        completed = item.progress?.completed ?: 0,
                        available = available,
                    )
                }
                AiContentType.WORDS -> {
                    val item = content.aiWordsItem ?: return null
                    val completed = if (item.started) item.progress?.completed ?: 0 else 0
                    SearchHistoryItem(
                        position = position,
                        page = page,
                        id = item.id,
                        ids = item.ids.map { it.toInt() },
                        image = "",
                        title = content.title,
                        type = contentType,
                        started = item.started,
                        total = item.progress?.total ?: 0,
                        completed = completed,
                        available = available,
                    )
                }
                AiContentType.UNKNOWN -> null
            }
        }
    }
}
