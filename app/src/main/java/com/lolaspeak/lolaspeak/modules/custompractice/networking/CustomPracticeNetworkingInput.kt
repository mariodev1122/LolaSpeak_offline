package com.lolaspeak.lolaspeak.modules.custompractice.networking

import com.lolaspeak.lolaspeak.modules.custompractice.model.AiTabLayoutItemType
import com.lolaspeak.lolaspeak.networking.model.speak.aicontent.AiContentGenerateResponse
import com.lolaspeak.lolaspeak.networking.model.speak.aicontent.AiContentSearchPromptsResponse
import com.lolaspeak.lolaspeak.networking.model.speak.aicontent.AiSearchHistoryResponse
import com.lolaspeak.lolaspeak.networking.model.speak.aicontent.GeneratedAiContentResponse

interface CustomPracticeNetworkingInput {

    suspend fun generateAiContent(topic: String, aiTabLayoutItemType: AiTabLayoutItemType): AiContentGenerateResponse?
    suspend fun getAiContentSearchPrompts(): AiContentSearchPromptsResponse?
    suspend fun getAiSearchHistory(p: Int): AiSearchHistoryResponse?
    suspend fun getLastGeneratedAiContent(): GeneratedAiContentResponse?
}
