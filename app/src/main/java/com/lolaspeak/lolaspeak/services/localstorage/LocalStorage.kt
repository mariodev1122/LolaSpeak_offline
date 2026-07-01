package com.lolaspeak.lolaspeak.services.localstorage;

import android.content.Context;
import android.content.SharedPreferences;
import com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatMessagePlaybackSpeed;
import com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatVoiceType;
import com.lolaspeak.lolaspeak.modules.practice.model.PracticeMode;
import com.lolaspeak.lolaspeak.modules.readingchats.model.ChatDifficulty;
import com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKind;
import com.lolaspeak.lolaspeak.services.localstorage.model.DailyNotificationTime;

/* loaded from: classes5.dex */
public class LocalStorage implements LocalStorageInput {
    private final SharedPreferences sharedPref;
    private final String LAST_LAUNCH_TIME_MILLIS_FLAG = "com.lolaspeak.lolaspeak.LAST_LAUNCH_TIME_MILLIS_FLAG";
    private final String EMAIL_LINK_AUTH_FLAG = "com.lolaspeak.lolaspeak.email-link";
    private final String CURRENT_LANGUAGE_FLAG = "com.lolaspeak.lolaspeak.CURRENT_LANGUAGE_FLAG";
    private final String CURRENT_LANGUAGE_NAME_FLAG = "com.lolaspeak.lolaspeak.CURRENT_LANGUAGE_NAME_FLAG";
    private final String SECOND_LANGUAGE_FLAG = "com.lolaspeak.lolaspeak.SECOND_LANGUAGE_FLAG";
    private final String SECOND_LANGUAGE_NAME_FLAG = "com.lolaspeak.lolaspeak.SECOND_LANGUAGE_NAME_FLAG";
    private final String SECOND_LANGUAGE_WORDS_SHOWN_FLAG = "com.lolaspeak.lolaspeak.SECOND_LANGUAGE_WORDS_SHOWN_FLAG";
    private final String SECOND_LANGUAGE_GUIDED_SPEAKING_SHOWN_FLAG = "com.lolaspeak.lolaspeak.SECOND_LANGUAGE_GUIDED_SPEAKING_SHOWN_FLAG";
    private final String SECOND_LANGUAGE_STUDY_BUDDY_SHOWN_FLAG = "com.lolaspeak.lolaspeak.SECOND_LANGUAGE_STUDY_BUDDY_SHOWN_FLAG";
    private final String SECOND_LANGUAGE_GRAMMAR_SHOWN_FLAG = "com.lolaspeak.lolaspeak.SECOND_LANGUAGE_GRAMMAR_SHOWN_FLAG";
    private final String REVIEWED_FLAG = "com.lolaspeak.lolaspeak.reviewd";
    private final String REVIEWS_REQUEST_COUNT_FLAG = "com.lolaspeak.lolaspeak.request-count";
    private final String SUBTITLES_ENABLED_FLAG = "com.lolaspeak.lolaspeak.subtitles-enabled";
    private final String TRANSLATIONS_ENABLED_FLAG = "com.lolaspeak.lolaspeak.translations-enabled";
    private final String ONBOARDING_VIDEO_COMPLETED_FLAG = "com.lolaspeak.lolaspeak.ONBOARDING_VIDEO_COMPLETED_FLAG";
    private final String DAILY_NOTIFICATION_MINUTES_FLAG = "com.lolaspeak.lolaspeak.daily-notification.minutes";
    private final String DAILY_NOTIFICATION_HOURS_FLAG = "com.lolaspeak.lolaspeak.daily-notification.hours";
    private final String LAST_ACTIVITY_DAY_MILLIS_FLAG = "com.lolaspeak.lolaspeak.LAST_ACTIVITY_DAY_MILLIS_FLAG";
    private final String DAY_ACTIVITY_TYPE_FLAG = "com.lolaspeak.lolaspeak.DAY_ACTIVITY_TYPE_FLAG";
    private final String NOTIFICATION_IS_ENABLED_FLAG = "com.lolaspeak.lolaspeak.NOTIFICATION_IS_ENABLED_FLAG";
    private final String MORE_ABOUT_COURSE_SHOWN = "com.lolaspeak.lolaspeak.MORE_ABOUT_COURSE_SHOWN";
    private final String GIFT_NOTIFICATION_SHOWN = "com.lolaspeak.lolaspeak.GIFT_NOTIFICATION_SHOWN";
    private final String FREE_SPEAKING_VOICE_NAME = "com.lolaspeak.lolaspeak.FREE_SPEAKING_VOICE_NAME";
    private final String OSCAR_UNLOCKED_SHOWN = "com.lolaspeak.lolaspeak.OSCAR_UNLOCKED_SHOWN";
    private final String OSCAR_PROGRESS_SHOWN = "com.lolaspeak.lolaspeak.OSCAR_PROGRESS_SHOWN";
    private final String USER_SESSION_DURATION = "com.lolaspeak.lolaspeak.USER_SESSION_DURATION";
    private final String USER_SESSION_START_TIME = "com.lolaspeak.lolaspeak.USER_SESSION_START_TIME";
    private final String CURRENT_PRACTICE_MODE = "com.lolaspeak.lolaspeak.CURRENT_PRACTICE_MODE";
    private final String SHUFFLE_PRACTICE_MODE = "com.lolaspeak.lolaspeak.SHUFFLE_PRACTICE_MODE";
    private final String TOO_FAST_WIZARD_SHOWS_COUNT = "com.lolaspeak.lolaspeak.TOO_FAST_WIZARD_SHOWS_COUNT";
    private final String TOO_FAST_WIZARD_PHRASES_COUNT = "com.lolaspeak.lolaspeak.TOO_FAST_WIZARD_PHRASES_COUNT";
    private final String ONE_OFF_USER_FEEDBACK_SHOWN = "com.lolaspeak.lolaspeak.ONE_OFF_USER_FEEDBACK_SHOWN";
    private final String COURSE_USER_FEEDBACK_SHOWN = "com.lolaspeak.lolaspeak.COURSE_USER_FEEDBACK_SHOWN";
    private final String FIRST_WORDS_FEEDBACK_SHOWN = "com.lolaspeak.lolaspeak.FIRST_WORDS_FEEDBACK_SHOWN";
    private final String FREE_SPEAKING_FEEDBACK_SHOWN = "com.lolaspeak.lolaspeak.FREE_SPEAKING_FEEDBACK_SHOWN";
    private final String IS_BEGINNER_MODEL = "com.lolaspeak.lolaspeak.IS_BEGINNER_MODEL";
    private final String PRONUNCIATION_DIFFICULTY_WIZARD_SHOWN = "com.lolaspeak.lolaspeak.PRONUNCIATION_DIFFICULTY_WIZARD_SHOWN";
    private final String TOKEN_FOR_USER_ID_CHANGING = "com.lolaspeak.lolaspeak.TOKEN_FOR_USER_ID_CHANGING";
    private final String CURRENT_ICON_ID = "com.lolaspeak.lolaspeak.CURRENT_ICON_ID";
    private final String CHAT_VIDEO_PLAYBACK_SPEED = "com.lolaspeak.lolaspeak.CHAT_VIDEO_PLAYBACK_SPEED";
    private final String SELECTED_CHAT_DIFFICULTY = "com.lolaspeak.lolaspeak.SELECTED_CHAT_DIFFICULTY";
    private final String CHALLENGE_NOTIFICATIONS_SCREEN_SHOWN = "com.lolaspeak.lolaspeak.CHALLENGE_NOTIFICATIONS_SCREEN_SHOWN";
    private final String CURRENT_WORDS_SORT_KIND = "com.lolaspeak.lolaspeak.CURRENT_WORDS_SORT_KIND";
    private final String CHATS_SHOW_AUDIO_ONLY = "com.lolaspeak.lolaspeak.CHATS_SHOW_AUDIO_ONLY";
    private final String DAILY_WORDS_WIDGET_WORD_ID = "com.lolaspeak.lolaspeak.DAILY_WORDS_WIDGET_WORD_ID";
    private final String DAILY_WORDS_WIDGET_WORD_TEXT = "com.lolaspeak.lolaspeak.DAILY_WORDS_WIDGET_WORD_TEXT";
    private final String DAILY_WORDS_WIDGET_WORD_TRANSLATION = "com.lolaspeak.lolaspeak.DAILY_WORDS_WIDGET_WORD_TRANSLATION";
    private final String DAILY_WORDS_WIDGET_WORD_DESCRIPTION = "com.lolaspeak.lolaspeak.DAILY_WORDS_WIDGET_WORD_DESCRIPTION";
    private final String DAILY_WORDS_WIDGET_STREAKS_COUNT = "com.lolaspeak.lolaspeak.DAILY_WORDS_WIDGET_STREAKS_COUNT";
    private final String DAILY_WORDS_WIDGET_TODAY_STREAK_ACTIVATED = "com.lolaspeak.lolaspeak.DAILY_WORDS_WIDGET_TODAY_STREAK_ACTIVATED";
    private final String DAILY_WORDS_WIDGET_MODAL_SHOWN = "com.lolaspeak.lolaspeak.DAILY_WORDS_WIDGET_MODAL_SHOWN";
    private final String WORDS_PRACTICE_COUNT = "com.lolaspeak.lolaspeak.WORDS_PRACTICE_COUNT";
    private final String PHRASES_TAP_AND_SPEAK_TOOLTIP_SHOWN = "com.lolaspeak.lolaspeak.PHRASES_TAP_AND_SPEAK_TOOLTIP_SHOWN";
    private final String PHRASES_SECOND_PHRASE_TOOLTIPS_SHOWN = "com.lolaspeak.lolaspeak.PHRASES_SECOND_PHRASE_TOOLTIPS_SHOWN";
    private final String PHRASES_FIRST_RESULT_TOOLTIPS_SHOWN = "com.lolaspeak.lolaspeak.PHRASES_FIRST_RESULT_TOOLTIPS_SHOWN";
    private final String PHRASES_REPLAY_BUTTON_TOOLTIP_SHOWN = "com.lolaspeak.lolaspeak.PHRASES_REPLAY_BUTTON_TOOLTIP_SHOWN";
    private final String WORDS_START_BUTTON_TOOLTIP_SHOWN = "com.lolaspeak.lolaspeak.WORDS_START_BUTTON_TOOLTIP_SHOWN";
    private final String WORDS_IN_PROGRESS_TOOLTIPS_SHOWN = "com.lolaspeak.lolaspeak.WORDS_IN_PROGRESS_TOOLTIPS_SHOWN";
    private final String WORDS_LEARNED_TOOLTIPS_SHOWN = "com.lolaspeak.lolaspeak.WORDS_LEARNED_TOOLTIPS_SHOWN";
    private final String WORDS_TO_LEARN_TOOLTIPS_SHOWN = "com.lolaspeak.lolaspeak.WORDS_TO_LEARN_TOOLTIPS_SHOWN";
    private final String WORDS_LIST_REVIEW_BUTTON_TOOLTIP_SHOWN = "com.lolaspeak.lolaspeak.WORDS_LIST_REVIEW_BUTTON_TOOLTIP_SHOWN";
    private final String TIPS_SLOW_DOWN_TOOLTIP_SHOWN = "com.lolaspeak.lolaspeak.TIPS_SLOW_DOWN_TOOLTIP_SHOWN";
    private final String PRACTICE_MODE_TOOLTIP_SHOWN = "com.lolaspeak.lolaspeak.PRACTICE_MODE_TOOLTIP_SHOWN";
    private final String ONBOARDING_MIC_TOOLTIP_SHOWN = "com.lolaspeak.lolaspeak.ONBOARDING_MIC_TOOLTIP_SHOWN";
    private final String FREE_SPEAKING_TOOLTIPS_SHOWN = "com.lolaspeak.lolaspeak.FREE_SPEAKING_TOOLTIPS_SHOWN";
    private final String CHAT_DIFFICULTY_TOOLTIP_SHOWN = "com.lolaspeak.lolaspeak.CHAT_DIFFICULTY_TOOLTIP_SHOWN";
    private final String GIFT_PROMO_VIEWED = "com.lolaspeak.lolaspeak.GIFT_PROMO_VIEWED";
    private final String IS_VOCABULARY_TEST_STARTED = "com.lolaspeak.lolaspeak.IS_VOCABULARY_TEST_STARTED";
    private final String STUDY_BUDDY_FEEDBACK_SHOWN = "com.lolaspeak.lolaspeak.STUDY_BUDDY_FEEDBACK_SHOWN";
    private final String REVIEW_ACCOUNT_EMAIL = "com.lolaspeak.lolaspeak.REVIEW_ACCOUNT_EMAIL";
    private final String GRAMMAR_FEEDBACK_SHOWN = "com.lolaspeak.lolaspeak.GRAMMAR_FEEDBACK_SHOWN";
    private final String GRAMMAR_FIRST_LOAD_TOOLTIP_SHOWN = "com.lolaspeak.lolaspeak.GRAMMAR_FIRST_LOAD_TOOLTIP_SHOWN";
    private final String WEB_OR_FAMILY_CONGRATULATION_SHOWN = "com.lolaspeak.lolaspeak.WEB_OR_FAMILY_CONGRATULATION_SHOWN";
    private final String SPEAK_GENERATE_CUSTOM_PRACTICE_TOOLTIP_SHOWN = "com.lolaspeak.lolaspeak.SPEAK_GENERATE_CUSTOM_PRACTICE_TOOLTIP_SHOWN";
    private final String SPEAK_SEARCH_MODAL_GENERATE_PRACTICE_TOOLTIP_SHOWN = "com.lolaspeak.lolaspeak.SPEAK_SEARCH_MODAL_GENERATE_PRACTICE_TOOLTIP_SHOWN";
    private final String SPEAK_SEARCH_MODAL_SELECT_PRACTICE_TYPE_TOOLTIP_SHOWN = "com.lolaspeak.lolaspeak.SPEAK_SEARCH_MODAL_SELECT_PRACTICE_TYPE_TOOLTIP_SHOWN";

    protected LocalStorage(Context context) {
        this.sharedPref = context.getSharedPreferences(context.getPackageName(), 0);
    }

    public static LocalStorageInput createInstance(Context context) {
        return new LocalStorage(context);
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public void setLastLaunchTimeMillis(long j) {
        SharedPreferences.Editor edit = this.sharedPref.edit();
        edit.putLong("com.lolaspeak.lolaspeak.LAST_LAUNCH_TIME_MILLIS_FLAG", j);
        edit.apply();
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public long getLastLaunchTimeMillis() {
        return this.sharedPref.getLong("com.lolaspeak.lolaspeak.LAST_LAUNCH_TIME_MILLIS_FLAG", 0L);
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public void setEmailLinkAuthorization(String str) {
        SharedPreferences.Editor edit = this.sharedPref.edit();
        edit.putString("com.lolaspeak.lolaspeak.email-link", str);
        edit.apply();
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public String getEmailLinkAuthorization() {
        return this.sharedPref.getString("com.lolaspeak.lolaspeak.email-link", "");
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public String getCurrentLanguage() {
        return this.sharedPref.getString("com.lolaspeak.lolaspeak.CURRENT_LANGUAGE_FLAG", "");
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public void setCurrentLanguage(String str) {
        SharedPreferences.Editor edit = this.sharedPref.edit();
        edit.putString("com.lolaspeak.lolaspeak.CURRENT_LANGUAGE_FLAG", str);
        edit.apply();
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public String getCurrentLanguageName() {
        return this.sharedPref.getString("com.lolaspeak.lolaspeak.CURRENT_LANGUAGE_NAME_FLAG", "");
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public void setCurrentLanguageName(String str) {
        SharedPreferences.Editor edit = this.sharedPref.edit();
        edit.putString("com.lolaspeak.lolaspeak.CURRENT_LANGUAGE_NAME_FLAG", str);
        edit.apply();
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public String getSecondLanguage() {
        return this.sharedPref.getString("com.lolaspeak.lolaspeak.SECOND_LANGUAGE_FLAG", "");
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public void setSecondLanguage(String str) {
        SharedPreferences.Editor edit = this.sharedPref.edit();
        edit.putString("com.lolaspeak.lolaspeak.SECOND_LANGUAGE_FLAG", str);
        edit.apply();
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public String getSecondLanguageName() {
        return this.sharedPref.getString("com.lolaspeak.lolaspeak.SECOND_LANGUAGE_NAME_FLAG", "");
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public void setSecondLanguageName(String str) {
        SharedPreferences.Editor edit = this.sharedPref.edit();
        edit.putString("com.lolaspeak.lolaspeak.SECOND_LANGUAGE_NAME_FLAG", str);
        edit.apply();
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public void setSecondLanguageWordsShown(String str, boolean z) {
        SharedPreferences.Editor edit = this.sharedPref.edit();
        edit.putBoolean("com.lolaspeak.lolaspeak.SECOND_LANGUAGE_WORDS_SHOWN_FLAG" + str, z);
        edit.apply();
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public boolean getSecondLanguageWordsShown(String str) {
        return this.sharedPref.getBoolean("com.lolaspeak.lolaspeak.SECOND_LANGUAGE_WORDS_SHOWN_FLAG" + str, false);
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public void setSecondLanguageGuidedSpeakingShown(String str, boolean z) {
        SharedPreferences.Editor edit = this.sharedPref.edit();
        edit.putBoolean("com.lolaspeak.lolaspeak.SECOND_LANGUAGE_GUIDED_SPEAKING_SHOWN_FLAG" + str, z);
        edit.apply();
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public boolean getSecondLanguageGuidedSpeakingShown(String str) {
        return this.sharedPref.getBoolean("com.lolaspeak.lolaspeak.SECOND_LANGUAGE_GUIDED_SPEAKING_SHOWN_FLAG" + str, false);
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public void setSecondLanguageStudyBuddyShown(String str, boolean z) {
        SharedPreferences.Editor edit = this.sharedPref.edit();
        edit.putBoolean("com.lolaspeak.lolaspeak.SECOND_LANGUAGE_STUDY_BUDDY_SHOWN_FLAG" + str, z);
        edit.apply();
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public boolean getSecondLanguageStudyBuddyShown(String str) {
        return this.sharedPref.getBoolean("com.lolaspeak.lolaspeak.SECOND_LANGUAGE_STUDY_BUDDY_SHOWN_FLAG" + str, false);
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public void setSecondLanguageGrammarShown(String str, boolean z) {
        SharedPreferences.Editor edit = this.sharedPref.edit();
        edit.putBoolean("com.lolaspeak.lolaspeak.SECOND_LANGUAGE_GRAMMAR_SHOWN_FLAG" + str, z);
        edit.apply();
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public boolean getSecondLanguageGrammarShown(String str) {
        return this.sharedPref.getBoolean("com.lolaspeak.lolaspeak.SECOND_LANGUAGE_GRAMMAR_SHOWN_FLAG" + str, false);
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public void setReviewed() {
        SharedPreferences.Editor edit = this.sharedPref.edit();
        edit.putBoolean("com.lolaspeak.lolaspeak.reviewd", true);
        edit.apply();
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public boolean reviewIsNeeded() {
        if (getReviewed()) {
            return false;
        }
        int reviewRequestedCount = reviewRequestedCount();
        incrementRequestsCount(reviewRequestedCount);
        return ((reviewRequestedCount + (-1)) % 10 == 0 && reviewRequestedCount != 1) || reviewRequestedCount == 2;
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public void setSubtitlesEnabled(boolean z) {
        SharedPreferences.Editor edit = this.sharedPref.edit();
        edit.putBoolean("com.lolaspeak.lolaspeak.subtitles-enabled", z);
        edit.apply();
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public boolean subtitlesEnabled() {
        return this.sharedPref.getBoolean("com.lolaspeak.lolaspeak.subtitles-enabled", true);
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public void setTranslationsEnabled(boolean z) {
        SharedPreferences.Editor edit = this.sharedPref.edit();
        edit.putBoolean("com.lolaspeak.lolaspeak.translations-enabled", z);
        edit.apply();
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public boolean translationsEnabled() {
        return this.sharedPref.getBoolean("com.lolaspeak.lolaspeak.translations-enabled", true);
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public void setOnboardingVideoCompleted(boolean z) {
        SharedPreferences.Editor edit = this.sharedPref.edit();
        edit.putBoolean("com.lolaspeak.lolaspeak.ONBOARDING_VIDEO_COMPLETED_FLAG", z);
        edit.apply();
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public boolean getOnboardingVideoCompleted() {
        return this.sharedPref.getBoolean("com.lolaspeak.lolaspeak.ONBOARDING_VIDEO_COMPLETED_FLAG", false);
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public void setDailyNotificationTime(DailyNotificationTime dailyNotificationTime) {
        SharedPreferences.Editor edit = this.sharedPref.edit();
        edit.putInt("com.lolaspeak.lolaspeak.daily-notification.hours", dailyNotificationTime.hours);
        edit.putInt("com.lolaspeak.lolaspeak.daily-notification.minutes", dailyNotificationTime.minutes);
        edit.apply();
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public DailyNotificationTime getDailyNotificationTime() {
        return new DailyNotificationTime(this.sharedPref.getInt("com.lolaspeak.lolaspeak.daily-notification.hours", 19), this.sharedPref.getInt("com.lolaspeak.lolaspeak.daily-notification.minutes", 0));
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public void setLastActivityDayMillis(long j) {
        SharedPreferences.Editor edit = this.sharedPref.edit();
        edit.putLong("com.lolaspeak.lolaspeak.LAST_ACTIVITY_DAY_MILLIS_FLAG", j);
        edit.apply();
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public long getLastActivityDayMillis() {
        return this.sharedPref.getLong("com.lolaspeak.lolaspeak.LAST_ACTIVITY_DAY_MILLIS_FLAG", 0L);
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public void setNotificationIsEnabled(boolean z) {
        SharedPreferences.Editor edit = this.sharedPref.edit();
        edit.putBoolean("com.lolaspeak.lolaspeak.NOTIFICATION_IS_ENABLED_FLAG", z);
        edit.apply();
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public boolean getNotificationIsEnabled() {
        return this.sharedPref.getBoolean("com.lolaspeak.lolaspeak.NOTIFICATION_IS_ENABLED_FLAG", false);
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public void setMoreAboutCourseShown(String str, String str2, boolean z) {
        SharedPreferences.Editor edit = this.sharedPref.edit();
        edit.putBoolean("com.lolaspeak.lolaspeak.MORE_ABOUT_COURSE_SHOWN" + str + str2, z);
        edit.apply();
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public boolean getMoreAboutCourseShown(String str, String str2) {
        return this.sharedPref.getBoolean("com.lolaspeak.lolaspeak.MORE_ABOUT_COURSE_SHOWN" + str + str2, false);
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public void setGiftNotificationShown(String str, boolean z) {
        SharedPreferences.Editor edit = this.sharedPref.edit();
        edit.putBoolean("com.lolaspeak.lolaspeak.GIFT_NOTIFICATION_SHOWN" + str, z);
        edit.apply();
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public boolean getGiftNotificationShown(String str) {
        return this.sharedPref.getBoolean("com.lolaspeak.lolaspeak.GIFT_NOTIFICATION_SHOWN" + str, false);
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public void setFreeSpeakingVoiceName(int i, String str) {
        SharedPreferences.Editor edit = this.sharedPref.edit();
        edit.putString("com.lolaspeak.lolaspeak.FREE_SPEAKING_VOICE_NAME" + i, str);
        edit.apply();
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public String getFreeSpeakingVoiceName(int i) {
        return this.sharedPref.getString("com.lolaspeak.lolaspeak.FREE_SPEAKING_VOICE_NAME" + i, ChatVoiceType.DEFAULT_VOICE_NAME);
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public void setOscarUnlockedShown(String str, boolean z) {
        SharedPreferences.Editor edit = this.sharedPref.edit();
        edit.putBoolean("com.lolaspeak.lolaspeak.OSCAR_UNLOCKED_SHOWN" + str, z);
        edit.apply();
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public boolean getOscarUnlockedShown(String str) {
        return this.sharedPref.getBoolean("com.lolaspeak.lolaspeak.OSCAR_UNLOCKED_SHOWN" + str, false);
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public void setOscarProgressShown(String str, boolean z) {
        SharedPreferences.Editor edit = this.sharedPref.edit();
        edit.putBoolean("com.lolaspeak.lolaspeak.OSCAR_PROGRESS_SHOWN" + str, z);
        edit.apply();
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public boolean getOscarProgressShown(String str) {
        return this.sharedPref.getBoolean("com.lolaspeak.lolaspeak.OSCAR_PROGRESS_SHOWN" + str, false);
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public void setUserSessionDuration(int i) {
        SharedPreferences.Editor edit = this.sharedPref.edit();
        edit.putInt("com.lolaspeak.lolaspeak.USER_SESSION_DURATION", i);
        edit.apply();
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public int getUserSessionDuration() {
        return this.sharedPref.getInt("com.lolaspeak.lolaspeak.USER_SESSION_DURATION", 0);
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public void setUserSessionStartTime(long j) {
        SharedPreferences.Editor edit = this.sharedPref.edit();
        edit.putLong("com.lolaspeak.lolaspeak.USER_SESSION_START_TIME", j);
        edit.apply();
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public long getUserSessionStartTime() {
        return this.sharedPref.getLong("com.lolaspeak.lolaspeak.USER_SESSION_START_TIME", 0L);
    }

    private boolean getReviewed() {
        return this.sharedPref.getBoolean("com.lolaspeak.lolaspeak.reviewd", false);
    }

    private int reviewRequestedCount() {
        return this.sharedPref.getInt("com.lolaspeak.lolaspeak.request-count", 0);
    }

    private void incrementRequestsCount(int i) {
        SharedPreferences.Editor edit = this.sharedPref.edit();
        edit.putInt("com.lolaspeak.lolaspeak.request-count", i + 1);
        edit.apply();
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public void setCurrentPracticeMode(PracticeMode practiceMode) {
        SharedPreferences.Editor edit = this.sharedPref.edit();
        edit.putString("com.lolaspeak.lolaspeak.CURRENT_PRACTICE_MODE", practiceMode.toString());
        edit.apply();
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public PracticeMode getCurrentPracticeMode() {
        return PracticeMode.valueOf(this.sharedPref.getString("com.lolaspeak.lolaspeak.CURRENT_PRACTICE_MODE", PracticeMode.READ_SPEAK.toString()));
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public void setShufflePracticeMode(boolean z) {
        SharedPreferences.Editor edit = this.sharedPref.edit();
        edit.putBoolean("com.lolaspeak.lolaspeak.SHUFFLE_PRACTICE_MODE", z);
        edit.apply();
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public boolean getShufflePracticeMode() {
        return this.sharedPref.getBoolean("com.lolaspeak.lolaspeak.SHUFFLE_PRACTICE_MODE", true);
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public void setTooFastWizardShowsCount(String str, int i) {
        SharedPreferences.Editor edit = this.sharedPref.edit();
        edit.putInt("com.lolaspeak.lolaspeak.TOO_FAST_WIZARD_SHOWS_COUNT" + str, i);
        edit.apply();
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public int getTooFastWizardShowsCount(String str) {
        return this.sharedPref.getInt("com.lolaspeak.lolaspeak.TOO_FAST_WIZARD_SHOWS_COUNT" + str, 0);
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public void setUnrecognizedPhrasesCount(String str, int i) {
        SharedPreferences.Editor edit = this.sharedPref.edit();
        edit.putInt("com.lolaspeak.lolaspeak.TOO_FAST_WIZARD_PHRASES_COUNT" + str, i);
        edit.apply();
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public int getUnrecognizedPhrasesCount(String str) {
        return this.sharedPref.getInt("com.lolaspeak.lolaspeak.TOO_FAST_WIZARD_PHRASES_COUNT" + str, 0);
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public void setOneOffUserFeedbackShown(String str, boolean z) {
        SharedPreferences.Editor edit = this.sharedPref.edit();
        edit.putBoolean("com.lolaspeak.lolaspeak.ONE_OFF_USER_FEEDBACK_SHOWN" + str, z);
        edit.apply();
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public boolean getOneOffUserFeedbackShown(String str) {
        return this.sharedPref.getBoolean("com.lolaspeak.lolaspeak.ONE_OFF_USER_FEEDBACK_SHOWN" + str, false);
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public void setCourseUserFeedbackShown(String str, String str2, boolean z) {
        SharedPreferences.Editor edit = this.sharedPref.edit();
        edit.putBoolean("com.lolaspeak.lolaspeak.COURSE_USER_FEEDBACK_SHOWN" + str + str2, z);
        edit.apply();
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public boolean getCourseUserFeedbackShown(String str, String str2) {
        return this.sharedPref.getBoolean("com.lolaspeak.lolaspeak.COURSE_USER_FEEDBACK_SHOWN" + str + str2, false);
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public void setFirstWordsFeedbackShown(String str, boolean z) {
        SharedPreferences.Editor edit = this.sharedPref.edit();
        edit.putBoolean("com.lolaspeak.lolaspeak.FIRST_WORDS_FEEDBACK_SHOWN" + str, z);
        edit.apply();
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public boolean getFirstWordsFeedbackShown(String str) {
        return this.sharedPref.getBoolean("com.lolaspeak.lolaspeak.FIRST_WORDS_FEEDBACK_SHOWN" + str, false);
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public void setFreeSpeakingFeedbackShown(String str, boolean z) {
        SharedPreferences.Editor edit = this.sharedPref.edit();
        edit.putBoolean("com.lolaspeak.lolaspeak.FREE_SPEAKING_FEEDBACK_SHOWN" + str, z);
        edit.apply();
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public boolean getFreeSpeakingFeedbackShown(String str) {
        return this.sharedPref.getBoolean("com.lolaspeak.lolaspeak.FREE_SPEAKING_FEEDBACK_SHOWN" + str, false);
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public void setIsBeginnerModel(boolean z) {
        SharedPreferences.Editor edit = this.sharedPref.edit();
        edit.putBoolean("com.lolaspeak.lolaspeak.IS_BEGINNER_MODEL", z);
        edit.apply();
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public boolean getIsBeginnerModel() {
        return this.sharedPref.getBoolean("com.lolaspeak.lolaspeak.IS_BEGINNER_MODEL", true);
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public void setPronunciationDifficultyWizardShown(String str, boolean z) {
        SharedPreferences.Editor edit = this.sharedPref.edit();
        edit.putBoolean("com.lolaspeak.lolaspeak.PRONUNCIATION_DIFFICULTY_WIZARD_SHOWN" + str, z);
        edit.apply();
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public boolean getPronunciationDifficultyWizardShown(String str) {
        return this.sharedPref.getBoolean("com.lolaspeak.lolaspeak.PRONUNCIATION_DIFFICULTY_WIZARD_SHOWN" + str, false);
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public void setTokenForUserIdChanging(String str) {
        SharedPreferences.Editor edit = this.sharedPref.edit();
        edit.putString("com.lolaspeak.lolaspeak.TOKEN_FOR_USER_ID_CHANGING", str);
        edit.apply();
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public String getTokenForUserIdChanging() {
        return this.sharedPref.getString("com.lolaspeak.lolaspeak.TOKEN_FOR_USER_ID_CHANGING", "");
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public void setCurrentIconId(int i) {
        SharedPreferences.Editor edit = this.sharedPref.edit();
        edit.putInt("com.lolaspeak.lolaspeak.CURRENT_ICON_ID", i);
        edit.apply();
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public int getCurrentIconId() {
        return this.sharedPref.getInt("com.lolaspeak.lolaspeak.CURRENT_ICON_ID", -1);
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public void setChatMessagePlaybackSpeed(ChatMessagePlaybackSpeed chatMessagePlaybackSpeed) {
        SharedPreferences.Editor edit = this.sharedPref.edit();
        edit.putString("com.lolaspeak.lolaspeak.CHAT_VIDEO_PLAYBACK_SPEED", chatMessagePlaybackSpeed.toString());
        edit.apply();
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public ChatMessagePlaybackSpeed getChatMessagePlaybackSpeed() {
        return ChatMessagePlaybackSpeed.valueOf(this.sharedPref.getString("com.lolaspeak.lolaspeak.CHAT_VIDEO_PLAYBACK_SPEED", ChatMessagePlaybackSpeed.NORMAL.toString()));
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public void setSelectedChatDifficulty(ChatDifficulty chatDifficulty) {
        SharedPreferences.Editor edit = this.sharedPref.edit();
        edit.putString("com.lolaspeak.lolaspeak.SELECTED_CHAT_DIFFICULTY", chatDifficulty.toString());
        edit.apply();
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public ChatDifficulty getSelectedChatDifficulty() {
        try {
            return ChatDifficulty.valueOf(this.sharedPref.getString("com.lolaspeak.lolaspeak.SELECTED_CHAT_DIFFICULTY", ChatDifficulty.BEGINNER.toString()));
        } catch (Exception unused) {
            return ChatDifficulty.BEGINNER;
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public void setChallengeNotificationsScreenShown(boolean z) {
        SharedPreferences.Editor edit = this.sharedPref.edit();
        edit.putBoolean("com.lolaspeak.lolaspeak.CHALLENGE_NOTIFICATIONS_SCREEN_SHOWN", z);
        edit.apply();
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public boolean getChallengeNotificationsScreenShown() {
        return this.sharedPref.getBoolean("com.lolaspeak.lolaspeak.CHALLENGE_NOTIFICATIONS_SCREEN_SHOWN", false);
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public void setCurrentWordsSortKind(SortKind sortKind) {
        SharedPreferences.Editor edit = this.sharedPref.edit();
        edit.putString("com.lolaspeak.lolaspeak.CURRENT_WORDS_SORT_KIND", sortKind.toString());
        edit.apply();
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public SortKind getCurrentWordsSortKind() {
        try {
            return SortKind.valueOf(this.sharedPref.getString("com.lolaspeak.lolaspeak.CURRENT_WORDS_SORT_KIND", SortKind.CREATED_DESC.toString()));
        } catch (Exception unused) {
            return SortKind.CREATED_DESC;
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public void setChatsShowAudioOnly(String str, boolean z) {
        SharedPreferences.Editor edit = this.sharedPref.edit();
        edit.putBoolean("com.lolaspeak.lolaspeak.CHATS_SHOW_AUDIO_ONLY" + str, z);
        edit.apply();
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public boolean getChatsShowAudioOnly(String str) {
        return this.sharedPref.getBoolean("com.lolaspeak.lolaspeak.CHATS_SHOW_AUDIO_ONLY" + str, false);
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public void setDailyWordsWidgetWordId(int i) {
        SharedPreferences.Editor edit = this.sharedPref.edit();
        edit.putInt("com.lolaspeak.lolaspeak.DAILY_WORDS_WIDGET_WORD_ID", i);
        edit.apply();
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public int getDailyWordsWidgetWordId() {
        return this.sharedPref.getInt("com.lolaspeak.lolaspeak.DAILY_WORDS_WIDGET_WORD_ID", 0);
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public void setDailyWordsWidgetWordText(String str) {
        SharedPreferences.Editor edit = this.sharedPref.edit();
        edit.putString("com.lolaspeak.lolaspeak.DAILY_WORDS_WIDGET_WORD_TEXT", str);
        edit.apply();
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public String getDailyWordsWidgetWordText() {
        return this.sharedPref.getString("com.lolaspeak.lolaspeak.DAILY_WORDS_WIDGET_WORD_TEXT", "");
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public void setDailyWordsWidgetWordTranslation(String str) {
        SharedPreferences.Editor edit = this.sharedPref.edit();
        edit.putString("com.lolaspeak.lolaspeak.DAILY_WORDS_WIDGET_WORD_TRANSLATION", str);
        edit.apply();
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public String getDailyWordsWidgetWordTranslation() {
        return this.sharedPref.getString("com.lolaspeak.lolaspeak.DAILY_WORDS_WIDGET_WORD_TRANSLATION", "");
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public void setDailyWordsWidgetWordDescription(String str) {
        SharedPreferences.Editor edit = this.sharedPref.edit();
        edit.putString("com.lolaspeak.lolaspeak.DAILY_WORDS_WIDGET_WORD_DESCRIPTION", str);
        edit.apply();
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public String getDailyWordsWidgetWordDescription() {
        return this.sharedPref.getString("com.lolaspeak.lolaspeak.DAILY_WORDS_WIDGET_WORD_DESCRIPTION", "");
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public void setDailyWordsWidgetStreaksCount(int i) {
        SharedPreferences.Editor edit = this.sharedPref.edit();
        edit.putInt("com.lolaspeak.lolaspeak.DAILY_WORDS_WIDGET_STREAKS_COUNT", i);
        edit.apply();
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public int getDailyWordsWidgetStreaksCount() {
        return this.sharedPref.getInt("com.lolaspeak.lolaspeak.DAILY_WORDS_WIDGET_STREAKS_COUNT", 0);
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public void setDailyWordsWidgetTodayStreakActivated(Boolean bool) {
        SharedPreferences.Editor edit = this.sharedPref.edit();
        edit.putBoolean("com.lolaspeak.lolaspeak.DAILY_WORDS_WIDGET_TODAY_STREAK_ACTIVATED", bool.booleanValue());
        edit.apply();
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public Boolean getDailyWordsWidgetTodayStreakActivated() {
        return Boolean.valueOf(this.sharedPref.getBoolean("com.lolaspeak.lolaspeak.DAILY_WORDS_WIDGET_TODAY_STREAK_ACTIVATED", false));
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public void setDailyWordsWidgetModalShown(String str, int i, boolean z) {
        SharedPreferences.Editor edit = this.sharedPref.edit();
        edit.putBoolean("com.lolaspeak.lolaspeak.DAILY_WORDS_WIDGET_MODAL_SHOWN" + str + i, z);
        edit.apply();
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public boolean getDailyWordsWidgetModalShown(String str, int i) {
        return this.sharedPref.getBoolean("com.lolaspeak.lolaspeak.DAILY_WORDS_WIDGET_MODAL_SHOWN" + str + i, false);
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public void setWordsPracticeCount(String str, int i) {
        SharedPreferences.Editor edit = this.sharedPref.edit();
        edit.putInt("com.lolaspeak.lolaspeak.WORDS_PRACTICE_COUNT" + str, i);
        edit.apply();
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public int getWordsPracticeCount(String str) {
        return this.sharedPref.getInt("com.lolaspeak.lolaspeak.WORDS_PRACTICE_COUNT" + str, 0);
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public void setPhrasesTapAndSpeakTooltipShown(String str, boolean z) {
        SharedPreferences.Editor edit = this.sharedPref.edit();
        edit.putBoolean("com.lolaspeak.lolaspeak.PHRASES_TAP_AND_SPEAK_TOOLTIP_SHOWN" + str, z);
        edit.apply();
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public boolean getPhrasesTapAndSpeakTooltipShown(String str) {
        return this.sharedPref.getBoolean("com.lolaspeak.lolaspeak.PHRASES_TAP_AND_SPEAK_TOOLTIP_SHOWN" + str, false);
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public void setPhrasesSecondPhraseTooltipsShown(String str, boolean z) {
        SharedPreferences.Editor edit = this.sharedPref.edit();
        edit.putBoolean("com.lolaspeak.lolaspeak.PHRASES_SECOND_PHRASE_TOOLTIPS_SHOWN" + str, z);
        edit.apply();
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public boolean getPhrasesSecondPhraseTooltipsShown(String str) {
        return this.sharedPref.getBoolean("com.lolaspeak.lolaspeak.PHRASES_SECOND_PHRASE_TOOLTIPS_SHOWN" + str, false);
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public void setPhrasesFirstResultTooltipsShown(String str, boolean z) {
        SharedPreferences.Editor edit = this.sharedPref.edit();
        edit.putBoolean("com.lolaspeak.lolaspeak.PHRASES_FIRST_RESULT_TOOLTIPS_SHOWN" + str, z);
        edit.apply();
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public boolean getPhrasesFirstResultTooltipsShown(String str) {
        return this.sharedPref.getBoolean("com.lolaspeak.lolaspeak.PHRASES_FIRST_RESULT_TOOLTIPS_SHOWN" + str, false);
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public void setPhrasesReplayButtonTooltipShown(String str, boolean z) {
        SharedPreferences.Editor edit = this.sharedPref.edit();
        edit.putBoolean("com.lolaspeak.lolaspeak.PHRASES_REPLAY_BUTTON_TOOLTIP_SHOWN" + str, z);
        edit.apply();
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public boolean getPhrasesReplayButtonTooltipShown(String str) {
        return this.sharedPref.getBoolean("com.lolaspeak.lolaspeak.PHRASES_REPLAY_BUTTON_TOOLTIP_SHOWN" + str, false);
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public void setWordsStartButtonTooltipShown(String str, boolean z) {
        SharedPreferences.Editor edit = this.sharedPref.edit();
        edit.putBoolean("com.lolaspeak.lolaspeak.WORDS_START_BUTTON_TOOLTIP_SHOWN" + str, z);
        edit.apply();
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public boolean getWordsStartButtonTooltipShown(String str) {
        return this.sharedPref.getBoolean("com.lolaspeak.lolaspeak.WORDS_START_BUTTON_TOOLTIP_SHOWN" + str, false);
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public void setWordsInProgressTooltipsShown(String str, boolean z) {
        SharedPreferences.Editor edit = this.sharedPref.edit();
        edit.putBoolean("com.lolaspeak.lolaspeak.WORDS_IN_PROGRESS_TOOLTIPS_SHOWN" + str, z);
        edit.apply();
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public boolean getWordsInProgressTooltipsShown(String str) {
        return this.sharedPref.getBoolean("com.lolaspeak.lolaspeak.WORDS_IN_PROGRESS_TOOLTIPS_SHOWN" + str, false);
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public void setWordsLearnedTooltipsShown(String str, boolean z) {
        SharedPreferences.Editor edit = this.sharedPref.edit();
        edit.putBoolean("com.lolaspeak.lolaspeak.WORDS_LEARNED_TOOLTIPS_SHOWN" + str, z);
        edit.apply();
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public boolean getWordsLearnedTooltipsShown(String str) {
        return this.sharedPref.getBoolean("com.lolaspeak.lolaspeak.WORDS_LEARNED_TOOLTIPS_SHOWN" + str, false);
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public void setWordsToLearnTooltipsShown(String str, boolean z) {
        SharedPreferences.Editor edit = this.sharedPref.edit();
        edit.putBoolean("com.lolaspeak.lolaspeak.WORDS_TO_LEARN_TOOLTIPS_SHOWN" + str, z);
        edit.apply();
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public boolean getWordsToLearnTooltipsShown(String str) {
        return this.sharedPref.getBoolean("com.lolaspeak.lolaspeak.WORDS_TO_LEARN_TOOLTIPS_SHOWN" + str, false);
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public void setWordsListReviewButtonTooltipShown(String str, boolean z) {
        SharedPreferences.Editor edit = this.sharedPref.edit();
        edit.putBoolean("com.lolaspeak.lolaspeak.WORDS_LIST_REVIEW_BUTTON_TOOLTIP_SHOWN" + str, z);
        edit.apply();
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public boolean getIsVocabularyTestStarted(String str) {
        return this.sharedPref.getBoolean("com.lolaspeak.lolaspeak.IS_VOCABULARY_TEST_STARTED" + str, false);
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public void setIsVocabularyTestStarted(String str, boolean z) {
        SharedPreferences.Editor edit = this.sharedPref.edit();
        edit.putBoolean("com.lolaspeak.lolaspeak.IS_VOCABULARY_TEST_STARTED" + str, z);
        edit.apply();
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public boolean getWordsListReviewButtonTooltipShown(String str) {
        return this.sharedPref.getBoolean("com.lolaspeak.lolaspeak.WORDS_LIST_REVIEW_BUTTON_TOOLTIP_SHOWN" + str, false);
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public void setTipsSlowDownTooltipShown(String str, boolean z) {
        SharedPreferences.Editor edit = this.sharedPref.edit();
        edit.putBoolean("com.lolaspeak.lolaspeak.TIPS_SLOW_DOWN_TOOLTIP_SHOWN" + str, z);
        edit.apply();
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public boolean getTipsSlowDownTooltipShown(String str) {
        return this.sharedPref.getBoolean("com.lolaspeak.lolaspeak.TIPS_SLOW_DOWN_TOOLTIP_SHOWN" + str, false);
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public void setPracticeModeTooltipShown(String str, boolean z) {
        SharedPreferences.Editor edit = this.sharedPref.edit();
        edit.putBoolean("com.lolaspeak.lolaspeak.PRACTICE_MODE_TOOLTIP_SHOWN" + str, z);
        edit.apply();
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public boolean getPracticeModeTooltipShown(String str) {
        return this.sharedPref.getBoolean("com.lolaspeak.lolaspeak.PRACTICE_MODE_TOOLTIP_SHOWN" + str, false);
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public void setOnboardingMicTooltipShown(String str, boolean z) {
        SharedPreferences.Editor edit = this.sharedPref.edit();
        edit.putBoolean("com.lolaspeak.lolaspeak.ONBOARDING_MIC_TOOLTIP_SHOWN" + str, z);
        edit.apply();
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public boolean getOnboardingMicTooltipShown(String str) {
        return this.sharedPref.getBoolean("com.lolaspeak.lolaspeak.ONBOARDING_MIC_TOOLTIP_SHOWN" + str, false);
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public void setFreeSpeakingTooltipsShown(String str, boolean z) {
        SharedPreferences.Editor edit = this.sharedPref.edit();
        edit.putBoolean("com.lolaspeak.lolaspeak.FREE_SPEAKING_TOOLTIPS_SHOWN" + str, z);
        edit.apply();
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public boolean getFreeSpeakingTooltipsShown(String str) {
        return this.sharedPref.getBoolean("com.lolaspeak.lolaspeak.FREE_SPEAKING_TOOLTIPS_SHOWN" + str, false);
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public void setChatDifficultyTooltipShown(String str, boolean z) {
        SharedPreferences.Editor edit = this.sharedPref.edit();
        edit.putBoolean("com.lolaspeak.lolaspeak.CHAT_DIFFICULTY_TOOLTIP_SHOWN" + str, z);
        edit.apply();
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public boolean getChatDifficultyTooltipShown(String str) {
        return this.sharedPref.getBoolean("com.lolaspeak.lolaspeak.CHAT_DIFFICULTY_TOOLTIP_SHOWN" + str, false);
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public void setGiftPromoViewed(String str, int i, boolean z) {
        SharedPreferences.Editor edit = this.sharedPref.edit();
        edit.putBoolean("com.lolaspeak.lolaspeak.GIFT_PROMO_VIEWED" + str + i, z);
        edit.apply();
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public boolean getGiftPromoViewed(String str, int i) {
        return this.sharedPref.getBoolean("com.lolaspeak.lolaspeak.GIFT_PROMO_VIEWED" + str + i, false);
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public void setStudyBuddyFeedbackShown(String str, boolean z) {
        SharedPreferences.Editor edit = this.sharedPref.edit();
        edit.putBoolean("com.lolaspeak.lolaspeak.STUDY_BUDDY_FEEDBACK_SHOWN" + str, z);
        edit.apply();
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public boolean getStudyBuddyFeedbackShown(String str) {
        return this.sharedPref.getBoolean("com.lolaspeak.lolaspeak.STUDY_BUDDY_FEEDBACK_SHOWN" + str, false);
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public void setGrammarFeedbackShown(String str, boolean z) {
        SharedPreferences.Editor edit = this.sharedPref.edit();
        edit.putBoolean("com.lolaspeak.lolaspeak.GRAMMAR_FEEDBACK_SHOWN" + str, z);
        edit.apply();
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public boolean getGrammarFeedbackShown(String str) {
        return this.sharedPref.getBoolean("com.lolaspeak.lolaspeak.GRAMMAR_FEEDBACK_SHOWN" + str, false);
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public void setReviewAccountEmail(String str) {
        SharedPreferences.Editor edit = this.sharedPref.edit();
        edit.putString("com.lolaspeak.lolaspeak.REVIEW_ACCOUNT_EMAIL", str);
        edit.apply();
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public String getReviewAccountEmail() {
        return this.sharedPref.getString("com.lolaspeak.lolaspeak.REVIEW_ACCOUNT_EMAIL", "");
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public void setGrammarFirstLoadTooltipShown(String str, boolean z) {
        SharedPreferences.Editor edit = this.sharedPref.edit();
        edit.putBoolean("com.lolaspeak.lolaspeak.GRAMMAR_FIRST_LOAD_TOOLTIP_SHOWN" + str, z);
        edit.apply();
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public boolean getGrammarFirstLoadTooltipShown(String str) {
        return this.sharedPref.getBoolean("com.lolaspeak.lolaspeak.GRAMMAR_FIRST_LOAD_TOOLTIP_SHOWN" + str, false);
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public void setWebOrFamilyCongratulationShown(String str, boolean z) {
        SharedPreferences.Editor edit = this.sharedPref.edit();
        edit.putBoolean("com.lolaspeak.lolaspeak.WEB_OR_FAMILY_CONGRATULATION_SHOWN" + str, z);
        edit.apply();
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public boolean getWebOrFamilyCongratulationShown(String str) {
        return this.sharedPref.getBoolean("com.lolaspeak.lolaspeak.WEB_OR_FAMILY_CONGRATULATION_SHOWN" + str, false);
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public void setSpeakGenerateCustomPracticeTooltipShown(String str, boolean z) {
        SharedPreferences.Editor edit = this.sharedPref.edit();
        edit.putBoolean("com.lolaspeak.lolaspeak.SPEAK_GENERATE_CUSTOM_PRACTICE_TOOLTIP_SHOWN" + str, z);
        edit.apply();
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public boolean getSpeakGenerateCustomPracticeTooltipShown(String str) {
        return this.sharedPref.getBoolean("com.lolaspeak.lolaspeak.SPEAK_GENERATE_CUSTOM_PRACTICE_TOOLTIP_SHOWN" + str, false);
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public void setSpeakSearchModalGeneratePracticeTooltipShown(String str, boolean z) {
        SharedPreferences.Editor edit = this.sharedPref.edit();
        edit.putBoolean("com.lolaspeak.lolaspeak.SPEAK_SEARCH_MODAL_GENERATE_PRACTICE_TOOLTIP_SHOWN" + str, z);
        edit.apply();
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public boolean getSpeakSearchModalGeneratePracticeTooltipShown(String str) {
        return this.sharedPref.getBoolean("com.lolaspeak.lolaspeak.SPEAK_SEARCH_MODAL_GENERATE_PRACTICE_TOOLTIP_SHOWN" + str, false);
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public void setSpeakSearchModalSelectPracticeTypeTooltipShown(String str, boolean z) {
        SharedPreferences.Editor edit = this.sharedPref.edit();
        edit.putBoolean("com.lolaspeak.lolaspeak.SPEAK_SEARCH_MODAL_SELECT_PRACTICE_TYPE_TOOLTIP_SHOWN" + str, z);
        edit.apply();
    }

    @Override // com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
    public boolean getSpeakSearchModalSelectPracticeTypeTooltipShown(String str) {
        return this.sharedPref.getBoolean("com.lolaspeak.lolaspeak.SPEAK_SEARCH_MODAL_SELECT_PRACTICE_TYPE_TOOLTIP_SHOWN" + str, false);
    }
}
