package com.lolaspeak.lolaspeak.networking

import com.google.firebase.analytics.FirebaseAnalytics
import com.lolaspeak.lolaspeak.networking.model.achievements.AchievementsProgressData
import com.lolaspeak.lolaspeak.networking.model.activitytime.ActivityTimeResponseData
import com.lolaspeak.lolaspeak.networking.model.cancelsubscription.CancelSubscriptionFeedbackData
import com.lolaspeak.lolaspeak.networking.model.cancelsubscription.SubscriptionCancellationState
import com.lolaspeak.lolaspeak.networking.model.challenges.ChallengeDetailsResponse
import com.lolaspeak.lolaspeak.networking.model.challenges.ChallengeListResponse
import com.lolaspeak.lolaspeak.networking.model.chatpractice.ChatDetails
import com.lolaspeak.lolaspeak.networking.model.chatpractice.ChatPhraseProgressResponse
import com.lolaspeak.lolaspeak.networking.model.chatpractice.FreeSpeakingChatDetails
import com.lolaspeak.lolaspeak.networking.model.chatpractice.FreeSpeakingHintRequest
import com.lolaspeak.lolaspeak.networking.model.chatpractice.FreeSpeakingProgressResponse
import com.lolaspeak.lolaspeak.networking.model.chatpractice.FreeSpeakingTranslateRequest
import com.lolaspeak.lolaspeak.networking.model.common.OkResponse
import com.lolaspeak.lolaspeak.networking.model.common.StringResponse
import com.lolaspeak.lolaspeak.networking.model.episodeinfo.EpisodeInfoData
import com.lolaspeak.lolaspeak.networking.model.episodeinfo.FullEpisodeInfoData
import com.lolaspeak.lolaspeak.networking.model.episodes.CourseData
import com.lolaspeak.lolaspeak.networking.model.episodetips.TipsData
import com.lolaspeak.lolaspeak.networking.model.familyplan.FamilyPlanAccountRequest
import com.lolaspeak.lolaspeak.networking.model.familyplan.FamilyPlanDataResponse
import com.lolaspeak.lolaspeak.networking.model.faq.FaqResponse
import com.lolaspeak.lolaspeak.networking.model.favorites.AddWordToCollectionRequest
import com.lolaspeak.lolaspeak.networking.model.favorites.SentenceToWordsRequest
import com.lolaspeak.lolaspeak.networking.model.favorites.SentenceToWordsResponse
import com.lolaspeak.lolaspeak.networking.model.feedbacks.ChatFeedbackRequestData
import com.lolaspeak.lolaspeak.networking.model.feedbacks.CourseFeedbackRequestData
import com.lolaspeak.lolaspeak.networking.model.feedbacks.EpisodeFeedbackRequestData
import com.lolaspeak.lolaspeak.networking.model.feedbacks.JourneyItemFeedbackRequestData
import com.lolaspeak.lolaspeak.networking.model.feedbacks.NewJourneyItemFeedbackRequestData
import com.lolaspeak.lolaspeak.networking.model.feedbacks.UniversalFeedbackRequestData
import com.lolaspeak.lolaspeak.networking.model.feedbacks.UnspeakableItemFeedbackRequestData
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.AgeRequest
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.FirstLaunchResponse
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.GrammarTestDataResponse
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.HowDidYouFindAndAgeResponse
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.HowDidYouFindRequest
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.HowsRequest
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.HowsResponse
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.LexicalTestDataResponse
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.NotificationRequest
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.PracticeGoalRequest
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.StruggleResponse
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.StrugglesRequest
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.TopicsRequest
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.UsernameRequest
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.UsersLevelRequest
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.WhysRequest
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.WhysResponse
import com.lolaspeak.lolaspeak.networking.model.gift.GiftCodeActivationResponse
import com.lolaspeak.lolaspeak.networking.model.gift.GiftCodeGenerationParams
import com.lolaspeak.lolaspeak.networking.model.gift.GiftCodeGenerationResponse
import com.lolaspeak.lolaspeak.networking.model.gift.GiftPromoListResponse
import com.lolaspeak.lolaspeak.networking.model.gift.GiftPurchaseListResponse
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarHistoryRequest
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarProgramResponse
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingCompareRequest
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingCompareResponse
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingProgressRequest
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingProgressResponse
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingResponse
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarTheoryResponse
import com.lolaspeak.lolaspeak.networking.model.inbox.InboxResponseData
import com.lolaspeak.lolaspeak.networking.model.issues.IssueRequestData
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyFlowVersionResponse
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyItemProgressRequest
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyResponse
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyUpdates
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest
import com.lolaspeak.lolaspeak.networking.model.journey_v4.JourneyItemTypeData
import com.lolaspeak.lolaspeak.networking.model.journey_v4.JourneyItemTypesResponse
import com.lolaspeak.lolaspeak.networking.model.journey_v4.JourneyResponseV4
import com.lolaspeak.lolaspeak.networking.model.journey_v4.JourneySaveItemTypesRequest
import com.lolaspeak.lolaspeak.networking.model.journey_v4.JourneySectionsResponse
import com.lolaspeak.lolaspeak.networking.model.languages.LanguageRequest
import com.lolaspeak.lolaspeak.networking.model.languages.SecondLanguageRequest
import com.lolaspeak.lolaspeak.networking.model.languages.SelectedLanguagesResponse
import com.lolaspeak.lolaspeak.networking.model.languages.SupportedLanguagesResponse
import com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardAvatarRequest
import com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardAvatarResponse
import com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardMyXpResponse
import com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardResponse
import com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardResultResponse
import com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardUsernameRequest
import com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardUsernameResponse
import com.lolaspeak.lolaspeak.networking.model.main.HealthCheckResponse
import com.lolaspeak.lolaspeak.networking.model.notifications.FcmTokenData
import com.lolaspeak.lolaspeak.networking.model.notifications.NotificationInfo
import com.lolaspeak.lolaspeak.networking.model.practice.EpisodeData
import com.lolaspeak.lolaspeak.networking.model.practice.EpisodeProgressRequest
import com.lolaspeak.lolaspeak.networking.model.progress.CourseCompletedInfo
import com.lolaspeak.lolaspeak.networking.model.progress.EpisodesCompletedCountData
import com.lolaspeak.lolaspeak.networking.model.progress.ProgressData
import com.lolaspeak.lolaspeak.networking.model.pronunciation.PhrasesPackSource
import com.lolaspeak.lolaspeak.networking.model.pronunciation.PronunciationPhrasesData
import com.lolaspeak.lolaspeak.networking.model.pronunciation.PronunciationProgressRequestData
import com.lolaspeak.lolaspeak.networking.model.purchases.PersonalOffersData
import com.lolaspeak.lolaspeak.networking.model.purchases.SubscriptionInfoData
import com.lolaspeak.lolaspeak.networking.model.recent.RecentData
import com.lolaspeak.lolaspeak.networking.model.speak.CoursesResponse
import com.lolaspeak.lolaspeak.networking.model.speak.FreeSpeakingByTopicsResponse
import com.lolaspeak.lolaspeak.networking.model.speak.FreeSpeakingCategoryTopicsResponse
import com.lolaspeak.lolaspeak.networking.model.speak.FreeSpeakingProgramResponse
import com.lolaspeak.lolaspeak.networking.model.speak.PhrasePacksResponse
import com.lolaspeak.lolaspeak.networking.model.speak.ReadingChatsResponse
import com.lolaspeak.lolaspeak.networking.model.speak.SpeakResponse
import com.lolaspeak.lolaspeak.networking.model.speak.aicontent.AiContentGenerateRequest
import com.lolaspeak.lolaspeak.networking.model.speak.aicontent.AiContentGenerateResponse
import com.lolaspeak.lolaspeak.networking.model.speak.aicontent.AiContentSearchPromptsResponse
import com.lolaspeak.lolaspeak.networking.model.speak.aicontent.AiGenerateGrammarSpeakingResponse
import com.lolaspeak.lolaspeak.networking.model.speak.aicontent.AiSearchHistoryResponse
import com.lolaspeak.lolaspeak.networking.model.speak.aicontent.GeneratedAiChatListResponse
import com.lolaspeak.lolaspeak.networking.model.speak.aicontent.GeneratedAiContentResponse
import com.lolaspeak.lolaspeak.networking.model.studybuddy.StudyBuddyDataResponse
import com.lolaspeak.lolaspeak.networking.model.studybuddy.StudyBuddyIsAvailableResponse
import com.lolaspeak.lolaspeak.networking.model.studybuddy.StudyBuddyPhraseStatisticsRequest
import com.lolaspeak.lolaspeak.networking.model.studybuddy.StudyBuddyVoiceOversResponse
import com.lolaspeak.lolaspeak.networking.model.tips.TipsProgressRequestData
import com.lolaspeak.lolaspeak.networking.model.users.UsersEmailRequestData
import com.lolaspeak.lolaspeak.networking.model.users.UsersLevelResponse
import com.lolaspeak.lolaspeak.networking.model.watchpacks.WatchPackData
import com.lolaspeak.lolaspeak.networking.model.watchpacks.WatchPacksData
import com.lolaspeak.lolaspeak.networking.model.watchvideo.WatchVideoProgressRequestData
import com.lolaspeak.lolaspeak.networking.model.words.main.DailyWordsCountRequest
import com.lolaspeak.lolaspeak.networking.model.words.main.WordsCollectionsDataResponse
import com.lolaspeak.lolaspeak.networking.model.words.main.WordsDataResponse
import com.lolaspeak.lolaspeak.networking.model.words.main.WordsUpdateDataResponse
import com.lolaspeak.lolaspeak.networking.model.words.main.WordsUserPackDataRequest
import com.lolaspeak.lolaspeak.networking.model.words.main.WordsUserPackDataResponse
import com.lolaspeak.lolaspeak.networking.model.words.packs.WordsBuiltInPackResponse
import com.lolaspeak.lolaspeak.networking.model.words.packs.WordsCompletedPackResponse
import com.lolaspeak.lolaspeak.networking.model.words.packs.WordsInProgressPackResponse
import com.lolaspeak.lolaspeak.networking.model.words.packs.WordsUserPackResponse
import com.lolaspeak.lolaspeak.networking.model.words.practice.GrammarTopicResultRequest
import com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeDataResponse
import com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeRequest
import com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeResultRequest
import com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeStatisticsRequest
import com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeStatisticsResponse
import com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.DailyWordsWidgetDataResponse
import com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.SelectWordsRequest
import com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.VocabularyTestDataResponse
import com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.VocabularyTestResult
import com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.WordsToLearnDataResponse
import com.lolaspeak.lolaspeak.networking.model.youtubevideo.YoutubeVideoData
import okhttp3.MultipartBody
import okhttp3.RequestBody
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.Multipart
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Part
import retrofit2.http.PartMap
import retrofit2.http.Path
import retrofit2.http.Query

/* JADX INFO: compiled from: NetworkApiService.kt */
/* JADX INFO: loaded from: classes5.dex */
interface NetworkApiService {
    @PUT("/api/v1/promo/activate/{code}")
    suspend fun activateGiftCode(@Path("code") str: String): GiftCodeActivationResponse

    @POST("api/v1/familyplan")
    suspend fun addFamilyPlanAccount(
        @Body familyPlanAccountRequest: FamilyPlanAccountRequest
    ): OkResponse

    @POST("/api/v1/users_unspeakable_category_word/{packId}")
    suspend fun addWordToCollection(
        @Path("packId") packId: Int,
        @Body addWordToCollectionRequest: AddWordToCollectionRequest
    ): OkResponse

    @POST("/api/v1/favorites/{id}")
    suspend fun addWordToFavorites(@Path("id") id: Int): OkResponse?

    @DELETE("/api/v1/personal_offers")
    suspend fun cancelPersonalOffer(): PersonalOffersData

    @GET("/api/v1/course_completed/{courseId}")
    suspend fun checkCourseIsCompleted(@Path("courseId") i: Int): CourseCompletedInfo

    @GET("/api/v1/journeys/updates/{unitId}/{currentItemType}/{currentItemState}")
    suspend fun checkJourneyUpdates(
        @Path("unitId") unitId: Int,
        @Path("currentItemType") type: String,
        @Path("currentItemState") state: String
    ): JourneyUpdates

    @GET("/api/v1/leaderboard/my_xp/notified")
    suspend fun checkLeaderboardResult(): LeaderboardResultResponse

    @POST("/api/v1/create_users_unspeakable_category")
    suspend fun createWordsUserPack(
        @Body wordsUserPackDataRequest: WordsUserPackDataRequest
    ): WordsUserPackDataResponse

    @DELETE("api/v1/users")
    suspend fun deleteAccount(): Unit

    @DELETE("/api/v1/chats/{chatId}/{chatDifficulty}")
    suspend fun deleteChat(
        @Path("chatId") chatId: Int,
        @Path("chatDifficulty") str: String
    ): OkResponse

    @DELETE("/api/v1/delete_users_unspeakable_category/{packId}")
    suspend fun deleteCollection(@Path("packId") i: Int): OkResponse

    @DELETE("api/v1/familyplan/{id}")
    suspend fun deleteFamilyPlanAccount(
        @Path("id") id: Int
    ): OkResponse

    @DELETE("/api/v6/free_speaking/{topic_id}")
    suspend fun deleteFreeSpeakingChat(
        @Path("topic_id") topicId: Int,
        @Query("is_user") isUser: Int
    ): OkResponse

    @DELETE("api/v1/grammar/speaking/{id}")
    suspend fun deleteGrammarSpeaking(@Path("id") id: Int): OkResponse

    @DELETE("/api/v1/users_preferences/second_languages")
    suspend fun deleteSecondLanguage(): OkResponse

    @DELETE("/api/v1/users_unspeakable_category_word/{packId}/{wordId}")
    suspend fun deleteWordFromCollection(
        @Path("packId") i: Int,
        @Path("wordId") i2: Int): OkResponse

    @DELETE("/api/v1/users_unspeakable_fav_word/{wordId}")
    suspend fun deleteWordFromFavorites(
        @Path("wordId") i: Int): OkResponse

    @POST("/api/v1/free_speaking_hint")
    suspend fun freeSpeakingHint(
        @Body freeSpeakingHintRequest: FreeSpeakingHintRequest?,
        @Query("is_user") i: Int): StringResponse

    @POST("/api/v1/free_speaking_translate")
    suspend fun freeSpeakingTranslate(
        @Body freeSpeakingTranslateRequest: FreeSpeakingTranslateRequest?): StringResponse

    @POST("/api/v3/ai_content/chat/generate")
    suspend fun generateAiChat(
        @Body aiContentGenerateRequest: AiContentGenerateRequest?): AiContentGenerateResponse

    @POST("/api/v1/ai_content/grammar/exercises/generate")
    suspend fun generateAiGrammarExercise(
        @Body aiContentGenerateRequest: AiContentGenerateRequest?): AiContentGenerateResponse

    @GET("/api/v1/ai_content/grammar_speaking/generate/{id}")
    suspend fun generateAiGrammarSpeaking(
        @Path("id") i: Int): AiGenerateGrammarSpeakingResponse

    @POST("/api/v1/ai_content/phrase/generate")
    suspend fun generateAiPronunciation(
        @Body aiContentGenerateRequest: AiContentGenerateRequest?): AiContentGenerateResponse

    @POST("/api/v1/ai_content/words/generate")
    suspend fun generateAiWords(
        @Body aiContentGenerateRequest: AiContentGenerateRequest?): AiContentGenerateResponse

    @POST("/api/v1/promo/generate/{purchase_id}")
    suspend fun generateGiftCode(
        @Path("purchase_id") str: String?,
        @Body giftCodeGenerationParams: GiftCodeGenerationParams?): GiftCodeGenerationResponse

    @GET("/api/v1/leaderboard/avatar_generate")
    suspend fun generateLeaderboardAvatar(): LeaderboardAvatarResponse

    @GET("/api/v1/leaderboard/username_generate")
    suspend fun generateLeaderboardUsername(): LeaderboardUsernameResponse

    @GET("/api/v2/achievements")
    suspend fun getAchievementsProgress(): AchievementsProgressData

    @GET("/api/v1/ai_content/chat/search/prompt")
    suspend fun getAiContentSearchPrompts(): AiContentSearchPromptsResponse

    @GET("/api/v1/ai_content/grammar/exercises/{id}")
    suspend fun getAiGrammarExercise(
        @Path("id") i: Int): WordsPracticeDataResponse

    @GET("/api/v1/ai_content/phrase/list/{packId}")
    suspend fun getAiPronunciationList(
        @Path("packId") i: Int): PronunciationPhrasesData

    @GET("/api/v1/ai_content/history")
    suspend fun getAiSearchHistory(
        @Query("p") i: Int): AiSearchHistoryResponse

    @GET("/api/v1/ai_content/words/list/{packId}")
    suspend fun getAiWordsList(
        @Path("packId") i: Int): WordsToLearnDataResponse

    @GET("/api/v1/get_unspeakable_pack_words/{packId}")
    suspend fun getBuiltInWordsPack(
        @Path("packId") i: Int,
        @Query("sort_by") str: String?): WordsBuiltInPackResponse

    @GET("api/v1/challenges/{challengeId}")
    suspend fun getChallenge(
        @Path("challengeId") i: Int): ChallengeDetailsResponse

    @GET("api/v1/challenges")
    suspend fun getChallenges(): ChallengeListResponse

    @GET("/api/v1/chats/{chatId}/{chatDifficulty}")
    suspend fun getChatDetails(
        @Path("chatId") i: Int,
        @Path("chatDifficulty") str: String?): ChatDetails

    @GET("/api/v1/get_unspeakable_progress/completed")
    suspend fun getCompletedWords(
        @Query("sort_by") str: String?): WordsCompletedPackResponse

    @GET("/api/v1/courses/{id}")
    suspend fun getCourse(@Path("id") i: Int): CourseData

    @GET("/api/v1/speaks/experiences")
    suspend fun getCourses(): CoursesResponse

    @GET("/api/v1/widgets/words")
    suspend fun getDailyWordsWidgetData(): DailyWordsWidgetDataResponse

    @GET("/api/v1/episodes/{id}")
    suspend fun getEpisode(@Path("id") i: Int): EpisodeData

    @GET("/api/v1/episodes/{id}/journey/{unitId}")
    suspend fun getEpisodeFromJourney(
        @Path("id") i: Int,
        @Path("unitId") i2: Int): EpisodeData

    @GET("/api/v1/episodes_info/{episodeId}")
    suspend fun getEpisodeInfo(
        @Path("episodeId") i: Int): EpisodeInfoData

    @GET("/api/v1/episode_tips/{episodeId}")
    suspend fun getEpisodeTips(@Path("episodeId") i: Int): TipsData

    @GET("/api/v1/episode_tips/{episodeId}/journey/{unitId}")
    suspend fun getEpisodeTipsFromJourney(
        @Path("episodeId") i: Int,
        @Path("unitId") i2: Int): TipsData

    @GET("/api/v1/episodes_completed_count")
    suspend fun getEpisodesCompletedCount(): EpisodesCompletedCountData

    @GET("api/v1/familyplan")
    suspend fun getFamilyplanData(): FamilyPlanDataResponse

    @GET("/api/v1/faq")
    suspend fun getFaq(): FaqResponse

    @GET("/api/v2/get_users_unspeakable_fav_words")
    suspend fun getFavoriteWordsPack(
        @Query("sort_by") str: String?): WordsUserPackResponse

    @GET("/api/v1/users_preferences/first_launch")
    suspend fun getFirstLaunchData(): FirstLaunchResponse

    @GET("/api/v1/hows")
    suspend fun getFirstLaunchHows(): HowsResponse

    @GET("/api/v1/whys")
    suspend fun getFirstLaunchWhys(): WhysResponse

    @GET("/api/v2/speaks/ai_chats")
    suspend fun getFreeSpeakingByTopics(): FreeSpeakingByTopicsResponse

    @GET("/api/v4/free_speaking_category_topics/{category_id}")
    suspend fun getFreeSpeakingCategoryTopics(
        @Path("category_id") i: Int): FreeSpeakingCategoryTopicsResponse

    @GET("/api/v6/free_speaking/{topic_id}")
    suspend fun getFreeSpeakingChatDetails(
        @Path("topic_id") i: Int,
        @Query("is_user") i2: Int): FreeSpeakingChatDetails

    @GET("/api/v1/free_speaking/program")
    suspend fun getFreeSpeakingProgram(): FreeSpeakingProgramResponse

    @GET("/api/v1/full_episodes_info/{episodeId}")
    suspend fun getFullEpisodeInfo(
        @Path("episodeId") i: Int): FullEpisodeInfoData

    @GET("/api/v1/ai_content/chat/list")
    suspend fun getGeneratedAiChatList(): GeneratedAiChatListResponse

    @GET("/api/v1/promo/list")
    suspend fun getGiftPromoList(): GiftPromoListResponse

    @GET("/api/v1/promo/purchase/list")
    suspend fun getGiftPurchaseList(): GiftPurchaseListResponse

    @GET("api/v1/grammar/program")
    suspend fun getGrammarProgram(): GrammarProgramResponse

    @GET("api/v1/grammar/speaking/{id}")
    suspend fun getGrammarSpeaking(
        @Path("id") i: Int,
        @Query("program_id") i2: Int): GrammarSpeakingResponse

    @GET("api/v1/grammar/speaking/{id}")
    suspend fun getGrammarSpeaking(
        @Path("id") i: Int): GrammarSpeakingResponse

    @GET("/api/v1/grammar-test")
    suspend fun getGrammarTestData(): GrammarTestDataResponse

    @GET("api/v1/grammar/theory_by_speaking/{id}")
    suspend fun getGrammarTheoryByAiContentId(
        @Path("id") i: Int): GrammarTheoryResponse

    @GET("api/v1/grammar/theory/{id}")
    suspend fun getGrammarTheoryById(
        @Path("id") i: Int): GrammarTheoryResponse

    @GET("api/v1/grammar/theory/{id}")
    suspend fun getGrammarTheoryByIdAndProgramId(
        @Path("id") i: Int,
        @Query("program_id") i2: Int): GrammarTheoryResponse

    @GET("api/v1/grammar/exercises/{id}")
    suspend fun getGrammarTopic(
        @Path("id") i: Int,
        @Query("program_id") i2: Int): WordsPracticeDataResponse

    @GET("/api/v1/how_you_find_us")
    suspend fun getHowDidYouFindAndAge(): HowDidYouFindAndAgeResponse

    @GET("/api/v1/get_unspeakable_progress/in_progress")
    suspend fun getInProgressWords(
        @Query("sort_by") str: String?): WordsInProgressPackResponse

    @GET("/api/v1/inbox")
    suspend fun getInbox(): InboxResponseData

    @GET("/api/v3/journeys/flow_version")
    suspend fun getJourneyFlowVersion(): JourneyFlowVersionResponse

    @GET("/api/v4/journeys/disabled")
    suspend fun getJourneyItemTypes(): JourneyItemTypesResponse

    @GET("/api/v3/journeys/words/{item_id}")
    suspend fun getJourneyWordsPracticeData(
        @Path(FirebaseAnalytics.Param.ITEM_ID) i: Int): WordsPracticeDataResponse

    @GET("/api/v3/journeys/words/{item_id}")
    suspend fun getJourneyWordsToLearn(
        @Path(FirebaseAnalytics.Param.ITEM_ID) i: Int): WordsToLearnDataResponse

    @GET("/api/v4/journeys/sections")
    suspend fun getJourneysSections(): JourneySectionsResponse

    @GET("/api/v2/journeys")
    suspend fun getJourneysV2(): JourneyResponse

    @GET("/api/v4/journeys/{sectionId}")
    suspend fun getJourneysV4(
        @Path("sectionId") i: Int): JourneyResponseV4

    @GET("/api/v4/journeys")
    suspend fun getJourneysV4(): JourneyResponseV4

    @GET("/api/v3/ai_content/last")
    suspend fun getLastGeneratedAiContent(): GeneratedAiContentResponse

    @GET("/api/v1/leaderboard")
    suspend fun getLeaderboard(): LeaderboardResponse

    @GET("/api/v1/leaderboard/my_xp")
    suspend fun getLeaderboardMyXp(): LeaderboardMyXpResponse

    @GET("/api/v1/lex-test")
    suspend fun getLexicalTestData(): LexicalTestDataResponse

    @GET("/api/v1/notifications_info")
    suspend fun getNotificationInfo(): NotificationInfo

    @GET("/api/v1/personal_offers")
    suspend fun getPersonalOffers(): PersonalOffersData

    @GET("/api/v1/speaks/pronunciation")
    suspend fun getPhrasePacks(): PhrasePacksResponse

    @GET("/api/v1/episodes_phrases/{episodeId}")
    suspend fun getPhrasesByEpisode(
        @Path("episodeId") i: Int): PronunciationPhrasesData

    @GET("/api/v1/phrases_packs/{packId}/{source}")
    suspend fun getPhrasesByPack(
        @Path("packId") i: Int,
        @Path("source") phrasesPackSource: PhrasesPackSource?): PronunciationPhrasesData

    @GET("/api/v1/shared_progresses")
    suspend fun getProgressData(): ProgressData

    @GET("/api/v1/chats")
    suspend fun getReadingChats(): ReadingChatsResponse

    @GET("/api/v1/recents")
    suspend fun getRecent(): RecentData

    @GET("/api/v1/users_preferences/get_selected_languages")
    suspend fun getSelectedLanguages(): SelectedLanguagesResponse

    @GET("/api/v3/speaks")
    suspend fun getSpeakData(): SpeakResponse

    @GET("api/v1/struggles")
    suspend fun getStruggles(): StruggleResponse

    @GET("/api/v1/study_buddy")
    suspend fun getStudyBuddyData(
        @Query("collaborative") i: Int): StudyBuddyDataResponse

    @GET("/api/v1/study_buddy/is_available")
    suspend fun getStudyBuddyIsAvailable(): StudyBuddyIsAvailableResponse

    @GET("/api/v1/languages/buddy")
    suspend fun getStudyBuddyLanguages(): SupportedLanguagesResponse

    @GET("/api/v1/study_buddy/voice_overs")
    suspend fun getStudyBuddyVoiceOvers(): StudyBuddyVoiceOversResponse

    @GET("/api/v1/subscription_cancellation_state")
    suspend fun getSubscriptionCancellationState(): SubscriptionCancellationState

    @GET("/api/v1/languages")
    suspend fun getSupportedLanguages(): SupportedLanguagesResponse

    @GET("/api/v1/tips/{tipId}")
    suspend fun getTip(@Path("tipId") i: Int): TipsData

    @GET("/api/v2/get_users_unspeakable_category_words/{packId}")
    suspend fun getUserWordsPack(
        @Path("packId") i: Int,
        @Query("sort_by") str: String?): WordsUserPackResponse

    @GET("/api/v1/users_preferences/levels")
    suspend fun getUsersLevel(): UsersLevelResponse

    @GET("/api/v1/vocab_test")
    suspend fun getVocabularyTestData(): VocabularyTestDataResponse

    @GET("/api/v1/watch_packs/{packId}")
    suspend fun getWatchPackById(
        @Path("packId") i: Int): WatchPackData

    @GET("/api/v2/watch_packs")
    suspend fun getWatchPacks(): WatchPacksData

    @GET("/api/v1/watch_videos/{videoId}")
    suspend fun getWatchVideo(@Path("videoId") i: Int): TipsData

    @GET("/api/v2/get_unspeakable_categories")
    suspend fun getWordsCollectionsData(): WordsCollectionsDataResponse

    @GET("/api/v3/get_unspeakable_data")
    suspend fun getWordsData(): WordsDataResponse

    @GET("/api/v2/unspeakable")
    suspend fun getWordsToLearn(
        @Query("use_word_from_widget") i: Int,
        @Query("ab_test_state") str: String?): WordsToLearnDataResponse

    @GET("/api/v1/get_unspeakable_count")
    suspend fun getWordsUpdateData(): WordsUpdateDataResponse

    @GET("/api/v1/youtube_videos")
    suspend fun getYoutubeVideos(): YoutubeVideoData

    @GET("/api/v1/health_check")
    suspend fun healthCheck(
        @Query("secs_from_gmt") i: Int): HealthCheckResponse

    @POST("/api/v1/activity_time")
    suspend fun increaseActivityTime(
        @Body activityTimeResponseData: ActivityTimeResponseData?): Unit

    @GET("/api/v1/is_subscribed")
    suspend fun isSubscribed(): SubscriptionInfoData

    @POST("/api/v1/leaderboard/my_xp/notified")
    suspend fun notifyLeaderboardResultSeen(): OkResponse

    @POST("/api/v1/study_buddy/finished")
    suspend fun notifyStudyBuddyFinished(): Unit

    @POST("/api/v1/purchases/notify")
    suspend fun notifyWasSubscribed(): SubscriptionInfoData

    @POST("api/v1/grammar/history/set")
    suspend fun postGrammarHistory(
        @Body grammarHistoryRequest: GrammarHistoryRequest?): OkResponse

    @POST("api/v1/grammar/speaking/task/{task_id}")
    suspend fun postGrammarSpeakingProgress(
        @Path("task_id") i: Int,
        @Body grammarSpeakingProgressRequest: GrammarSpeakingProgressRequest?): GrammarSpeakingProgressResponse

    @POST("api/v1/grammar/theory/{id}")
    suspend fun postGrammarTheoryProgress(
        @Path("id") i: Int): OkResponse

    @POST("api/v1/grammar/exercise/set")
    suspend fun postGrammarTopicProgress(
        @Body grammarTopicResultRequest: GrammarTopicResultRequest?): Unit

    @GET("/api/v1/prepare_unspeakable")
    suspend fun prepareUnspeakable(): OkResponse

    @PUT("api/v1/grammar/speaking/task/compare/{task_id}")
    suspend fun putGrammarSpeakingCompare(
        @Path("task_id") i: Int,
        @Body grammarSpeakingCompareRequest: GrammarSpeakingCompareRequest?): GrammarSpeakingCompareResponse

    @POST("/api/v1/push_notifications")
    suspend fun registerFcmToken(
        @Body fcmTokenData: FcmTokenData?): OkResponse

    @POST("/api/v1/unspeakable_stat_retrieve")
    suspend fun retrieveWordsPracticeStatistics(
        @Body wordsPracticeStatisticsRequest: WordsPracticeStatisticsRequest?): WordsPracticeStatisticsResponse

    @POST("/api/v1/users_preferences/how_you_find_us/age")
    suspend fun saveAge(@Body ageRequest: AgeRequest?): Unit

    @POST("/api/v2/chats/{phraseId}/{chatDifficulty}")
    @Multipart
    suspend fun saveChatPhraseProgress(
        @Path("phraseId") i: Int,
        @Path("chatDifficulty") str: String?,
        @Part part: MultipartBody.Part?,
        @Part part2: MultipartBody.Part?,
        @Part part3: MultipartBody.Part?,
        @Part part4: MultipartBody.Part?,
        @PartMap map: MutableMap<String?, RequestBody?>?): ChatPhraseProgressResponse

    @POST("/api/v1/users_preferences/unspeakable")
    suspend fun saveDailyWordsCount(
        @Body dailyWordsCountRequest: DailyWordsCountRequest?): Unit

    @POST("/api/v1/episode_progresses")
    suspend fun saveEpisodesProgress(
        @Body episodeProgressRequest: EpisodeProgressRequest?): Unit

    @POST("/api/v1/users_preferences/topics")
    suspend fun saveFavoriteTopics(
        @Body topicsRequest: TopicsRequest?): Unit

    @POST("/api/v1/users_preferences/hows")
    suspend fun saveFirstLaunchHows(
        @Body howsRequest: HowsRequest?): Unit

    @POST("/api/v1/users_preferences/whys")
    suspend fun saveFirstLaunchWhys(
        @Body whysRequest: WhysRequest?): Unit

    @PUT("/api/v6/free_speaking/{chat_id}")
    @Multipart
    suspend fun saveFreeSpeakingProgress(
        @Path("chat_id") i: Int,
        @Part part: MultipartBody.Part?,
        @Part part2: MultipartBody.Part?,
        @Part part3: MultipartBody.Part?,
        @PartMap map: MutableMap<String?, RequestBody?>?): FreeSpeakingProgressResponse

    @POST("/api/v1/users_preferences/how_you_find_us")
    suspend fun saveHowDidYouFind(
        @Body howDidYouFindRequest: HowDidYouFindRequest?): Unit

    @PUT("/api/v4/journeys/disabled")
    suspend fun saveJourneyItemType(
        @Body journeyItemTypeData: JourneyItemTypeData?): OkResponse

    @POST("/api/v4/journeys/disabled")
    suspend fun saveJourneyItemTypes(
        @Body journeySaveItemTypesRequest: JourneySaveItemTypesRequest?): OkResponse

    @POST("/api/v3/journeys")
    suspend fun saveJourneyV3ItemProgress(
        @Body journeyItemProgressRequest: JourneyItemProgressRequest?): OkResponse

    @POST("/api/v3/journeys/words/{item_id}")
    suspend fun saveJourneyWordsState(
        @Path(FirebaseAnalytics.Param.ITEM_ID) i: Int,
        @Body journeyWordsProgressRequest: JourneyWordsProgressRequest?): OkResponse

    @POST("/api/v1/users_preferences/languages")
    suspend fun saveLanguage(
        @Body languageRequest: LanguageRequest?): Unit

    @POST("/api/v1/users_preferences/avatar")
    suspend fun saveLeaderboardAvatar(
        @Body leaderboardAvatarRequest: LeaderboardAvatarRequest?): OkResponse

    @POST("/api/v1/users_preferences/leaderboard_username")
    suspend fun saveLeaderboardUsername(
        @Body leaderboardUsernameRequest: LeaderboardUsernameRequest?): OkResponse

    @POST("/api/v1/users_preferences/notifications")
    suspend fun saveNotifications(
        @Body notificationRequest: NotificationRequest?): Unit

    @POST("/api/v1/users_preferences/onboarding")
    suspend fun saveOnboardingFinished(): OkResponse

    @POST("/api/v1/phrase_progresses")
    suspend fun savePhraseProgress(
        @Body pronunciationProgressRequestData: PronunciationProgressRequestData?): Unit

    @POST("/api/v1/users_preferences/practice_goals")
    suspend fun savePracticeGoal(
        @Body practiceGoalRequest: PracticeGoalRequest?): Unit

    @POST("/api/v1/users_preferences/second_languages")
    suspend fun saveSecondLanguage(
        @Body secondLanguageRequest: SecondLanguageRequest?): Unit

    @POST("/api/v2/unspeakable")
    suspend fun saveSelectedWords(
        @Body selectWordsRequest: SelectWordsRequest?): Unit

    @POST("/api/v1/study_buddy/update_statistics")
    suspend fun saveStudyBuddyPhraseStatistics(
        @Body studyBuddyPhraseStatisticsRequest: StudyBuddyPhraseStatisticsRequest?): Unit

    @POST("/api/v1/tips_progresses")
    suspend fun saveTipProgress(
        @Body tipsProgressRequestData: TipsProgressRequestData?): Unit

    @POST("/api/v1/users_preferences/struggles")
    suspend fun saveUserStruggles(
        @Body strugglesRequest: StrugglesRequest?): Unit

    @POST("/api/v1/users_preferences/username")
    suspend fun saveUsername(
        @Body usernameRequest: UsernameRequest?): Unit

    @POST("/api/v1/users_preferences/levels")
    suspend fun saveUsersLevel(
        @Body usersLevelRequest: UsersLevelRequest?): Unit

    @POST("/api/v1/vocab_test")
    suspend fun saveVocabularyTestResult(
        @Body vocabularyTestResult: VocabularyTestResult?): Unit

    @POST("/api/v1/watch_videos_progresses")
    suspend fun saveWatchVideoProgress(
        @Body watchVideoProgressRequestData: WatchVideoProgressRequestData?): Unit

    @POST("/api/v1/set_unspeakable_word")
    suspend fun saveWordsPracticeResult(
        @Body wordsPracticeResultRequest: WordsPracticeResultRequest?): Unit

    @POST("/api/v1/chat_feedback")
    suspend fun sendChatFeedback(
        @Body chatFeedbackRequestData: ChatFeedbackRequestData?): Unit

    @POST("/api/v1/course_feedback")
    suspend fun sendCourseFeedback(
        @Body courseFeedbackRequestData: CourseFeedbackRequestData?): Unit

    @POST("/api/v1/users/email")
    suspend fun sendEmail(
        @Body usersEmailRequestData: UsersEmailRequestData?): Unit

    @POST("/api/v1/episode_feedback")
    suspend fun sendEpisodeFeedback(
        @Body episodeFeedbackRequestData: EpisodeFeedbackRequestData?): Unit

    @POST("/api/v1/issues")
    suspend fun sendIssue(
        @Body issueRequestData: IssueRequestData?): Unit

    @POST("/api/v1/journey_item_feedback")
    suspend fun sendJourneyItemFeedback(
        @Body journeyItemFeedbackRequestData: JourneyItemFeedbackRequestData?): Unit

    @POST("/api/v2/journey_item_feedback")
    suspend fun sendNewJourneyItemFeedback(
        @Body newJourneyItemFeedbackRequestData: NewJourneyItemFeedbackRequestData?): Unit

    @POST("/api/v1/subscription_cancellation_feedback")
    suspend fun sendSubscriptionCancellationFeedback(
        @Body cancelSubscriptionFeedbackData: CancelSubscriptionFeedbackData?): Unit

    @POST("/api/v1/universal_feedback")
    suspend fun sendUniversalFeedback(
        @Body universalFeedbackRequestData: UniversalFeedbackRequestData?): Unit

    @POST("/api/v1/unspeakable_item_feedback")
    suspend fun sendUnspeakableItemFeedback(
        @Body unspeakableItemFeedbackRequestData: UnspeakableItemFeedbackRequestData?): Unit

    @POST("/api/v1/sentence_to_words")
    suspend fun sentenceToWords(
        @Body sentenceToWordsRequest: SentenceToWordsRequest?): SentenceToWordsResponse

    @POST("/api/v1/leaderboard/assign")
    suspend fun startLeaderboardCompetition(): OkResponse

    @POST("api/v1/streaks_challenges")
    suspend fun startStreakChallenge(): OkResponse

    @DELETE("/api/v1/subscription_cancellation_state")
    suspend fun startWinbackTimer(): OkResponse

    @POST("/api/v3/unspeakable_practice_retrieve")
    suspend fun startWordsPractice(
        @Body wordsPracticeRequest: WordsPracticeRequest?): WordsPracticeDataResponse

    @PUT("/api/v1/update_users_unspeakable_category/{packId}")
    suspend fun updateWordsUserPack(
        @Path("packId") i: Int,
        @Body wordsUserPackDataRequest: WordsUserPackDataRequest?): WordsUserPackDataResponse
}