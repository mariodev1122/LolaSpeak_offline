package com.lolaspeak.lolaspeak.modules.pronunciation.router

import android.content.Intent
import androidx.activity.result.ActivityResultLauncher
import com.lolaspeak.lolaspeak.modules.favoritesadd.activity.FavoritesAddActivity
import com.lolaspeak.lolaspeak.modules.favoritesadd.model.FavoritesWordsAddedSource
import com.lolaspeak.lolaspeak.modules.feedback.fragment.FeedbackFragment
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind
import com.lolaspeak.lolaspeak.modules.feedback.model.IssueReportSource
import com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivity
import com.lolaspeak.lolaspeak.modules.pronunciationdetails.activity.PronunciationDetailsActivity
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.modules.wordscollectionlist.activity.WordsCollectionListActivity
import com.lolaspeak.lolaspeak.networking.model.pronunciation.TranscriptionElement
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import java.lang.ref.WeakReference

class PronunciationRouter(
    private val activity: WeakReference<PronunciationActivity>,
) : PronunciationRouterInput {

    override fun close() {
        activity.get()?.finish()
    }

    override fun openIssueReportModal(phraseId: Int) {
        activity.get()?.let { pronunciationActivity ->
            FeedbackFragment.INSTANCE.newInstance(
                FeedbackDialogKind.REPORT,
                null,
                null,
                null,
                IssueReportSource.PHRASES,
                phraseId,
                null,
                null,
                null,
                null,
                null,
                null,
            ).show(pronunciationActivity.supportFragmentManager, FeedbackFragment.TAG)
        }
    }

    override fun openPronunciationDetails(
        phraseText: String,
        phraseId: Int,
        phraseTranscription: String,
        pronunciationResults: List<Float>,
        sensitivity: Int,
        transcriptionElements: ArrayList<TranscriptionElement>,
    ) {
        activity.get()?.let { pronunciationActivity ->
            val intent = Intent(pronunciationActivity, PronunciationDetailsActivity::class.java).apply {
                putExtra("PHRASE_TEXT_EXTRA", phraseText)
                putExtra("PHRASE_ID_EXTRA", phraseId)
                putExtra(PronunciationDetailsActivity.TRANSCRIPTION_EXTRA, phraseTranscription)
                putExtra(PronunciationDetailsActivity.PRONUNCIATION_RESULTS_EXTRA, pronunciationResults.toFloatArray())
                putExtra(PronunciationDetailsActivity.SENSITIVITY_EXTRA, sensitivity)
                putParcelableArrayListExtra(PronunciationDetailsActivity.TRANSCRIPTION_ELEMENTS_EXTRA, transcriptionElements)
            }
            pronunciationActivity.startActivity(intent)
        }
    }

    override fun openFavoritesAdd(
        phraseId: Int,
        phraseText: String,
        translation: String,
        wordsAddedSource: FavoritesWordsAddedSource,
        packId: Int,
        episodeId: Int,
        wordsCollectionKind: WordsCollectionKind,
        wordsUserPackId: Int,
    ) {
        activity.get()?.let { pronunciationActivity ->
            val intent = Intent(pronunciationActivity, FavoritesAddActivity::class.java).apply {
                putExtra("PHRASE_ID_EXTRA", phraseId)
                putExtra("PHRASE_TEXT_EXTRA", phraseText)
                putExtra(FavoritesAddActivity.PHRASE_TRANSLATION_EXTRA, translation)
                putExtra(FavoritesAddActivity.WORDS_ADDED_SOURCE_EXTRA, wordsAddedSource)
                putExtra(FavoritesAddActivity.PRONUNCIATION_PACK_ID_EXTRA, packId)
                putExtra("EPISODE_ID_EXTRA", episodeId)
                putExtra("WORDS_COLLECTION_KIND_EXTRA", wordsCollectionKind)
                putExtra("WORDS_USER_PACK_ID_EXTRA", wordsUserPackId)
            }
            pronunciationActivity.startActivity(intent)
        }
    }

    override fun openWordsCollectionSelector(launcher: ActivityResultLauncher<Intent>) {
        activity.get()?.let { pronunciationActivity ->
            val intent = Intent(pronunciationActivity, WordsCollectionListActivity::class.java).apply {
                putExtra("ACTIVITY_SOURCE_EXTRA", Source.PRONUNCIATION)
            }
            launcher.launch(intent)
        }
    }
}
