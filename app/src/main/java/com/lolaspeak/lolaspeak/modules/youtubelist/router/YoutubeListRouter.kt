package com.lolaspeak.lolaspeak.modules.youtubelist.router

import android.content.Intent
import com.lolaspeak.lolaspeak.modules.youtubelist.activity.YoutubeListActivity
import com.lolaspeak.lolaspeak.modules.youtubevideo.activity.YoutubeVideoActivity
import com.lolaspeak.lolaspeak.networking.model.youtubevideo.YoutubeVideo
import java.lang.ref.WeakReference

class YoutubeListRouter(
    private val activity: WeakReference<YoutubeListActivity>,
) : YoutubeListRouterInput {

    override fun close() {
        activity.get()?.finish()
    }

    override fun openYoutubeVideo(youtubeVideo: YoutubeVideo) {
        val youtubeListActivity = activity.get() ?: return
        val intent = Intent(youtubeListActivity, YoutubeVideoActivity::class.java).apply {
            putExtra(YoutubeVideoActivity.VIDEO_ID_EXTRA, youtubeVideo.videoId)
            putExtra(YoutubeVideoActivity.VIDEO_COVER_EXTRA, youtubeVideo.image)
        }
        youtubeListActivity.startActivity(intent)
    }
}
