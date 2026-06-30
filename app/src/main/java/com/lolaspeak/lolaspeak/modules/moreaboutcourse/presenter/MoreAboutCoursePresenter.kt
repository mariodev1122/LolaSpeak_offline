package com.lolaspeak.lolaspeak.modules.moreaboutcourse.presenter

import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel
import com.lolaspeak.lolaspeak.modules.moreaboutcourse.activity.MoreAboutCourseActivityInput
import com.lolaspeak.lolaspeak.modules.moreaboutcourse.model.StatsItem
import com.lolaspeak.lolaspeak.networking.model.episodes.Benefit
import java.lang.ref.WeakReference

class MoreAboutCoursePresenter(
    private val activity: WeakReference<MoreAboutCourseActivityInput>,
) : MoreAboutCoursePresenterInput {

    override fun close() {
        activity.get()?.close()
    }

    override fun presentTitleImage(courseTitleImageUrl: String) {
        activity.get()?.setTitleImage(courseTitleImageUrl)
    }

    override fun presentCourseDescription(description: String) {
        activity.get()?.setCourseDescription(description)
    }

    override fun presentBenefitsList(benefits: List<Benefit>) {
        activity.get()?.setBenefitsData(benefits)
    }

    override fun presentEnglishLevel(englishLevel: EnglishLevel) {
        activity.get()?.setEnglishLevel(englishLevel)
    }

    override fun presentStatistics(courseStatsPhrasalVerbs: Int, courseStatsAdvancedVocabulary: Int, courseStatsSlang: Int, courseStatsIdioms: Int) {
        val maxValue = maxOf(
            courseStatsPhrasalVerbs,
            courseStatsAdvancedVocabulary,
            courseStatsSlang,
            courseStatsIdioms,
        ).toFloat()
        val scale = 100f
        val stats = listOf(
            StatsItem(
                R.string.screen_course_about_phrasal_verbs,
                R.drawable.background_progress_gradient_orange,
                courseStatsPhrasalVerbs,
                (courseStatsPhrasalVerbs / maxValue * scale).toInt(),
            ),
            StatsItem(
                R.string.screen_course_about_advanced_vocabulary,
                R.drawable.background_progress_gradient_blue,
                courseStatsAdvancedVocabulary,
                (courseStatsAdvancedVocabulary / maxValue * scale).toInt(),
            ),
            StatsItem(
                R.string.screen_course_about_slang,
                R.drawable.background_progress_gradient_green,
                courseStatsSlang,
                (courseStatsSlang / maxValue * scale).toInt(),
            ),
            StatsItem(
                R.string.screen_course_about_idioms,
                R.drawable.background_progress_gradient_pink,
                courseStatsIdioms,
                (courseStatsIdioms / maxValue * scale).toInt(),
            ),
        )
        activity.get()?.showCourseStats(stats)
    }

}
