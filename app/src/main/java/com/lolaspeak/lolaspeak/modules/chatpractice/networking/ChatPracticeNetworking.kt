package com.lolaspeak.lolaspeak.modules.chatpractice.networking

import com.google.gson.GsonBuilder
import com.lolaspeak.lolaspeak.networking.NetworkApiService
import com.lolaspeak.lolaspeak.modules.chatpractice.model.FreeSpeakingChatProgressRequestParams
import com.lolaspeak.lolaspeak.modules.chatpractice.model.RegularChatProgressRequestParams
import com.lolaspeak.lolaspeak.networking.model.chatpractice.ChatDetails
import com.lolaspeak.lolaspeak.networking.model.chatpractice.ChatPhraseProgressResponse
import com.lolaspeak.lolaspeak.networking.model.chatpractice.FreeSpeakingChatDetails
import com.lolaspeak.lolaspeak.networking.model.chatpractice.FreeSpeakingHintRequest
import com.lolaspeak.lolaspeak.networking.model.chatpractice.FreeSpeakingProgressResponse
import com.lolaspeak.lolaspeak.networking.model.chatpractice.FreeSpeakingTranslateRequest
import com.lolaspeak.lolaspeak.networking.model.common.OkResponse
import com.lolaspeak.lolaspeak.networking.model.common.StringResponse
import com.lolaspeak.lolaspeak.services.grammar.model.GrammarResult
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.MultipartBody
import okhttp3.RequestBody
import okhttp3.RequestBody.Companion.asRequestBody
import okhttp3.RequestBody.Companion.toRequestBody
import java.io.File

class ChatPracticeNetworking(
    private val apiService: NetworkApiService,
) : ChatPracticeNetworkingInput {

    override suspend fun deleteChat(chatId: Int, difficulty: String): OkResponse? {
        return (try {
            apiService.deleteChat(chatId, difficulty)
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

    override suspend fun freeSpeakingHint(request: FreeSpeakingHintRequest, isUser: Boolean): StringResponse? {
        return (try {
            apiService.freeSpeakingHint(request, if (isUser) 1 else 0)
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

    override suspend fun getChatDetails(chatId: Int, difficulty: String): ChatDetails? {
        return (try {
            apiService.getChatDetails(chatId, difficulty)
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
            val mediaTypeTextPlain = "text/plain".toMediaType()
            val gson = GsonBuilder().serializeNulls().create()
            val paramsMap = LinkedHashMap<String?, RequestBody?>()

            paramsMap["recognized_string"] =
                params.recognizedString.toRequestBody(mediaTypeTextPlain)
            paramsMap["quality"] =
                params.quality.toString().toRequestBody(mediaTypeTextPlain)
            params.challengeId?.let { challengeId ->
                paramsMap["challenge_id"] =
                    challengeId.toString().toRequestBody(mediaTypeTextPlain)
            }

            params.phonemesProbabilities
                ?.takeIf { it.isNotEmpty() }
                ?.let { phonemes ->
                    putJsonPart(paramsMap, gson, mediaTypeTextPlain, "phonemes_probabilities", phonemes)
                }
            params.pronunciationResult
                ?.takeIf { it.isNotEmpty() }
                ?.let { pronunciation ->
                    putJsonPart(paramsMap, gson, mediaTypeTextPlain, "pronunciation_result", pronunciation)
                }

            addGuidedSpeakingParts(paramsMap, gson, mediaTypeTextPlain, params.grammarResult)

            val audioPart = createFilePart("audio", params.audioPath, "audio/*")
            val videoPart = createFilePart("video", params.videoPath, "video/*")
            val previewPart = createFilePart("preview", params.previewPath, "image/*")
            val intonationPart = createFilePart("intonation", params.intonationImagePath, "image/*")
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
            val mediaTypeTextPlain = "text/plain".toMediaType()
            val gson = GsonBuilder().serializeNulls().create()
            val paramsMap = LinkedHashMap<String?, RequestBody?>()

            paramsMap["message"] =
                params.recognizedString.toRequestBody(mediaTypeTextPlain)
            paramsMap["quality"] =
                params.quality.toString().toRequestBody(mediaTypeTextPlain)

            addFreeSpeakingGrammarParts(paramsMap, gson, mediaTypeTextPlain, params.grammarResult)

            val audioPart = createFilePart("audio", params.audioPath, "audio/*")
            val videoPart = createFilePart("video", params.videoPath, "video/*")
            val previewPart = createFilePart("preview", params.previewPath, "image/*")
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

    private fun createFilePart(fieldName: String, path: String, mimeType: String): MultipartBody.Part? {
        if (path.isBlank()) return null
        val file = File(path)
        if (!file.exists()) return null
        return MultipartBody.Part.createFormData(
            fieldName,
            file.name,
            file.asRequestBody(mimeType.toMediaType()),
        )
    }

    private fun putJsonPart(
        map: MutableMap<String?, RequestBody?>,
        gson: com.google.gson.Gson,
        mediaType: okhttp3.MediaType,
        key: String,
        value: Any?,
    ) {
        try {
            map[key] = gson.toJson(value).toRequestBody(mediaType)
        } catch (_: Exception) {
        }
    }

    private fun addGuidedSpeakingParts(
        map: MutableMap<String?, RequestBody?>,
        gson: com.google.gson.Gson,
        mediaType: okhttp3.MediaType,
        grammar: GrammarResult?,
    ) {
        if (grammar == null) return
        map["guided_speaking_corrected_text"] =
            grammar.correctedSentence.toRequestBody(mediaType)
        map["guided_speaking_similarity"] =
            grammar.similarity.toString().toRequestBody(mediaType)
        putJsonPart(map, gson, mediaType, "guided_speaking_inserts", grammar.inserts)
        putJsonPart(map, gson, mediaType, "guided_speaking_deletions", grammar.deletions)
        putJsonPart(map, gson, mediaType, "guided_speaking_replaces", grammar.replaces)
        putJsonPart(map, gson, mediaType, "guided_speaking_equals", grammar.equals)
        putJsonPart(map, gson, mediaType, "guided_speaking_recognized_sentence_list", grammar.recognizedSentenceList)
        putJsonPart(map, gson, mediaType, "guided_speaking_improved_sentence_list", grammar.improvedSentenceList)
    }

    private fun addFreeSpeakingGrammarParts(
        map: MutableMap<String?, RequestBody?>,
        gson: com.google.gson.Gson,
        mediaType: okhttp3.MediaType,
        grammar: GrammarResult,
    ) {
        map["corrected_text"] = grammar.correctedSentence.toRequestBody(mediaType)
        map["similarity"] = grammar.similarity.toString().toRequestBody(mediaType)
        grammar.goalCompleted?.let { completed ->
            map["task_completed"] = completed.toString().toRequestBody(mediaType)
        }
        putJsonPart(map, gson, mediaType, "inserts", grammar.inserts)
        putJsonPart(map, gson, mediaType, "deletions", grammar.deletions)
        putJsonPart(map, gson, mediaType, "replaces", grammar.replaces)
        putJsonPart(map, gson, mediaType, "equals", grammar.equals)
        putJsonPart(map, gson, mediaType, "recognized_sentence_list", grammar.recognizedSentenceList)
        putJsonPart(map, gson, mediaType, "improved_sentence_list", grammar.improvedSentenceList)
        putJsonPart(map, gson, mediaType, "nativeness", grammar.nativeness)
    }
}
