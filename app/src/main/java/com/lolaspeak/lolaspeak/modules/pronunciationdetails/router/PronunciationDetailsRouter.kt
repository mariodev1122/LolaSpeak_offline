package com.lolaspeak.lolaspeak.modules.pronunciationdetails.router

import android.content.Intent
import androidx.activity.result.ActivityResultLauncher
import com.lolaspeak.lolaspeak.modules.pronunciationdetails.activity.PronunciationDetailsActivity
import com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivity
import com.lolaspeak.lolaspeak.modules.tips.model.TipsSource
import com.lolaspeak.lolaspeak.modules.wordscollectionlist.activity.WordsCollectionListActivity
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import java.lang.ref.WeakReference

class PronunciationDetailsRouter(
    private val activity: WeakReference<PronunciationDetailsActivity>,
) : PronunciationDetailsRouterInput {

    override fun close() {
        activity.get()?.finish()
    }

    override fun openSymbolWatchVideo(watchVideoId: Int) {
        activity.get()?.let { pronunciationDetailsActivity ->
            val intent = Intent(pronunciationDetailsActivity, TipsActivity::class.java).apply {
                putExtra("TIP_ID_EXTRA", watchVideoId)
                putExtra("ACTIVITY_SOURCE_EXTRA", Source.PRONUNCIATION_DETAILS)
                putExtra(TipsActivity.TIPS_SOURCE_EXTRA, TipsSource.WATCH_VIDEO)
            }
            pronunciationDetailsActivity.startActivity(intent)
        }
    }

    override fun openWordsCollectionSelector(launcher: ActivityResultLauncher<Intent>) {
        activity.get()?.let { pronunciationDetailsActivity ->
            val intent = Intent(pronunciationDetailsActivity, WordsCollectionListActivity::class.java).apply {
                putExtra("ACTIVITY_SOURCE_EXTRA", Source.PRONUNCIATION_DETAILS)
            }
            launcher.launch(intent)
        }
    }
}
