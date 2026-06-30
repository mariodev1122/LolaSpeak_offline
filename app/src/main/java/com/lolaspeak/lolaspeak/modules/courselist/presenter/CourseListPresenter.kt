package com.lolaspeak.lolaspeak.modules.courselist.presenter

import java.lang.ref.WeakReference
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.courselist.activity.CourseListActivityInput
import com.lolaspeak.lolaspeak.networking.model.speak.Course
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress

class CourseListPresenter(
    private val activity: WeakReference<CourseListActivityInput>,
) : CourseListPresenterInput {

    override fun close() {
        activity.get()?.close()
    }

    override fun presentCourse(courseId: Int) {
        activity.get()?.displayCourse(courseId)
    }

    override fun presentCourseList(courses: List<Course>) {
        activity.get()?.displayCourseList(courses)
    }

    override fun presentAchievement(achievement: AchievementItem) {
        activity.get()?.displayAchievement(achievement)
    }

    override fun presentStreakDayCompleted(streakProgress: StreakProgress) {
        activity.get()?.displayStreakDayCompleted(streakProgress)
    }
}
