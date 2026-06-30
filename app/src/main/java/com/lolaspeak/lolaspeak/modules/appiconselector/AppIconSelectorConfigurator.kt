package com.lolaspeak.lolaspeak.modules.appiconselector

import com.lolaspeak.lolaspeak.Application
import com.lolaspeak.lolaspeak.modules.appiconselector.fragment.AppIconSelectorFragment
import com.lolaspeak.lolaspeak.modules.appiconselector.interactor.AppIconSelectorInteractor
import com.lolaspeak.lolaspeak.modules.appiconselector.presenter.AppIconSelectorPresenter
import com.lolaspeak.lolaspeak.modules.appiconselector.router.AppIconSelectorRouter
import java.lang.ref.WeakReference

object AppIconSelectorConfigurator {
    fun configure(fragment: AppIconSelectorFragment) {
        val activity = fragment.activity ?: return
        val appIconSelectorRouter = AppIconSelectorRouter(WeakReference(fragment))
        val appIconSelectorPresenter = AppIconSelectorPresenter(WeakReference(fragment))
        val application = activity.application as Application
        fragment.configure(
            AppIconSelectorInteractor(
                appIconSelectorPresenter,
                application.localStorage,
                getLastAvailableIconNumber(fragment),
                application.mixpanelAnalytics,
            ),
            appIconSelectorRouter,
        )
    }

    private fun getLastAvailableIconNumber(fragment: AppIconSelectorFragment): Int {
        return fragment.arguments?.getInt(AppIconSelectorFragment.LAST_AVAILABLE_ICON_NUMBER_PARAM) ?: -1
    }
}
