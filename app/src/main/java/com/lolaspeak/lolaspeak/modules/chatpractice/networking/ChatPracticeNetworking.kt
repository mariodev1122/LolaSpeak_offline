package com.lolaspeak.lolaspeak.modules.chatpractice.networking

import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.lolaspeak.lolaspeak.networking.NetworkApiService
import com.lolaspeak.lolaspeak.modules.chatpractice.model.FreeSpeakingChatProgressRequestParams
import com.lolaspeak.lolaspeak.modules.chatpractice.model.RegularChatProgressRequestParams
import com.lolaspeak.lolaspeak.networking.model.chatpractice.ChatDetails
import com.lolaspeak.lolaspeak.networking.model.chatpractice.ChatPhraseProgress
import com.lolaspeak.lolaspeak.networking.model.chatpractice.ChatPhraseProgressResponse
import com.lolaspeak.lolaspeak.networking.model.chatpractice.FreeSpeakingChatDetails
import com.lolaspeak.lolaspeak.networking.model.chatpractice.FreeSpeakingHintRequest
import com.lolaspeak.lolaspeak.networking.model.chatpractice.FreeSpeakingProgressResponse
import com.lolaspeak.lolaspeak.networking.model.chatpractice.FreeSpeakingTranslateRequest
import com.lolaspeak.lolaspeak.networking.model.common.OkResponse
import com.lolaspeak.lolaspeak.networking.model.common.StringResponse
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

    override suspend fun deleteChat(i: Int, str: String): OkResponse? {
        return (try {
            apiService.deleteChat(i, str)
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun deleteFreeSpeakingChat(topicId: Int, isUser: Boolean): OkResponse? {
        return (try {
            apiService.deleteFreeSpeakingChat(topicId, if (isUser) 1 else 0)
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun freeSpeakingHint(request: FreeSpeakingHintRequest, z: Boolean): StringResponse? {
        return (try {
            apiService.freeSpeakingHint(request, if (z) 1 else 0)
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun freeSpeakingTranslate(request: FreeSpeakingTranslateRequest): StringResponse? {
        return (try {
            apiService.freeSpeakingTranslate(request)
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun getChatDetails(i: Int, str: String): ChatDetails? {
        return (try {
            apiService.getChatDetails(i, str)
        } catch (e: Exception) {
            null
        })
    }

    override suspend fun getFreeSpeakingChatDetails(topicId: Int, isUser: Boolean): FreeSpeakingChatDetails? {
        return try {
            apiService.getFreeSpeakingChatDetails(topicId, if (isUser) 1 else 0)
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    override suspend fun saveChatPhraseProgress(params: RegularChatProgressRequestParams): ChatPhraseProgressResponse? {
        return try {
            val gson = Gson()
            val mediaTypeTextPlain = "text/plain".toMediaType()
            val progress = buildChatPhraseProgress(params)
            val paramsMap = progressToPartMap(gson, mediaTypeTextPlain, progress)
            params.challengeId?.let { challengeId ->
                paramsMap["challenge_id"] = challengeId.toString().toRequestBody(mediaTypeTextPlain)
            }
            val audioPart = createFilePart("audio_file", params.audioPath)
            val videoPart = createFilePart("video_file", params.videoPath)
            val previewPart = createFilePart("preview", params.previewPath)
            val intonationPart = createFilePart("intonation_image", params.intonationImagePath)
            apiService.saveChatPhraseProgress(
                params.phraseId,
                params.chatDifficulty,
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

    override suspend fun saveFreeSpeakingProgress(params: FreeSpeakingChatProgressRequestParams): FreeSpeakingProgressResponse? {
        return try {
            val gson = Gson()
            val mediaTypeTextPlain = "text/plain".toMediaType()
            val progress = buildFreeSpeakingProgress(params)
            val paramsMap = progressToPartMap(gson, mediaTypeTextPlain, progress)
            val audioPart = createFilePart("audio_file", params.audioPath)
            val videoPart = createFilePart("video_file", params.videoPath)
            val previewPart = createFilePart("preview", params.previewPath)
            apiService.saveFreeSpeakingProgress(
                params.chatId,
                audioPart,
                videoPart,
                previewPart,
                paramsMap,
            )
        } catch (e: Exception) {
            null
        }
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
            guidedSpeakingCorrectedText = grammar?.correctedSentence,
            guidedSpeakingSimilarity = grammar?.similarity,
            guidedSpeakingInserts = grammar?.inserts,
            guidedSpeakingDeletions = grammar?.deletions,
            guidedSpeakingReplaces = grammar?.replaces,
            guidedSpeakingEquals = grammar?.equals,
            guidedSpeakingRecognizedSentenceList = grammar?.recognizedSentenceList,
            guidedSpeakingImprovedSentenceList = grammar?.improvedSentenceList,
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
