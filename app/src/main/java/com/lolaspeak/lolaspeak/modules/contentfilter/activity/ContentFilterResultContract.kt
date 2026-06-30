package com.lolaspeak.lolaspeak.modules.contentfilter.activity

import android.content.Context
import android.content.Intent
import androidx.activity.result.contract.ActivityResultContract
import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilter
import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilterRequest

class ContentFilterResultContract :
    ActivityResultContract<ContentFilterRequest, ContentFilter?>() {

    override fun createIntent(context: Context, input: ContentFilterRequest): Intent =
        Intent(context, ContentFilterActivity::class.java).apply {
            putExtra(ContentFilterActivity.CONTENT_FILTER_REQUEST_EXTRA, input)
        }

    override fun parseResult(resultCode: Int, intent: Intent?): ContentFilter? {
        if (resultCode != android.app.Activity.RESULT_OK || intent == null) return null
        return intent.getParcelableExtra(ContentFilterActivity.CONTENT_FILTER_RESULT_EXTRA)
    }
}
