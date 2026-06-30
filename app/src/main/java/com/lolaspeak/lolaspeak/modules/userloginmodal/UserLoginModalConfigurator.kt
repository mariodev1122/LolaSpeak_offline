package com.lolaspeak.lolaspeak.modules.userloginmodal

import com.lolaspeak.lolaspeak.Application
import com.lolaspeak.lolaspeak.modules.userloginmodal.fragment.UserLoginModalFragment
import com.lolaspeak.lolaspeak.modules.userloginmodal.interactor.UserLoginModalInteractor
import com.lolaspeak.lolaspeak.modules.userloginmodal.presenter.UserLoginModalPresenter
import com.lolaspeak.lolaspeak.modules.userloginmodal.router.UserLoginModalRouter
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigService
import java.lang.ref.WeakReference

object UserLoginModalConfigurator {
    fun configure(fragment: UserLoginModalFragment) {
        val activity = fragment.activity ?: return
        val application = activity.application as Application
        fragment.configure(
            UserLoginModalInteractor(
                UserLoginModalPresenter(WeakReference(fragment)),
                application.localStorage,
                RemoteConfigService(),
            ),
            UserLoginModalRouter(WeakReference(fragment)),
        )
    }
}
