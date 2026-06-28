package com.lolaspeak.lolaspeak.services.localstorage;

import com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatMessagePlaybackSpeed;
import com.lolaspeak.lolaspeak.modules.practice.model.PracticeMode;
import com.lolaspeak.lolaspeak.modules.readingchats.model.ChatDifficulty;
import com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKind;
import com.lolaspeak.lolaspeak.services.localstorage.model.DailyNotificationTime;

/* loaded from: classes5.dex */
public interface LocalStorageInput {
    boolean getChallengeNotificationsScreenShown();

    boolean getChatDifficultyTooltipShown(String str);

    ChatMessagePlaybackSpeed getChatMessagePlaybackSpeed();

    boolean getChatsShowAudioOnly(String str);

    boolean getCourseUserFeedbackShown(String str, String str2);

    int getCurrentIconId();

    String getCurrentLanguage();

    String getCurrentLanguageName();

    PracticeMode getCurrentPracticeMode();

    SortKind getCurrentWordsSortKind();

    DailyNotificationTime getDailyNotificationTime();

    boolean getDailyWordsWidgetModalShown(String str, int i);

    int getDailyWordsWidgetStreaksCount();

    Boolean getDailyWordsWidgetTodayStreakActivated();

    String getDailyWordsWidgetWordDescription();

    int getDailyWordsWidgetWordId();

    String getDailyWordsWidgetWordText();

    String getDailyWordsWidgetWordTranslation();

    String getEmailLinkAuthorization();

    boolean getFirstWordsFeedbackShown(String str);

    boolean getFreeSpeakingFeedbackShown(String str);

    boolean getFreeSpeakingTooltipsShown(String str);

    String getFreeSpeakingVoiceName(int i);

    boolean getGiftNotificationShown(String str);

    boolean getGiftPromoViewed(String str, int i);

    boolean getGrammarFeedbackShown(String str);

    boolean getGrammarFirstLoadTooltipShown(String str);

    boolean getIsBeginnerModel();

    boolean getIsVocabularyTestStarted(String str);

    long getLastActivityDayMillis();

    long getLastLaunchTimeMillis();

    boolean getMoreAboutCourseShown(String str, String str2);

    boolean getNotificationIsEnabled();

    boolean getOnboardingMicTooltipShown(String str);

    boolean getOnboardingVideoCompleted();

    boolean getOneOffUserFeedbackShown(String str);

    boolean getOscarProgressShown(String str);

    boolean getOscarUnlockedShown(String str);

    boolean getPhrasesFirstResultTooltipsShown(String str);

    boolean getPhrasesReplayButtonTooltipShown(String str);

    boolean getPhrasesSecondPhraseTooltipsShown(String str);

    boolean getPhrasesTapAndSpeakTooltipShown(String str);

    boolean getPracticeModeTooltipShown(String str);

    boolean getPronunciationDifficultyWizardShown(String str);

    String getReviewAccountEmail();

    String getSecondLanguage();

    boolean getSecondLanguageGrammarShown(String str);

    boolean getSecondLanguageGuidedSpeakingShown(String str);

    String getSecondLanguageName();

    boolean getSecondLanguageStudyBuddyShown(String str);

    boolean getSecondLanguageWordsShown(String str);

    ChatDifficulty getSelectedChatDifficulty();

    boolean getShufflePracticeMode();

    boolean getSpeakGenerateCustomPracticeTooltipShown(String str);

    boolean getSpeakSearchModalGeneratePracticeTooltipShown(String str);

    boolean getSpeakSearchModalSelectPracticeTypeTooltipShown(String str);

    boolean getStudyBuddyFeedbackShown(String str);

    boolean getTipsSlowDownTooltipShown(String str);

    String getTokenForUserIdChanging();

    int getTooFastWizardShowsCount(String str);

    int getUnrecognizedPhrasesCount(String str);

    int getUserSessionDuration();

    long getUserSessionStartTime();

    boolean getWebOrFamilyCongratulationShown(String str);

    boolean getWordsInProgressTooltipsShown(String str);

    boolean getWordsLearnedTooltipsShown(String str);

    boolean getWordsListReviewButtonTooltipShown(String str);

    int getWordsPracticeCount(String str);

    boolean getWordsStartButtonTooltipShown(String str);

    boolean getWordsToLearnTooltipsShown(String str);

    boolean reviewIsNeeded();

    void setChallengeNotificationsScreenShown(boolean z);

    void setChatDifficultyTooltipShown(String str, boolean z);

    void setChatMessagePlaybackSpeed(ChatMessagePlaybackSpeed chatMessagePlaybackSpeed);

    void setChatsShowAudioOnly(String str, boolean z);

    void setCourseUserFeedbackShown(String str, String str2, boolean z);

    void setCurrentIconId(int i);

    void setCurrentLanguage(String str);

    void setCurrentLanguageName(String str);

    void setCurrentPracticeMode(PracticeMode practiceMode);

    void setCurrentWordsSortKind(SortKind sortKind);

    void setDailyNotificationTime(DailyNotificationTime dailyNotificationTime);

    void setDailyWordsWidgetModalShown(String str, int i, boolean z);

    void setDailyWordsWidgetStreaksCount(int i);

    void setDailyWordsWidgetTodayStreakActivated(Boolean bool);

    void setDailyWordsWidgetWordDescription(String str);

    void setDailyWordsWidgetWordId(int i);

    void setDailyWordsWidgetWordText(String str);

    void setDailyWordsWidgetWordTranslation(String str);

    void setEmailLinkAuthorization(String str);

    void setFirstWordsFeedbackShown(String str, boolean z);

    void setFreeSpeakingFeedbackShown(String str, boolean z);

    void setFreeSpeakingTooltipsShown(String str, boolean z);

    void setFreeSpeakingVoiceName(int i, String str);

    void setGiftNotificationShown(String str, boolean z);

    void setGiftPromoViewed(String str, int i, boolean z);

    void setGrammarFeedbackShown(String str, boolean z);

    void setGrammarFirstLoadTooltipShown(String str, boolean z);

    void setIsBeginnerModel(boolean z);

    void setIsVocabularyTestStarted(String str, boolean z);

    void setLastActivityDayMillis(long j);

    void setLastLaunchTimeMillis(long j);

    void setMoreAboutCourseShown(String str, String str2, boolean z);

    void setNotificationIsEnabled(boolean z);

    void setOnboardingMicTooltipShown(String str, boolean z);

    void setOnboardingVideoCompleted(boolean z);

    void setOneOffUserFeedbackShown(String str, boolean z);

    void setOscarProgressShown(String str, boolean z);

    void setOscarUnlockedShown(String str, boolean z);

    void setPhrasesFirstResultTooltipsShown(String str, boolean z);

    void setPhrasesReplayButtonTooltipShown(String str, boolean z);

    void setPhrasesSecondPhraseTooltipsShown(String str, boolean z);

    void setPhrasesTapAndSpeakTooltipShown(String str, boolean z);

    void setPracticeModeTooltipShown(String str, boolean z);

    void setPronunciationDifficultyWizardShown(String str, boolean z);

    void setReviewAccountEmail(String str);

    void setReviewed();

    void setSecondLanguage(String str);

    void setSecondLanguageGrammarShown(String str, boolean z);

    void setSecondLanguageGuidedSpeakingShown(String str, boolean z);

    void setSecondLanguageName(String str);

    void setSecondLanguageStudyBuddyShown(String str, boolean z);

    void setSecondLanguageWordsShown(String str, boolean z);

    void setSelectedChatDifficulty(ChatDifficulty chatDifficulty);

    void setShufflePracticeMode(boolean z);

    void setSpeakGenerateCustomPracticeTooltipShown(String str, boolean z);

    void setSpeakSearchModalGeneratePracticeTooltipShown(String str, boolean z);

    void setSpeakSearchModalSelectPracticeTypeTooltipShown(String str, boolean z);

    void setStudyBuddyFeedbackShown(String str, boolean z);

    void setSubtitlesEnabled(boolean z);

    void setTipsSlowDownTooltipShown(String str, boolean z);

    void setTokenForUserIdChanging(String str);

    void setTooFastWizardShowsCount(String str, int i);

    void setTranslationsEnabled(boolean z);

    void setUnrecognizedPhrasesCount(String str, int i);

    void setUserSessionDuration(int i);

    void setUserSessionStartTime(long j);

    void setWebOrFamilyCongratulationShown(String str, boolean z);

    void setWordsInProgressTooltipsShown(String str, boolean z);

    void setWordsLearnedTooltipsShown(String str, boolean z);

    void setWordsListReviewButtonTooltipShown(String str, boolean z);

    void setWordsPracticeCount(String str, int i);

    void setWordsStartButtonTooltipShown(String str, boolean z);

    void setWordsToLearnTooltipsShown(String str, boolean z);

    boolean subtitlesEnabled();

    boolean translationsEnabled();
}
