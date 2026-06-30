package com.lolaspeak.lolaspeak.modules.practice.router

import android.content.Intent
import androidx.activity.result.ActivityResultLauncher
import com.lolaspeak.lolaspeak.modules.favoritesadd.activity.FavoritesAddActivity
import com.lolaspeak.lolaspeak.modules.favoritesadd.model.FavoritesWordsAddedSource
import com.lolaspeak.lolaspeak.modules.feedback.fragment.FeedbackFragment
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind
import com.lolaspeak.lolaspeak.modules.feedback.model.IssueReportSource
import com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivity
import com.lolaspeak.lolaspeak.modules.reward.activity.RewardActivity
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.modules.wordscollectionlist.activity.WordsCollectionListActivity
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import java.lang.ref.WeakReference

class PracticeRouter(
    private val activity: WeakReference<PracticeActivity>,
) : PracticeRouterInput {

    override fun finishEpisode() {
        activity.get()?.finish()
    }

    override fun goToReward(
        launcher: ActivityResultLauncher<Intent>,
        episodeId: Int,
        episodeName: String,
        quality: Int,
        isOscarMode: Boolean,
        improveEpisodesPronunciation: Boolean,
        episodesCount: Int,
        finishedEpisodesCount: Int,
        courseTitle: String,
        pronunciationScore: Int,
        smoothness: Int,
        intonation: Int,
    ) {
        val practiceActivity = activity.get() ?: return
        val intent = Intent(practiceActivity, RewardActivity::class.java).apply {
            putExtra("EPISODE_ID_EXTRA", episodeId)
            putExtra("EPISODE_NAME_EXTRA", episodeName)
            putExtra("QUALITY_EXTRA", quality)
            putExtra(RewardActivity.IS_OSCAR_MODE_EXTRA, isOscarMode)
            putExtra("IMPROVE_EPISODES_PRONUNCIATION_EXTRA", improveEpisodesPronunciation)
            putExtra(RewardActivity.FINISHED_EPISODES_COUNT_EXTRA, finishedEpisodesCount)
            putExtra(RewardActivity.EPISODES_COUNT_EXTRA, episodesCount)
            putExtra(RewardActivity.COURSE_TITLE_EXTRA, courseTitle)
            putExtra("PRONUNCIATION_SCORE_EXTRA", pronunciationScore)
            putExtra(RewardActivity.SMOOTHNESS_EXTRA, smoothness)
            putExtra(RewardActivity.INTONATION_EXTRA, intonation)
        }
        launcher.launch(intent)
    }

    override fun openIssueReportModal(episodeId: Int) {
        val practiceActivity = activity.get() ?: return
        FeedbackFragment.INSTANCE.newInstance(
            FeedbackDialogKind.REPORT,
            null,
            null,
            null,
            IssueReportSource.EPISODES,
            episodeId,
            null,
            null,
            null,
            null,
            null,
            null,
        ).show(practiceActivity.supportFragmentManager, FeedbackFragment.TAG)
    }

    override fun openFavoritesScreen(
        launcher: ActivityResultLauncher<Intent>,
        phraseId: Int,
        phraseText: String,
        phraseTranslation: String,
        wordsAddedSource: FavoritesWordsAddedSource,
        episodeId: Int,
        courseName: String,
        wordsCollectionKind: WordsCollectionKind,
        wordsUserPackId: Int,
    ) {
        val practiceActivity = activity.get() ?: return
        val intent = Intent(practiceActivity, FavoritesAddActivity::class.java).apply {
            putExtra("PHRASE_ID_EXTRA", phraseId)
            putExtra("PHRASE_TEXT_EXTRA", phraseText)
            putExtra(FavoritesAddActivity.PHRASE_TRANSLATION_EXTRA, phraseTranslation)
            putExtra(FavoritesAddActivity.WORDS_ADDED_SOURCE_EXTRA, wordsAddedSource)
            putExtra("EPISODE_ID_EXTRA", episodeId)
            putExtra(FavoritesAddActivity.COURSE_NAME_EXTRA, courseName)
            putExtra("WORDS_COLLECTION_KIND_EXTRA", wordsCollectionKind)
            putExtra("WORDS_USER_PACK_ID_EXTRA", wordsUserPackId)
        }
        launcher.launch(intent)
    }

    override fun openWordsCollectionSelector(launcher: ActivityResultLauncher<Intent>) {
        val practiceActivity = activity.get() ?: return
        val intent = Intent(practiceActivity, WordsCollectionListActivity::class.java).apply {
            putExtra("ACTIVITY_SOURCE_EXTRA", Source.EPISODE)
        }
        launcher.launch(intent)
    }
}
