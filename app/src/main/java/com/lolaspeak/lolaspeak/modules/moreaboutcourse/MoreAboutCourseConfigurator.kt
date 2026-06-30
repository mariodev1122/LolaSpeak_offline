package com.lolaspeak.lolaspeak.modules.moreaboutcourse

import com.lolaspeak.lolaspeak.Application
import com.lolaspeak.lolaspeak.modules.moreaboutcourse.activity.MoreAboutCourseActivity
import com.lolaspeak.lolaspeak.modules.moreaboutcourse.interactor.MoreAboutCourseInteractor
import com.lolaspeak.lolaspeak.modules.moreaboutcourse.presenter.MoreAboutCoursePresenter
import com.lolaspeak.lolaspeak.modules.moreaboutcourse.router.MoreAboutCourseRouter
import com.lolaspeak.lolaspeak.networking.model.episodes.CourseData
import java.lang.ref.WeakReference

object MoreAboutCourseConfigurator {
    fun configure(activity: MoreAboutCourseActivity) {
        val moreAboutCourseRouter = MoreAboutCourseRouter(WeakReference(activity))
        val moreAboutCoursePresenter = MoreAboutCoursePresenter(WeakReference(activity))
        val application = activity.application as Application
        activity.configure(
            MoreAboutCourseInteractor(
                moreAboutCoursePresenter,
                getCourseData(activity),
                application.mixpanelAnalytics,
            ),
            moreAboutCourseRouter,
        )
    }

    private fun getCourseData(activity: MoreAboutCourseActivity): CourseData? {
        return activity.intent.getParcelableExtra(MoreAboutCourseActivity.COURSE_DATA_EXTRA)
    }
}
