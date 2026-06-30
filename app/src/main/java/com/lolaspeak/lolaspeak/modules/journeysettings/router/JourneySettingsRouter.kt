package com.lolaspeak.lolaspeak.modules.journeysettings.router

import android.content.ClipData
import android.content.Intent
import android.net.Uri
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.LockedContentHint
import com.lolaspeak.lolaspeak.modules.journeysettings.activity.JourneySettingsActivity
import java.lang.ref.WeakReference

class JourneySettingsRouter(
    private val activity: WeakReference<JourneySettingsActivity>,
) : JourneySettingsRouterInput {

    override fun close() {
        activity.get()?.finish()
    }

    override fun openFutureContentHint() {
        activity.get()?.let { journeySettingsActivity ->
            LockedContentHint.INSTANCE.newInstance(
                R.drawable.ic_locked_content_glassy,
                R.string.screen_journey_locked_content_hint_text,
                0,
            ).show(journeySettingsActivity.supportFragmentManager, LockedContentHint.TAG)
        }
    }

    override fun openActivationCodeShare(imageUri: Uri, textToShare: String) {
        activity.get()?.let { journeySettingsActivity ->
            val intent = Intent(Intent.ACTION_SEND).apply {
                putExtra(Intent.EXTRA_STREAM, imageUri)
                putExtra(Intent.EXTRA_TEXT, textToShare)
                clipData = ClipData.newRawUri("", imageUri)
                type = "text/plain"
                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            }
            journeySettingsActivity.startActivity(
                Intent.createChooser(intent, journeySettingsActivity.getString(R.string.app_name)),
            )
        }
    }
}
