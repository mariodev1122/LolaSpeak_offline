package com.lolaspeak.lolaspeak.modules.words.router

import android.content.Intent
import androidx.activity.result.ActivityResultLauncher
import com.lolaspeak.lolaspeak.components.DailyWordsWidgetModal
import com.lolaspeak.lolaspeak.components.FiveStarRateModal
import com.lolaspeak.lolaspeak.modules.achievement.activity.AchievementActivity
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.feedback.fragment.FeedbackFragment
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind
import com.lolaspeak.lolaspeak.modules.languagetest.activity.LanguageTestActivity
import com.lolaspeak.lolaspeak.modules.leaderboardresult.activity.LeaderboardResultActivity
import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultData
import com.lolaspeak.lolaspeak.modules.main.activity.MainActivityInput
import com.lolaspeak.lolaspeak.modules.profile.activity.ProfileActivity
import com.lolaspeak.lolaspeak.modules.streakdaycompleted.activity.StreakDayCompletedActivity
import com.lolaspeak.lolaspeak.modules.words.fragment.WordsFragment
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.modules.wordscollectiondata.activity.WordsCollectionDataActivity
import com.lolaspeak.lolaspeak.modules.wordscollectionlist.activity.WordsCollectionListActivity
import com.lolaspeak.lolaspeak.modules.wordslist.activity.WordsListActivity
import com.lolaspeak.lolaspeak.modules.wordspractice.activity.WordsPracticeActivity
import com.lolaspeak.lolaspeak.modules.wordstolearn.activity.WordsToLearnActivity
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import java.lang.ref.WeakReference

class WordsRouter(
    private val fragment: WeakReference<WordsFragment>,
) : WordsRouterInput {

    override fun openProfile() {
        val wordsFragment = fragment.get() ?: return
        val intent = Intent(wordsFragment.activity, ProfileActivity::class.java)
        wordsFragment.activity?.startActivity(intent)
    }

    override fun openAchievement(achievement: AchievementItem, isNew: Boolean) {
        val activity = fragment.get()?.activity ?: return
        val intent = Intent(activity, AchievementActivity::class.java).apply {
            putExtra(AchievementActivity.ACHIEVEMENT_ITEM_EXTRA, achievement)
            putExtra(AchievementActivity.IS_NEW_ACHIEVEMENT_EXTRA, isNew)
        }
        activity.startActivity(intent)
    }

    override fun openStreakDayCompleted(streakProgress: StreakProgress) {
        val activity = fragment.get()?.activity ?: return
        val intent = Intent(activity, StreakDayCompletedActivity::class.java).apply {
            putExtra(StreakDayCompletedActivity.STREAK_PROGRESS_EXTRA, streakProgress)
        }
        activity.startActivity(intent)
    }

    override fun openPaywall(source: Source) {
        val mainActivityInput = fragment.get()?.activity as? MainActivityInput ?: return
        mainActivityInput.paywallRequestedFromChildFragment(source)
    }

    override fun openWordsList(
        wordsCollectionKind: WordsCollectionKind,
        packId: Int,
        packTitle: String,
        packCover: String,
        packEmoji: String,
        difficulty: String,
        wordsCount: Int,
    ) {
        val wordsFragment = fragment.get() ?: return
        val intent = Intent(wordsFragment.activity, WordsListActivity::class.java).apply {
            putExtra("ACTIVITY_SOURCE_EXTRA", Source.WORDS)
            putExtra("WORDS_COLLECTION_KIND_EXTRA", wordsCollectionKind)
            putExtra("PACK_ID_EXTRA", packId)
            putExtra("PACK_TITLE_EXTRA", packTitle)
            putExtra(WordsListActivity.PACK_ICON_EXTRA, packCover)
            putExtra("PACK_EMOJI_EXTRA", packEmoji)
            putExtra("DIFFICULTY_EXTRA", difficulty)
            putExtra("WORDS_COUNT_EXTRA", wordsCount)
        }
        wordsFragment.activity?.startActivity(intent)
    }

    override fun openWordsToLearn(launcher: ActivityResultLauncher<Intent>, useWordFromWidget: Boolean) {
        val wordsFragment = fragment.get() ?: return
        val intent = Intent(wordsFragment.activity, WordsToLearnActivity::class.java).apply {
            putExtra(WordsToLearnActivity.USE_WORD_FROM_WIDGET_EXTRA, useWordFromWidget)
        }
        launcher.launch(intent)
    }

    override fun openWordsPractice(
        launcher: ActivityResultLauncher<Intent>,
        wordsCollectionKind: WordsCollectionKind,
        selectedWords: List<Integer>,
        difficulty: String,
        wordsCount: Int,
    ) {
        val wordsFragment = fragment.get() ?: return
        val intent = Intent(wordsFragment.activity, WordsPracticeActivity::class.java).apply {
            putExtra("ACTIVITY_SOURCE_EXTRA", Source.WORDS)
            putExtra("WORDS_COLLECTION_KIND_EXTRA", wordsCollectionKind)
            putExtra("WORDS_TO_LEARN_EXTRA", selectedWords.map { it.toInt() }.toIntArray())
            putExtra("DIFFICULTY_EXTRA", difficulty)
            putExtra("WORDS_COUNT_EXTRA", wordsCount)
        }
        launcher.launch(intent)
    }

    override fun openFiveStarRateModal() {
        val wordsFragment = fragment.get() ?: return
        FiveStarRateModal.newInstance(
            showGratitude = true,
            journeyItemTypeSettingsMode = FiveStarRateModal.JourneyItemTypeSettingsMode.HIDDEN,
            journeyItemType = null,
        ).show(wordsFragment.childFragmentManager, FiveStarRateModal.TAG)
    }

    override fun openFirstWordsFeedbackModal() {
        val wordsFragment = fragment.get() ?: return
        FeedbackFragment.INSTANCE.newInstance(
            FeedbackDialogKind.FEEDBACK_WORDS,
            null,
            null,
            null,
            null,
            null,
            null,
            null,
            null,
            null,
            null,
            null,
        ).show(wordsFragment.parentFragmentManager, FeedbackFragment.TAG)
    }

    override fun openLanguageTest(launcher: ActivityResultLauncher<Intent>, startPracticeAfter: Boolean) {
        val wordsFragment = fragment.get() ?: return
        val intent = Intent(wordsFragment.activity, LanguageTestActivity::class.java).apply {
            putExtra(LanguageTestActivity.START_PRACTICE_AFTER_EXTRA, startPracticeAfter)
            putExtra(LanguageTestActivity.SHOW_PREPARE_SCREEN_EXTRA, true)
        }
        launcher.launch(intent)
    }

    override fun openDailyWordsWidgetModal() {
        val wordsFragment = fragment.get() ?: return
        DailyWordsWidgetModal.INSTANCE.newInstance(false)
            .show(wordsFragment.childFragmentManager, DailyWordsWidgetModal.TAG)
    }

    override fun openWordsCollectionList() {
        val wordsFragment = fragment.get() ?: return
        val intent = Intent(wordsFragment.activity, WordsCollectionListActivity::class.java).apply {
            putExtra("ACTIVITY_SOURCE_EXTRA", Source.WORDS)
        }
        wordsFragment.activity?.startActivity(intent)
    }

    override fun openWordsCollectionAdd() {
        val wordsFragment = fragment.get() ?: return
        val intent = Intent(wordsFragment.activity, WordsCollectionDataActivity::class.java)
        wordsFragment.activity?.startActivity(intent)
    }

    override fun openLeaderboardResult(data: LeaderboardResultData) {
        val wordsFragment = fragment.get() ?: return
        val intent = Intent(wordsFragment.activity, LeaderboardResultActivity::class.java).apply {
            putExtra(LeaderboardResultActivity.LEADERBOARD_RESULT_DATA_EXTRA, data)
        }
        wordsFragment.activity?.startActivity(intent)
    }

    override fun openGiftPurchaseScreen() {
        val mainActivityInput = fragment.get()?.activity as? MainActivityInput ?: return
        mainActivityInput.giftPurchaseRequestedFromChildFragment()
    }
}
