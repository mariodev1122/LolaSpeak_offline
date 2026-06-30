package com.lolaspeak.lolaspeak.modules.appiconselector.interactor

import com.lolaspeak.lolaspeak.modules.appiconselector.model.AppIcon
import com.lolaspeak.lolaspeak.modules.appiconselector.model.AppIconItem
import com.lolaspeak.lolaspeak.modules.appiconselector.model.AppIconSelectorHelper
import com.lolaspeak.lolaspeak.modules.appiconselector.presenter.AppIconSelectorPresenterInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput

class AppIconSelectorInteractor(
    private val presenter: AppIconSelectorPresenterInput,
    private val localStorage: LocalStorageInput,
    private val lastAvailableIconNumber: Int,
    private val mixpanelAnalytics: MixpanelAnalyticsInput,
) : AppIconSelectorInteractorInput {

    private var selectedIconId: Int = localStorage.currentIconId

    override fun initialize() {
        if (lastAvailableIconNumber == -1) {
            close()
        } else {
            presenter.presentIcons(getAppIconItems())
        }
    }

    private fun getAppIconItems(): List<AppIconItem> {
        return AppIconSelectorHelper.INSTANCE.getAvailableIcons(lastAvailableIconNumber).map { appIcon ->
            AppIconItem(appIcon, appIcon.id == selectedIconId)
        }
    }

    override fun applySelectedIcon() {
        if (selectedIconId != localStorage.currentIconId) {
            localStorage.currentIconId = selectedIconId
            mixpanelAnalytics.SETTINGS_CHANGED_ICON(selectedIconId)
            presenter.presentIconChange(selectedIconId)
            return
        }
        close()
    }

    override fun setSelectedIconId(iconId: Int) {
        selectedIconId = iconId
        presenter.presentIcons(getAppIconItems())
    }

    override fun close() {
        presenter.close()
    }
}
