package com.lolaspeak.lolaspeak.modules.chatpractice.services

import com.danikula.videocache.HttpProxyCacheServer
import com.lolaspeak.lolaspeak.extensions.cacheUrlAsync
import com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatMessageItem
import com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatPhraseContentType
import com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatProgressResponse
import com.lolaspeak.lolaspeak.modules.chatpractice.model.FreeSpeakingChatProgressRequestParams
import com.lolaspeak.lolaspeak.modules.chatpractice.model.FreeSpeakingChatStartData
import com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatVoiceType
import com.lolaspeak.lolaspeak.modules.chatpractice.model.FreeSpeakingTask
import com.lolaspeak.lolaspeak.modules.chatpractice.model.NextPhraseItem
import com.lolaspeak.lolaspeak.modules.chatpractice.model.PartnerMessageTheme
import com.lolaspeak.lolaspeak.modules.chatpractice.model.RegularChatProgressRequestParams
import com.lolaspeak.lolaspeak.modules.chatpractice.model.RegularChatStartData
import com.lolaspeak.lolaspeak.modules.chatpractice.networking.ChatPracticeNetworkingInput
import com.lolaspeak.lolaspeak.modules.readingchats.model.ChatDifficulty
import com.lolaspeak.lolaspeak.networking.model.chatpractice.ChatDetails
import com.lolaspeak.lolaspeak.networking.model.chatpractice.ChatPhrase
import com.lolaspeak.lolaspeak.networking.model.chatpractice.ChatPhraseProgress
import com.lolaspeak.lolaspeak.networking.model.chatpractice.ChatPhraseProgressResponse
import com.lolaspeak.lolaspeak.networking.model.chatpractice.FreeSpeakingChatDetails
import com.lolaspeak.lolaspeak.networking.model.chatpractice.FreeSpeakingChatMessage
import com.lolaspeak.lolaspeak.networking.model.chatpractice.FreeSpeakingHintRequest
import com.lolaspeak.lolaspeak.networking.model.chatpractice.FreeSpeakingProgressResponse
import com.lolaspeak.lolaspeak.networking.model.chatpractice.FreeSpeakingTranslateRequest
import com.lolaspeak.lolaspeak.networking.model.common.StringResponse
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex
import com.lolaspeak.lolaspeak.services.grammar.model.GrammarResult
import com.lolaspeak.lolaspeak.services.pronunciation.model.ProcessedPronunciationResult
import com.lolaspeak.lolaspeak.services.remoteconfig.model.FreeSpeakingConfig
import com.lolaspeak.lolaspeak.services.remoteconfig.model.PronunciationSettings
import com.lolaspeak.lolaspeak.services.texttospeech.TextToSpeechServiceInput
import java.io.File
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.joinAll
import kotlinx.coroutines.launch

class ChatDataService(
    private val chatPracticeNetworking: ChatPracticeNetworkingInput,
    private val textToSpeechService: TextToSpeechServiceInput,
    private val proxy: HttpProxyCacheServer,
    private val pronunciationSettings: PronunciationSettings,
    private val freeSpeakingConfig: FreeSpeakingConfig,
    private val isLolaSpeakApp: Boolean,
    private var chatDifficulty: ChatDifficulty,
    private val isFreeSpeaking: Boolean,
    private val isUserGenerated: Boolean,
    private val chatId: Int,
    private var showAudioOnly: Boolean,
) {
    private var partnerMessageTheme = PartnerMessageTheme.DEFAULT
    private var freeSpeakingPartnerImage = ""
    private var freeSpeakingPartnerVoice = ""
    private var translationsEnabled = true

    fun setTranslationsEnabled(enabled: Boolean) {
        translationsEnabled = enabled
    }

    fun setChatDifficulty(difficulty: ChatDifficulty) {
        chatDifficulty = difficulty
    }

    fun setShowAudioOnly(showAudioOnly: Boolean) {
        this.showAudioOnly = showAudioOnly
    }

    suspend fun getRegularChatStartData(): RegularChatStartData? {
        val chatDetails = chatPracticeNetworking.getChatDetails(chatId, chatDifficulty.toString()) as? ChatDetails
            ?: return null
        partnerMessageTheme = PartnerMessageTheme.parse(chatDetails.theme)

        val userPhrases = chatDetails.phrases.filter { it.isUserPhrase }
        val urls = userPhrases.flatMap { phrase -> mediaUrlsFromProgress(phrase.progress) }
        precacheUsersMediaData(urls)

        val messages = if (chatDetails.started) {
            chatDetails.phrases.mapNotNull { phrase ->
                when {
                    phrase.isUserPhrase && phrase.progress != null -> createUserMessageFromPhrase(phrase)
                    !phrase.isUserPhrase && phrase.id != chatDetails.next.id -> createPartnerMessageFromPhrase(phrase)
                    else -> null
                }
            }
        } else {
            emptyList()
        }

        return RegularChatStartData(
            chatTitle = chatDetails.title,
            isUserPhraseMap = chatDetails.isUserPhraseMap?.map { it ?: false } ?: emptyList(),
            messages = messages,
            nextPhrase = NextPhraseItem(
                chatDetails.next,
                translationsEnabled,
                isLolaSpeakApp,
                chatDifficulty,
            ),
            partnerName = chatDetails.partner.name,
            started = chatDetails.started,
            totalPhrasesCount = chatDetails.totalPhrasesCount,
        )
    }

    suspend fun getFreeSpeakingChatStartData(): FreeSpeakingChatStartData? {
        val chatDetails = chatPracticeNetworking.getFreeSpeakingChatDetails(chatId, isUserGenerated)
            as? FreeSpeakingChatDetails ?: return null

        freeSpeakingPartnerImage = chatDetails.smallestImage
            ?: chatDetails.smallImage
            ?: chatDetails.image
            ?: ""
        freeSpeakingPartnerVoice = chatDetails.voiceType.orEmpty()

        val messages = chatDetails.messages.map { freeSpeakingMessageToItem(it) }
        val urls = messages.flatMap { message ->
            listOfNotNull(message.audioSource, message.videoSource).filter { it.isNotBlank() }
        }
        precacheUsersMediaData(urls)

        coroutineScope {
            messages
                .filter { !it.isUserPhrase && it.text.isNotBlank() }
                .map { message -> launch { getTtsAudioFile(message.text) } }
                .joinAll()
        }

        return FreeSpeakingChatStartData(
            chatId = chatDetails.chatId,
            completed = chatDetails.completed,
            completedTasks = chatDetails.totalTasksCompleted,
            description = chatDetails.description.orEmpty(),
            isNew = chatDetails.isNew,
            localTTSVoiceType = ChatVoiceType.parse(chatDetails.voiceType.orEmpty()),
            maxUsersPhraseCount = chatDetails.maxUsersPhraseCount?.toInt() ?: 0,
            messages = messages,
            nextPhrase = NextPhraseItem.createFreeSpeakingNextPhrase(freeSpeakingConfig.maxRecordingDurationMs),
            partnerName = FREE_SPEAKING_PARTNER_NAME,
            task = createFreeSpeakingTask(chatDetails.task, chatDetails.taskTranslation),
            totalTasks = chatDetails.totalTasks,
        )
    }

    fun createUserAnswerMessage(
        nextPhrase: NextPhraseItem,
        recordedAudioPath: String,
        recordedVideoPath: String,
        recordedImagePath: String,
        recognizedText: String,
        recognizedIndices: List<WordIndex>,
        processedRecognitionResult: ProcessedPronunciationResult,
        grammarResult: GrammarResult,
        quality: Float,
    ): ChatMessageItem {
        val displayText = if (isFreeSpeaking || chatDifficulty == ChatDifficulty.GUIDED_SPEAKING) {
            recognizedText
        } else {
            nextPhrase.text
        }
        return ChatMessageItem(
            id = nextPhrase.id,
            phraseId = nextPhrase.phraseId,
            isUserPhrase = true,
            chatDifficulty = chatDifficulty,
            videoSource = recordedVideoPath,
            audioSource = recordedAudioPath,
            coverImage = recordedImagePath,
            text = displayText,
            guidedSpeakingHintText = nextPhrase.text,
            translation = nextPhrase.translation,
            translationsEnabled = translationsEnabled,
            recognizedIndices = recognizedIndices,
            pronunciationResult = processedRecognitionResult,
            grammarResult = grammarResult,
            contentType = nextPhrase.contentType,
            quality = quality,
            showFavorites = nextPhrase.showFavorites,
            partnerMessageTheme = partnerMessageTheme,
            showAudioOnly = showAudioOnly,
        )
    }

    suspend fun deleteChat() {
        if (isFreeSpeaking) {
            chatPracticeNetworking.deleteFreeSpeakingChat(chatId, isUserGenerated)
        } else {
            chatPracticeNetworking.deleteChat(chatId, chatDifficulty.toString())
        }
    }

    suspend fun sendRegularChatProgress(
        progressParams: RegularChatProgressRequestParams,
    ): ChatProgressResponse? {
        val response = chatPracticeNetworking.saveChatPhraseProgress(progressParams)
            as? ChatPhraseProgressResponse ?: return null

        val messages = response.nextPhrases?.map(::createPartnerMessageFromPhrase).orEmpty()
        val urls = messages.flatMap { message ->
            listOfNotNull(message.audioSource, message.videoSource).filter { it.isNotBlank() }
        }
        precacheUsersMediaData(urls)

        return ChatProgressResponse(
            chatQuality = response.chatQuality ?: 0f,
            currentFreeSpeakingTaskCompleted = false,
            freeSpeakingAvailable = false,
            freeSpeakingCompleted = false,
            freeSpeakingCompletedTasks = 0,
            freeSpeakingLevel = "",
            freeSpeakingNativeness = 0f,
            freeSpeakingTask = FreeSpeakingTask("", ""),
            freeSpeakingTotalTasks = 0,
            freeSpeakingWordsSpoken = 0,
            messages = messages,
            nextPhrase = NextPhraseItem(
                response.nextAnswer,
                translationsEnabled,
                isLolaSpeakApp,
                chatDifficulty,
            ),
        )
    }

    suspend fun sendFreeSpeakingProgress(
        progressParams: FreeSpeakingChatProgressRequestParams,
    ): ChatProgressResponse? {
        val response = chatPracticeNetworking.saveFreeSpeakingProgress(progressParams)
            as? FreeSpeakingProgressResponse ?: return null

        val partnerMessage = freeSpeakingMessageToItem(response.message)
        if (!partnerMessage.isUserPhrase && partnerMessage.text.isNotBlank()) {
            getTtsAudioFile(partnerMessage.text)
        }

        return ChatProgressResponse(
            chatQuality = response.quality ?: 0f,
            currentFreeSpeakingTaskCompleted = response.aiTaskCompleted,
            freeSpeakingAvailable = response.available ?: true,
            freeSpeakingCompleted = response.completed,
            freeSpeakingCompletedTasks = response.totalTasksCompleted,
            freeSpeakingLevel = response.averageLevel ?: "A1",
            freeSpeakingNativeness = response.nativeness ?: 0f,
            freeSpeakingTask = createFreeSpeakingTask(response.task, response.taskTranslation),
            freeSpeakingTotalTasks = response.totalTasks,
            freeSpeakingWordsSpoken = response.wordsSpoken ?: 0,
            messages = listOf(partnerMessage),
            nextPhrase = NextPhraseItem.createFreeSpeakingNextPhrase(freeSpeakingConfig.maxRecordingDurationMs),
        )
    }

    fun getCachedFreeSpeakingHint(request: FreeSpeakingHintRequest): String? =
        freeSpeakingHints[request]

    suspend fun cacheFreeSpeakingHint(request: FreeSpeakingHintRequest) {
        val response = chatPracticeNetworking.freeSpeakingHint(request, isUserGenerated) as? StringResponse
        val result = response?.result
        if (!result.isNullOrEmpty()) {
            freeSpeakingHints[request] = result
        }
    }

    fun getCachedFreeSpeakingTranslation(text: String): String? =
        freeSpeakingTranslations[text]

    suspend fun cacheFreeSpeakingTranslation(text: String) {
        val response = chatPracticeNetworking.freeSpeakingTranslate(
            FreeSpeakingTranslateRequest(text),
        ) as? StringResponse
        val result = response?.result
        if (!result.isNullOrEmpty()) {
            freeSpeakingTranslations[text] = result
        }
    }

    suspend fun getTtsAudioFile(text: String): File? =
        textToSpeechService.getAudioFile(text, freeSpeakingPartnerVoice)

    private suspend fun precacheUsersMediaData(urls: List<String>) {
        for (url in urls) {
            if (url.isBlank() || proxy.isCached(url)) continue
            coroutineScope {
                launch(Dispatchers.IO) {
                    proxy.cacheUrlAsync(url)
                }
            }
        }
    }

    private fun createPartnerMessageFromPhrase(phrase: ChatPhrase): ChatMessageItem {
        val message = ChatMessageItem(
            id = phrase.id,
            phraseId = phrase.pronunciation.id,
            isUserPhrase = false,
            chatDifficulty = chatDifficulty,
            contentType = ChatPhraseContentType.parse(phrase.contentType),
            showFavorites = isLolaSpeakApp,
            partnerMessageTheme = partnerMessageTheme,
            translationsEnabled = translationsEnabled,
            showAudioOnly = showAudioOnly,
        )
        setPartnerMessageFields(message, phrase)
        return message
    }

    private fun createUserMessageFromPhrase(phrase: ChatPhrase): ChatMessageItem {
        val progress = phrase.progress ?: error("User phrase progress is required")
        return ChatMessageItem(
            id = phrase.id,
            phraseId = phrase.pronunciation.id,
            isUserPhrase = true,
            chatDifficulty = chatDifficulty,
            videoSource = proxyUrlOrEmpty(progress.videoSource),
            audioSource = proxyUrlOrEmpty(progress.audioSource),
            coverImage = progress.preview.orEmpty(),
            text = progress.recognizedText.orEmpty(),
            guidedSpeakingHintText = phrase.content.textSource.orEmpty(),
            translation = if (translationsEnabled) phrase.content.textLocalized.orEmpty() else "",
            translationsEnabled = translationsEnabled,
            grammarResult = grammarFromProgress(progress),
            contentType = ChatPhraseContentType.parse(phrase.contentType),
            quality = progress.quality,
            showFavorites = isLolaSpeakApp,
            partnerMessageTheme = partnerMessageTheme,
            showAudioOnly = showAudioOnly,
        )
    }

    private fun freeSpeakingMessageToItem(message: FreeSpeakingChatMessage): ChatMessageItem {
        val grammar = GrammarResult(
            similarity = message.similarity ?: 0f,
            correctedSentence = message.correctedText.orEmpty(),
            inserts = message.inserts.orEmpty(),
            deletions = message.deletions.orEmpty(),
            replaces = message.replaces.orEmpty(),
            equals = message.equals.orEmpty(),
            recognizedSentenceList = message.recognizedSentenceList.orEmpty(),
            improvedSentenceList = message.improvedSentenceList.orEmpty(),
            nativeness = message.nativeness,
            goalCompleted = null,
        )
        return ChatMessageItem(
            id = message.id,
            phraseId = 0,
            isUserPhrase = message.isUserPhrase,
            chatDifficulty = chatDifficulty,
            audioSource = proxyUrlOrEmpty(message.audio),
            videoSource = proxyUrlOrEmpty(message.video),
            coverImage = message.preview.orEmpty(),
            text = message.message,
            translationsEnabled = translationsEnabled,
            grammarResult = if (message.isUserPhrase) grammar else null,
            contentType = ChatPhraseContentType.FREE_SPEAKING,
            quality = message.quality ?: 0f,
            showFavorites = isLolaSpeakApp,
            partnerMessageTheme = partnerMessageTheme,
            freeSpeakingPartnerImage = freeSpeakingPartnerImage,
            showAudioOnly = showAudioOnly,
        )
    }

    private fun setPartnerMessageFields(message: ChatMessageItem, phrase: ChatPhrase) {
        when (message.contentType) {
            ChatPhraseContentType.WATCH_VIDEO -> {
                message.watchVideoId = phrase.content.id ?: 0
                message.watchVideoDuration = phrase.content.duration ?: 0f
                message.text = phrase.content.name.orEmpty()
                message.coverImage = phrase.content.preview.orEmpty()
            }
            ChatPhraseContentType.PICTURE -> {
                message.coverImage = phrase.content.fileSource.orEmpty()
            }
            ChatPhraseContentType.VIDEO_LOOP -> {
                message.coverImage = phrase.content.coverSource.orEmpty()
                message.videoSource = phrase.content.fileSource
                    ?.takeIf { it.isNotBlank() }
                    ?.let { proxy.getProxyUrl(it) }
                    .orEmpty()
            }
            else -> {
                message.text = phrase.content.textSource.orEmpty()
                message.translation = if (translationsEnabled) {
                    phrase.content.textLocalized.orEmpty()
                } else {
                    ""
                }
                message.audioSource = phrase.content.audioSource
                    ?.takeIf { it.isNotBlank() }
                    ?.let { proxy.getProxyUrl(it) }
                    .orEmpty()
                message.videoSource = phrase.content.fileSource
                    ?.takeIf { it.isNotBlank() }
                    ?.let { proxy.getProxyUrl(it) }
                    .orEmpty()
                message.alignedTextItems = phrase.content.alignedText.orEmpty()
                message.coverImage = phrase.content.coverSource.orEmpty()
            }
        }
    }

    private fun mediaUrlsFromProgress(progress: ChatPhraseProgress?): List<String> {
        if (progress == null) return emptyList()
        return listOfNotNull(progress.audioSource, progress.videoSource, progress.preview)
            .filter { it.isNotBlank() }
    }

    private fun proxyUrlOrEmpty(source: String?): String {
        if (source.isNullOrBlank()) return ""
        return proxy.getProxyUrl(source)
    }

    private fun createFreeSpeakingTask(task: String?, taskTranslation: String?): FreeSpeakingTask {
        val taskValue = task ?: ""
        val translationValue = taskTranslation ?: ""
        val translationParam = if (translationsEnabled) translationValue else taskValue
        return FreeSpeakingTask(taskValue, translationParam)
    }

    private fun grammarFromProgress(progress: ChatPhraseProgress): GrammarResult {
        return GrammarResult(
            similarity = progress.guidedSpeakingSimilarity ?: 0f,
            correctedSentence = progress.guidedSpeakingCorrectedText.orEmpty(),
            inserts = progress.guidedSpeakingInserts.orEmpty(),
            deletions = progress.guidedSpeakingDeletions.orEmpty(),
            replaces = progress.guidedSpeakingReplaces.orEmpty(),
            equals = progress.guidedSpeakingEquals.orEmpty(),
            recognizedSentenceList = progress.guidedSpeakingRecognizedSentenceList.orEmpty(),
            improvedSentenceList = progress.guidedSpeakingImprovedSentenceList.orEmpty(),
            nativeness = null,
            goalCompleted = null,
        )
    }

    private companion object {
        private const val FREE_SPEAKING_PARTNER_NAME = "Free Speaking"
        private val freeSpeakingHints = linkedMapOf<FreeSpeakingHintRequest, String>()
        private val freeSpeakingTranslations = linkedMapOf<String, String>()
    }
}
