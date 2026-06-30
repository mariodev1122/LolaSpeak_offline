package com.lolaspeak.lolaspeak.modules.custompractice.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService
import com.lolaspeak.lolaspeak.modules.custompractice.model.AiTabLayoutItemType
import com.lolaspeak.lolaspeak.networking.model.speak.aicontent.AiContentGenerateRequest

class CustomPracticeNetworking(
    private val apiService: NetworkApiService,
) : CustomPracticeNetworkingInput {

    override suspend fun generateAiContent(str: String, aiTabLayoutItemType: AiTabLayoutItemType): Any {
        return (try {
            val request = AiContentGenerateRequest(java.lang.Integer(0), "", str)
            when (aiTabLayoutItemType) {
                AiTabLayoutItemType.AI_CHAT -> apiService.generateAiChat(request)
                AiTabLayoutItemType.ACCENT -> apiService.generateAiPronunciation(request)
                AiTabLayoutItemType.GRAMMAR -> apiService.generateAiGrammarExercise(request)
                AiTabLayoutItemType.WORDS -> apiService.generateAiWords(request)
            }
        } catch (e: Exception) {
            null
        }) as Any
    }

    override suspend fun getAiContentSearchPrompts(): Any {
        return (try {
            apiService.getAiContentSearchPrompts()
        } catch (e: Exception) {
            null
        }) as Any
    }

    override suspend fun getAiSearchHistory(i: Int): Any {
        return (try {
            apiService.getAiSearchHistory(i)
        } catch (e: Exception) {
            null
        }) as Any
    }

    override suspend fun getLastGeneratedAiContent(): Any {
        return (try {
            apiService.getLastGeneratedAiContent()
        } catch (e: Exception) {
            null
        }) as Any
    }
}
