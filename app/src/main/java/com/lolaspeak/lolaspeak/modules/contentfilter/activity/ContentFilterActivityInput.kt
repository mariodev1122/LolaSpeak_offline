package com.lolaspeak.lolaspeak.modules.contentfilter.activity

import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilter

interface ContentFilterActivityInput {

    fun close(): Unit
    fun closeWithResult(contentFilter: ContentFilter): Unit
    fun displayContentFilterItems(items: List<ContentFilter>): Unit
}
