package com.lolaspeak.lolaspeak.modules.speak.interactor

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.custompractice.model.AiContentDisplayData
import com.lolaspeak.lolaspeak.modules.custompractice.model.AiContentType
import com.lolaspeak.lolaspeak.modules.custompractice.model.AiTabLayoutItemType
import com.lolaspeak.lolaspeak.modules.custompractice.model.SearchPromptItem
import com.lolaspeak.lolaspeak.modules.custompractice.networking.CustomPracticeNetworkingInput
import com.lolaspeak.lolaspeak.modules.leaderboard.model.LeaderboardZone
import com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworkingInput
import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultData
import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultLeague
import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultUser
import com.lolaspeak.lolaspeak.modules.profile.networking.ProfileNetworkingInput
import com.lolaspeak.lolaspeak.modules.readingchats.networking.ReadingChatsNetworkingInput
import com.lolaspeak.lolaspeak.modules.speak.model.SpeakListItem
import com.lolaspeak.lolaspeak.modules.speak.model.SpeakPracticeType
import com.lolaspeak.lolaspeak.modules.speak.networking.SpeakNetworkingInput
import com.lolaspeak.lolaspeak.modules.speak.presenter.SpeakPresenterInput
import com.lolaspeak.lolaspeak.modules.studybuddy.networking.StudyBuddyNetworkingInput
import com.lolaspeak.lolaspeak.networking.model.languages.SupportedLanguagesResponse
import com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardResultData as NetworkLeaderboardResultData
import com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardResultResponse
import com.lolaspeak.lolaspeak.networking.model.speak.SpeakResponse
import com.lolaspeak.lolaspeak.networking.model.speak.aicontent.AiContentSearchPromptsResponse
import com.lolaspeak.lolaspeak.networking.model.speak.aicontent.GeneratedAiContentResponse
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import com.lolaspeak.lolaspeak.services.leaderboard.LeaderboardMyXpServiceInput
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import com.lolaspeak.lolaspeak.services.user.User
import com.lolaspeak.lolaspeak.services.user.UserInput
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.async
import kotlinx.coroutines.joinAll
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class SpeakInteractor(
    private val presenter: SpeakPresenterInput,
    private val mixpanelAnalytics: MixpanelAnalyticsInput,
    private val speakNetworking: SpeakNetworkingInput,
    private val customPracticeNetworking: CustomPracticeNetworkingInput,
    private val profileNetworking: ProfileNetworkingInput,
    private val readingChatsNetworking: ReadingChatsNetworkingInput,
    private val studyBuddyNetworking: StudyBuddyNetworkingInput,
    private val leaderboardNetworking: LeaderboardNetworkingInput,
    private val leaderboardMyXpService: LeaderboardMyXpServiceInput,
    private val localStorage: LocalStorageInput,
) : SpeakInteractorInput, CoroutineScope by MainScope() {

    private val user: UserInput = User()
    private var initializationJob: Job? = null
    private var isInitialized = false
    private var lastGeneratedAiContentType: AiContentType = AiContentType.UNKNOWN
    private var selectedTabItem: AiTabLayoutItemType = AiTabLayoutItemType.AI_CHAT
    private var lastGeneratedAiContent: com.lolaspeak.lolaspeak.networking.model.speak.aicontent.GeneratedAiContent? = null
    private var lastGeneratedAiContentAvailable = false
    private var generationLimitExceeded = false
    private var searchPromptsData: List<String> = emptyList()
    private var studyBuddyLanguages: SupportedLanguagesResponse? = null
    private var studyBuddyIsAvailable = false

    override fun onResume() {
        mixpanelAnalytics.SPEAK_VIEW()
        if (!isInitialized) {
            presenter.presentLoaderState(true)
        }
        initializationJob?.cancel()
        initializationJob = launch(Dispatchers.IO) {
            val updateSpeakDataJob = async { updateSpeakData() }
            val updateHeaderDataJob = async { updateHeaderData() }
            val updateStudyBuddyDataJob = async { updateStudyBuddyData() }
            joinAll(updateSpeakDataJob, updateHeaderDataJob, updateStudyBuddyDataJob)
            withContext(Dispatchers.Main) {
                presenter.presentLoaderState(false)
                checkFirstLoadTooltip()
                isInitialized = true
            }
        }
        checkXpChange()
        checkNewAchievements()
    }

    private fun checkFirstLoadTooltip() {
        if (localStorage.getSpeakGenerateCustomPracticeTooltipShown(user.id)) {
            return
        }
        localStorage.setSpeakGenerateCustomPracticeTooltipShown(user.id, true)
        presenter.presentGenerateCustomPracticeTooltip()
    }

    private suspend fun updateHeaderData(trackSearchResult: Boolean = false) {
        val lastGeneratedAiContentDeferred = async {
            customPracticeNetworking.getLastGeneratedAiContent() as? GeneratedAiContentResponse
        }
        val searchPromptsDeferred = async {
            customPracticeNetworking.getAiContentSearchPrompts() as? AiContentSearchPromptsResponse
        }
        val lastGeneratedAiContentData = lastGeneratedAiContentDeferred.await()
        searchPromptsData = searchPromptsDeferred.await()?.data ?: emptyList()
        if (lastGeneratedAiContentData != null) {
            lastGeneratedAiContentType = AiContentType.parse(lastGeneratedAiContentData.contentType)
            lastGeneratedAiContent = lastGeneratedAiContentData.content
            lastGeneratedAiContentAvailable = lastGeneratedAiContentData.available
            generationLimitExceeded = lastGeneratedAiContentData.exceededLimit
        }
        withContext(Dispatchers.Main) {
            presenter.presentSkeletonVisibility(false)
            presenter.presentHeaderPromptItems(getSearchPromptItems(withContentItem = true))
            presenter.presentHeaderPromptsVisibility(
                searchPromptsData.isNotEmpty() || lastGeneratedAiContent != null,
            )
            val displayData = buildAiContentDisplayData()
            if (displayData != null) {
                presenter.presentGeneratedAiContentData(displayData, lastGeneratedAiContentAvailable)
                presenter.presentGeneratedAiContentVisibility(true, !isInitialized)
                selectedTabItem = AiTabLayoutItemType.fromAiContentType(lastGeneratedAiContentType)
                presenter.presentAiContentTypeIcon(selectedTabItem)
            } else {
                presenter.presentGeneratedAiContentVisibility(false, false)
            }
            lastGeneratedAiContent?.title?.let { presenter.presentHeaderSearchText(it) }
            presenter.presentSearchHistoryButton(true)
            if (trackSearchResult && displayData != null && displayData.completed > 0) {
                mixpanelAnalytics.SPEAK_SEARCH_RETURN_RESULT(
                    displayData.title,
                    lastGeneratedAiContentType.typeForAnalytics,
                )
            }
        }
    }

    private fun getSearchPromptItems(withContentItem: Boolean): List<SearchPromptItem> {
        if (lastGeneratedAiContent != null && withContentItem) {
            val displayData = buildAiContentDisplayData() ?: EMPTY_CONTENT_DISPLAY
            val contentItem = SearchPromptItem(
                contentDisplayData = displayData,
                isContentItem = true,
                promptText = "",
            )
            val promptItems = searchPromptsData.map { prompt ->
                SearchPromptItem(
                    contentDisplayData = EMPTY_CONTENT_DISPLAY,
                    isContentItem = false,
                    promptText = prompt,
                )
            }
            return listOf(contentItem) + promptItems
        }
        return searchPromptsData.map { prompt ->
            SearchPromptItem(
                contentDisplayData = EMPTY_CONTENT_DISPLAY,
                isContentItem = false,
                promptText = prompt,
            )
        }
    }

    private suspend fun updateSpeakData() {
        val speakData = speakNetworking.getSpeakData() as? SpeakResponse ?: return
        val freeSpeakingAvailable = speakData.freeSpeaking.available
        val freeSpeakingItems = speakData.freeSpeaking.data.mapIndexed { index, item ->
            SpeakListItem(
                available = freeSpeakingAvailable,
                completed = item.progress.completed,
                completedCount = item.progress.goalsPassed,
                coverImage = item.image.orEmpty(),
                hasLoscar = false,
                id = item.id,
                level = "",
                position = index,
                subtitle = "",
                title = item.description.orEmpty(),
                titleImage = "",
                totalCount = item.goalsCount,
                type = SpeakPracticeType.FREE_SPEAKING,
            )
        }
        val readingChatItems = speakData.chats.mapIndexed { index, chat ->
            SpeakListItem(
                available = chat.available,
                completed = chat.completed,
                completedCount = 0,
                coverImage = chat.cover.orEmpty(),
                hasLoscar = false,
                id = chat.id,
                level = chat.level.orEmpty(),
                position = index,
                subtitle = chat.title.orEmpty(),
                title = chat.partner.name.orEmpty(),
                titleImage = "",
                totalCount = 0,
                type = SpeakPracticeType.READING_CHATS,
            )
        }
        val courseItems = speakData.courses.mapIndexed { index, course ->
            SpeakListItem(
                available = course.available,
                completed = course.completed,
                completedCount = course.completedEpisodesCount,
                coverImage = course.coverImage.orEmpty(),
                hasLoscar = course.hasLoscar,
                id = course.id,
                level = "",
                position = index,
                subtitle = "",
                title = "",
                titleImage = course.titleImage.orEmpty(),
                totalCount = course.episodesCount,
                type = SpeakPracticeType.EXPERIENCES,
            )
        }
        val pronunciationItems = speakData.pronunciation.mapIndexed { index, pack ->
            SpeakListItem(
                available = pack.available,
                completed = pack.completed,
                completedCount = pack.completedPhrasesCount,
                coverImage = pack.cover.orEmpty(),
                hasLoscar = false,
                id = pack.id,
                level = pack.level.orEmpty(),
                position = index,
                subtitle = pack.description.orEmpty(),
                title = pack.title.orEmpty(),
                titleImage = "",
                totalCount = pack.phrasesCount,
                type = SpeakPracticeType.PRONUNCIATION,
            )
        }
        withContext(Dispatchers.Main) {
            if (!isInitialized) {
                val sections = speakData.position.mapNotNull { SpeakPracticeType.parse(it) }
                presenter.presentSectionsOrder(sections)
            }
            presenter.presentFreeSpeakingItems(freeSpeakingItems)
            presenter.presentReadingChatItems(readingChatItems)
            presenter.presentCourseItems(courseItems)
            presenter.presentPronunciationItems(pronunciationItems)
        }
    }

    override fun requestPreviewImages() {
        launch(Dispatchers.IO) {
            val imagesToPreload = mutableListOf<String>()
            val readingChatsResponse = readingChatsNetworking.getReadingChats() as? com.lolaspeak.lolaspeak.networking.model.speak.ReadingChatsResponse
            if (readingChatsResponse != null && readingChatsResponse.data.isNotEmpty()) {
                val covers = readingChatsResponse.data.mapNotNull { it.cover }
                val previewFrames = readingChatsResponse.data
                    .flatMap { it.chats }
                    .mapNotNull { it.previewFirstFrame }
                imagesToPreload.addAll(covers + previewFrames)
            }
            if (imagesToPreload.isNotEmpty()) {
                withContext(Dispatchers.Main) {
                    presenter.preloadPreviewImages(imagesToPreload)
                }
            }
        }
    }

    private fun checkXpChange() {
        launch(Dispatchers.IO) {
            leaderboardMyXpService.checkXpChange()
        }
    }

    private fun checkNewAchievements() {
        launch(Dispatchers.IO) {
            val achievementsProgressDeferred = async { profileNetworking.getAchievementsProgress() }
            val leaderboardResultDeferred = async { leaderboardNetworking.checkLeaderboardResult() }
            val achievementsProgress = achievementsProgressDeferred.await() ?: return@launch
            val leaderboardResult = leaderboardResultDeferred.await() as? LeaderboardResultResponse
            val earnedAwards = achievementsProgress.completed.map { AchievementItem(it) }
            withContext(Dispatchers.Main) {
                achievementsProgress.currentStreak?.let { presenter.presentStreakDayCompleted(it) }
                for (achievementItem in earnedAwards) {
                    presenter.presentAchievement(achievementItem)
                    mixpanelAnalytics.ACHIEVEMENTS_VIEW_ACHIEVEMENT(
                        Source.SPEAK,
                        achievementItem.kind,
                        achievementItem.level,
                    )
                }
            }
            val resultData = leaderboardResult?.data ?: return@launch
            withContext(Dispatchers.Main) {
                presenter.presentLeaderboardResult(resultData.toPresentationModel())
            }
        }
    }

    override fun requestCourse(item: SpeakListItem) {
        presenter.presentCourse(item.id)
    }

    override fun requestFreeSpeaking(item: SpeakListItem) {
        if (item.available) {
            presenter.presentChatPractice(
                item.id,
                localStorage.selectedChatDifficulty.toString(),
                true,
                false,
            )
        } else {
            presenter.presentPaywall(Source.SPEAK)
        }
    }

    override fun requestReadingChat(item: SpeakListItem) {
        if (item.available) {
            presenter.presentChatPractice(item.id, item.level, false, false)
        } else {
            presenter.presentPaywall(Source.SPEAK)
        }
    }

    override fun requestPhrasePack(item: SpeakListItem) {
        if (item.available) {
            presenter.presentPhrasePack(item.id, false)
        } else {
            presenter.presentPaywall(Source.SPEAK)
        }
    }

    override fun requestProfile() {
        presenter.presentProfile()
    }

    override fun requestCourseList() {
        presenter.presentCourseList()
    }

    override fun requestPhrasePackList() {
        presenter.presentPhrasePackList()
    }

    override fun requestFreeSpeakingList() {
        presenter.presentFreeSpeakingList()
    }

    override fun requestReadingChats() {
        presenter.presentReadingChats()
    }

    override fun requestLastGeneratedAiContent() {
        if (!lastGeneratedAiContentAvailable) {
            presenter.presentPaywall(Source.SPEAK)
            return
        }
        mixpanelAnalytics.SPEAK_SEARCH_START_PRACTICE(lastGeneratedAiContentType.typeForAnalytics)
        when (lastGeneratedAiContentType) {
            AiContentType.AI_CHAT -> {
                val aiChatItem = lastGeneratedAiContent?.aiChatItem ?: return
                presenter.presentChatPractice(
                    aiChatItem.id,
                    localStorage.selectedChatDifficulty.toString(),
                    true,
                    true,
                )
            }
            AiContentType.PHRASES -> {
                val item = lastGeneratedAiContent?.aiPronunciationItem ?: return
                presenter.presentPhrasePack(item.id, true)
            }
            AiContentType.GRAMMAR_EXERCISE -> {
                val item = lastGeneratedAiContent?.aiGrammarExerciseItem ?: return
                presenter.presentGrammarExercise(item.id)
            }
            AiContentType.GRAMMAR_SPEAKING -> {
                val item = lastGeneratedAiContent?.aiGrammarSpeakingItem ?: return
                presenter.presentGrammarSpeaking(item.id)
            }
            AiContentType.WORDS -> {
                val item = lastGeneratedAiContent?.aiWordsItem ?: return
                if (item.started && item.ids != null) {
                    presenter.presentWordsPractice(item.ids.map { it.toInt() })
                } else {
                    presenter.presentWordsToLearn(item.id)
                }
            }
            AiContentType.UNKNOWN -> Unit
        }
    }

    override fun requestSelectedWordsPractice(wordsToLearnList: List<Int>) {
        if (wordsToLearnList.isEmpty()) return
        presenter.presentWordsPractice(wordsToLearnList)
    }

    override fun requestGrammarNextPractice(nextPractice: com.lolaspeak.lolaspeak.networking.model.grammar.GrammarNextPractice) {
        presenter.presentGrammarSpeaking(nextPractice.id)
    }

    override fun onPromptItemClickedFromHeader(item: SearchPromptItem) {
        if (item.isContentItem) {
            presenter.presentHeaderPromptItems(getSearchPromptItems(withContentItem = false))
            presenter.presentGeneratedAiContentVisibility(true, true)
        } else if (generationLimitExceeded) {
            presenter.presentLimitExceededMessage()
        } else {
            mixpanelAnalytics.SPEAK_SEARCH_PRESS_SUGGESTION(item.promptText)
            presenter.presentSearchHistory(item.promptText, selectedTabItem.tabPosition)
        }
    }

    private suspend fun updateStudyBuddyData() {
        studyBuddyLanguages = studyBuddyNetworking.getStudyBuddyLanguages() as? SupportedLanguagesResponse
        val availability = studyBuddyNetworking.getStudyBuddyIsAvailable()
            as? com.lolaspeak.lolaspeak.networking.model.studybuddy.StudyBuddyIsAvailableResponse
        studyBuddyIsAvailable = availability?.available ?: false
    }

    override fun requestStudyBuddy() {
        val languages = studyBuddyLanguages?.data.orEmpty()
        if (languages.any {
                it.iso == localStorage.currentLanguage || it.iso == localStorage.secondLanguage
            }
        ) {
            openStudyBuddy()
        } else {
            presenter.presentLanguagesForStudyBuddy()
        }
    }

    override fun onStudyBuddyLanguageSelected() {
        val languages = studyBuddyLanguages?.data.orEmpty()
        if (languages.any {
                it.iso == localStorage.currentLanguage || it.iso == localStorage.secondLanguage
            }
        ) {
            openStudyBuddy()
        }
    }

    private fun openStudyBuddy() {
        if (studyBuddyIsAvailable) {
            presenter.presentStudyBuddy()
        } else {
            presenter.presentPaywall(Source.BUDDY)
        }
    }

    override fun requestSearchHistory() {
        presenter.presentSearchHistory("", selectedTabItem.tabPosition)
    }

    override fun requestPaywallFromBadge() {
        presenter.presentPaywall(Source.PAYWALL_BADGE)
    }

    override fun requestGiftPurchaseScreen() {
        presenter.presentGiftPurchaseScreen()
    }

    private fun buildAiContentDisplayData(): AiContentDisplayData? {
        val content = lastGeneratedAiContent ?: return null
        return when (lastGeneratedAiContentType) {
            AiContentType.AI_CHAT -> {
                val item = content.aiChatItem ?: return null
                AiContentDisplayData(
                    completed = item.progress?.goalsPassed ?: 0,
                    image = item.image.orEmpty(),
                    started = item.progress != null,
                    title = content.title,
                    total = item.goalsCount,
                    type = lastGeneratedAiContentType,
                )
            }
            AiContentType.PHRASES -> {
                val item = content.aiPronunciationItem ?: return null
                AiContentDisplayData(
                    completed = item.progress?.completed ?: 0,
                    image = "",
                    started = item.started,
                    title = content.title,
                    total = item.progress?.total ?: 0,
                    type = lastGeneratedAiContentType,
                )
            }
            AiContentType.GRAMMAR_EXERCISE -> {
                val item = content.aiGrammarExerciseItem ?: return null
                AiContentDisplayData(
                    completed = if (item.started) item.progress?.completed ?: 0 else 0,
                    image = "",
                    started = item.started,
                    title = content.title,
                    total = item.progress?.total ?: 1,
                    type = lastGeneratedAiContentType,
                )
            }
            AiContentType.GRAMMAR_SPEAKING -> {
                val item = content.aiGrammarSpeakingItem ?: return null
                AiContentDisplayData(
                    completed = item.progress?.completed ?: 0,
                    image = "",
                    started = item.started,
                    title = content.title,
                    total = item.progress?.total ?: 0,
                    type = lastGeneratedAiContentType,
                )
            }
            AiContentType.WORDS -> {
                val item = content.aiWordsItem ?: return null
                AiContentDisplayData(
                    completed = if (item.started) item.progress?.completed ?: 0 else 0,
                    image = "",
                    started = item.started,
                    title = content.title,
                    total = item.progress?.total ?: 1,
                    type = lastGeneratedAiContentType,
                )
            }
            AiContentType.UNKNOWN -> null
        }
    }

    private companion object {
        val EMPTY_CONTENT_DISPLAY = AiContentDisplayData(
            completed = 0,
            image = "",
            started = false,
            title = "",
            total = 0,
            type = AiContentType.UNKNOWN,
        )
    }
}

private fun NetworkLeaderboardResultData.toPresentationModel(): LeaderboardResultData {
    return LeaderboardResultData(
        lowerLeague = LeaderboardResultLeague(lowerLeague.image.orEmpty(), lowerLeague.name.orEmpty()),
        newLeague = LeaderboardResultLeague(newLeague.image.orEmpty(), newLeague.name.orEmpty()),
        position = position,
        upperLeague = LeaderboardResultLeague(upperLeague.image.orEmpty(), upperLeague.name.orEmpty()),
        user = LeaderboardResultUser(user.avatar.orEmpty(), user.username.orEmpty()),
        zone = LeaderboardZone.parse(zone),
    )
}
