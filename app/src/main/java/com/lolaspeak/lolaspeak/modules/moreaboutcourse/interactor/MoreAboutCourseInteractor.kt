package com.lolaspeak.lolaspeak.modules.moreaboutcourse.interactor

import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel
import com.lolaspeak.lolaspeak.modules.moreaboutcourse.presenter.MoreAboutCoursePresenterInput
import com.lolaspeak.lolaspeak.networking.model.episodes.CourseData
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput

class MoreAboutCourseInteractor(
    private val presenter: MoreAboutCoursePresenterInput,
    private val courseData: CourseData?,
    private val mixpanelAnalytics: MixpanelAnalyticsInput,
) : MoreAboutCourseInteractorInput {

    override fun initialize() {
        val data = courseData ?: return
        val englishLevel = EnglishLevel.parse(data.englishLevel)
        mixpanelAnalytics.SPEAK_EXPERIENCES_COURSE_DETAILS(data.id)
        presenter.presentTitleImage(data.courseTitleImage_190_80.orEmpty())
        presenter.presentCourseDescription(data.description)
        presenter.presentBenefitsList(data.benefits)
        presenter.presentEnglishLevel(englishLevel)
        presenter.presentStatistics(
            data.courseStatsPhrasalVerbs,
            data.courseStatsAdvancedVocabulary,
            data.courseStatsSlang,
            data.courseStatsIdioms,
        )
    }

    override fun close() {
        presenter.close()
    }
}
