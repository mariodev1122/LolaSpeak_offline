package com.lolaspeak.lolaspeak.modules.contentfilter.interactor

import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilter
import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilterKind
import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilterRequest
import com.lolaspeak.lolaspeak.modules.contentfilter.presenter.ContentFilterPresenterInput
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput

class ContentFilterInteractor(
    private val presenter: ContentFilterPresenterInput,
    private val mixpanelAnalytics: MixpanelAnalyticsInput,
    private val contentFilterRequest: ContentFilterRequest?,
) : ContentFilterInteractorInput {

    override fun initialize() {
        val request = contentFilterRequest ?: run {
            close()
            return
        }
        val items = when (request.kind) {
            ContentFilterKind.LEVEL -> getLevelItems()
            ContentFilterKind.CATEGORY -> getCategoryItems()
        }
        presenter.presentContentFilterItems(items)
    }

    private fun getCategoryItems(): List<ContentFilter> {
        val categories = contentFilterRequest?.categories ?: return emptyList()
        return categories.map { category ->
            ContentFilter(
                kind = ContentFilterKind.CATEGORY,
                id = category.id,
                categoryId = category.categoryId,
                titleText = category.title,
                titleResId = 0,
                imageUrl = category.image,
                imageResId = 0,
            )
        }
    }

    private fun getLevelItems(): List<ContentFilter> {
        return EnglishLevel.entries.map { level ->
            ContentFilter(
                kind = ContentFilterKind.LEVEL,
                id = level.name,
                categoryId = "",
                titleText = "",
                titleResId = level.titleResource,
                imageUrl = "",
                imageResId = level.imageResource,
            )
        }
    }

    override fun contentFilterSelected(contentFilter: ContentFilter) {
        presenter.closeWithResult(contentFilter)
    }

    override fun close() {
        presenter.close()
    }
}
