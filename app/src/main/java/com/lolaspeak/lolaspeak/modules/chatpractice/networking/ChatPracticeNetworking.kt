package com.lolaspeak.lolaspeak.modules.chatpractice.networking

import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.lolaspeak.lolaspeak.networking.NetworkApiService
import com.lolaspeak.lolaspeak.modules.chatpractice.model.FreeSpeakingChatProgressRequestParams
import com.lolaspeak.lolaspeak.modules.chatpractice.model.RegularChatProgressRequestParams
import com.lolaspeak.lolaspeak.networking.model.chatpractice.ChatPhraseProgress
import com.lolaspeak.lolaspeak.networking.model.chatpractice.ChatPhraseProgressResponse
import com.lolaspeak.lolaspeak.networking.model.chatpractice.FreeSpeakingHintRequest
import com.lolaspeak.lolaspeak.networking.model.chatpractice.FreeSpeakingTranslateRequest
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.MultipartBody
import okhttp3.RequestBody
import okhttp3.RequestBody.Companion.asRequestBody
import okhttp3.RequestBody.Companion.toRequestBody
import java.io.File
import java.time.Instant

class ChatPracticeNetworking(
    private val apiService: NetworkApiService,
) : ChatPracticeNetworkingInput {

    override suspend fun deleteChat(i: Int, str: String): Any {
        return (try {
            apiService.deleteChat(i, str)
        } catch (e: Exception) {
            null
        }) as Any
    }

    override suspend fun deleteFreeSpeakingChat(i: Int, z: Boolean): Any {
        return (try {
            apiService.deleteFreeSpeakingChat(i, if (z) 1 else 0)
        } catch (e: Exception) {
            null
        }) as Any
    }

    override suspend fun freeSpeakingHint(freeSpeakingHintRequest: FreeSpeakingHintRequest, z: Boolean): Any {
        return (try {
            apiService.freeSpeakingHint(freeSpeakingHintRequest, if (z) 1 else 0)
        } catch (e: Exception) {
            null
        }) as Any
    }

    override suspend fun freeSpeakingTranslate(freeSpeakingTranslateRequest: FreeSpeakingTranslateRequest): Any {
        return (try {
            apiService.freeSpeakingTranslate(freeSpeakingTranslateRequest)
        } catch (e: Exception) {
            null
        }) as Any
    }

    override suspend fun getChatDetails(i: Int, str: String): Any {
        return (try {
            apiService.getChatDetails(i, str)
        } catch (e: Exception) {
            null
        }) as Any
    }

    override suspend fun getFreeSpeakingChatDetails(i: Int, z: Boolean): Any {
        return try {
            apiService.getFreeSpeakingChatDetails(i, if (z) 1 else 0)
        } catch (e: Exception) {
            e.printStackTrace()
            null
        } as Any
    }

    override suspend fun saveChatPhraseProgress(regularChatProgressRequestParams: RegularChatProgressRequestParams): ChatPhraseProgressResponse? {
        return try {
            val gson = Gson()
            val mediaTypeTextPlain = "text/plain".toMediaType()
            val progress = buildChatPhraseProgress(regularChatProgressRequestParams)
            val paramsMap = progressToPartMap(gson, mediaTypeTextPlain, progress)
            regularChatProgressRequestParams.challengeId?.let { challengeId ->
                paramsMap["challenge_id"] = challengeId.toString().toRequestBody(mediaTypeTextPlain)
            }
            val audioPart = createFilePart("audio_file", regularChatProgressRequestParams.audioPath)
            val videoPart = createFilePart("video_file", regularChatProgressRequestParams.videoPath)
            val previewPart = createFilePart("preview", regularChatProgressRequestParams.previewPath)
            val intonationPart = createFilePart("intonation_image", regularChatProgressRequestParams.intonationImagePath)
            apiService.saveChatPhraseProgress(
                regularChatProgressRequestParams.phraseId,
                regularChatProgressRequestParams.chatDifficulty,
                audioPart,
                videoPart,
                previewPart,
                intonationPart,
                paramsMap,
            )
        } catch (e: Exception) {
            null
        }
    }

    override suspend fun saveFreeSpeakingProgress(freeSpeakingChatProgressRequestParams: FreeSpeakingChatProgressRequestParams): Any {
        return try {
            val gson = Gson()
            val mediaTypeTextPlain = "text/plain".toMediaType()
            val progress = buildFreeSpeakingProgress(freeSpeakingChatProgressRequestParams)
            val paramsMap = progressToPartMap(gson, mediaTypeTextPlain, progress)
            val audioPart = createFilePart("audio_file", freeSpeakingChatProgressRequestParams.audioPath)
            val videoPart = createFilePart("video_file", freeSpeakingChatProgressRequestParams.videoPath)
            val previewPart = createFilePart("preview", freeSpeakingChatProgressRequestParams.previewPath)
            apiService.saveFreeSpeakingProgress(
                freeSpeakingChatProgressRequestParams.chatId,
                audioPart,
                videoPart,
                previewPart,
                paramsMap,
            )
        } catch (e: Exception) {
            null
        } as Any
    }

    private fun buildChatPhraseProgress(params: RegularChatProgressRequestParams): ChatPhraseProgress {
        val grammar = params.grammarResult
        return ChatPhraseProgress(
            phraseId = params.phraseId,
            recognizedText = params.recognizedString,
            quality = params.quality,
            audioSource = params.audioPath,
            videoSource = params.videoPath.takeIf { it.isNotBlank() },
            preview = params.previewPath.takeIf { it.isNotBlank() },
            createdAt = Instant.now().toString(),
            pronunciationResult = params.pronunciationResult,
            phonemesProbabilities = params.phonemesProbabilities,
            guidedSpeakingCorrectedText = grammar.correctedSentence,
            guidedSpeakingSimilarity = grammar.similarity,
            guidedSpeakingInserts = grammar.inserts,
            guidedSpeakingDeletions = grammar.deletions,
            guidedSpeakingReplaces = grammar.replaces,
            guidedSpeakingEquals = grammar.equals,
            guidedSpeakingRecognizedSentenceList = grammar.recognizedSentenceList,
            guidedSpeakingImprovedSentenceList = grammar.improvedSentenceList,
        )
    }

    private fun buildFreeSpeakingProgress(params: FreeSpeakingChatProgressRequestParams): ChatPhraseProgress {
        val grammar = params.grammarResult
        return ChatPhraseProgress(
            phraseId = params.chatId,
            recognizedText = params.recognizedString,
            quality = params.quality,
            audioSource = params.audioPath,
            videoSource = params.videoPath.takeIf { it.isNotBlank() },
            preview = params.previewPath.takeIf { it.isNotBlank() },
            createdAt = Instant.now().toString(),
            pronunciationResult = null,
            phonemesProbabilities = null,
            guidedSpeakingCorrectedText = grammar.correctedSentence,
            guidedSpeakingSimilarity = grammar.similarity,
            guidedSpeakingInserts = grammar.inserts,
            guidedSpeakingDeletions = grammar.deletions,
            guidedSpeakingReplaces = grammar.replaces,
            guidedSpeakingEquals = grammar.equals,
            guidedSpeakingRecognizedSentenceList = grammar.recognizedSentenceList,
            guidedSpeakingImprovedSentenceList = grammar.improvedSentenceList,
        )
    }

    private fun createFilePart(fieldName: String, path: String): MultipartBody.Part? {
        if (path.isBlank()) return null
        val file = File(path)
        if (!file.exists()) return null
        return MultipartBody.Part.createFormData(
            fieldName,
            file.name,
            file.asRequestBody("application/octet-stream".toMediaType()),
        )
    }

    private fun progressToPartMap(
        gson: Gson,
        mediaType: okhttp3.MediaType,
        progress: ChatPhraseProgress,
    ): MutableMap<String?, RequestBody?> {
        val type = object : TypeToken<Map<String?, Any?>>() {}.type
        @Suppress("UNCHECKED_CAST")
        val fields = gson.fromJson<Map<String?, Any?>>(gson.toJson(progress), type)
        return fields.mapValues { (_, value) ->
            gson.toJson(value).toRequestBody(mediaType)
        }.toMutableMap()
    }
}
