package com.lolaspeak.lolaspeak.modules.shareimage

import com.lolaspeak.lolaspeak.modules.shareimage.activity.ShareImageActivity
import com.lolaspeak.lolaspeak.modules.shareimage.interactor.ShareImageInteractor
import com.lolaspeak.lolaspeak.modules.shareimage.presenter.ShareImagePresenter
import com.lolaspeak.lolaspeak.modules.shareimage.router.ShareImageRouter
import java.lang.ref.WeakReference

object ShareImageConfigurator {
    fun configure(activity: ShareImageActivity) {
        activity.configure(
            ShareImageInteractor(
                ShareImagePresenter(WeakReference(activity)),
                getImageUrl(activity),
                getStreakCount(activity),
            ),
            ShareImageRouter(WeakReference(activity)),
        )
    }

    private fun getImageUrl(activity: ShareImageActivity): String {
        return activity.intent.getStringExtra(ShareImageActivity.IMAGE_URL_EXTRA) ?: ""
    }

    private fun getStreakCount(activity: ShareImageActivity): String {
        return activity.intent.getStringExtra(ShareImageActivity.STREAK_COUNT_EXTRA) ?: ""
    }
}
