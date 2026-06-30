package com.lolaspeak.lolaspeak.modules.estimatedresults.presenter

import com.lolaspeak.lolaspeak.R
import java.lang.ref.WeakReference
import com.lolaspeak.lolaspeak.modules.estimatedresults.activity.EstimatedResultsActivityInput
import com.lolaspeak.lolaspeak.modules.estimatedresults.model.EstimatedResultItem
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.PracticeGoal

class EstimatedResultsPresenter(
    private val activity: WeakReference<EstimatedResultsActivityInput>,
) : EstimatedResultsPresenterInput {

    override fun presentPaywall() {
        activity.get()?.displayPaywall()
    }

    override fun closeActivity() {
        activity.get()?.closeActivity()
    }

    override fun presentEstimatedResults(practiceGoal: PracticeGoal) {
        val items = listOf(
            EstimatedResultItem(
                position = 0,
                periodRes = R.string.onboarding_estimated_results_header_week,
                periodValue = 1,
                resultColor = "#52A4FF",
                resultValue = practiceGoal.wordsOneWeek,
                coverImage = R.drawable.estimated_results_week_1,
                resultDescription = R.plurals.common_plural_new_words_without_digits,
                learnToText = R.string.onboarding_estimated_results_learn_to_meet,
            ),
            EstimatedResultItem(
                position = 1,
                periodRes = R.string.onboarding_estimated_results_header_week,
                periodValue = 4,
                resultColor = "#46FFAA",
                resultValue = practiceGoal.phrasesFourWeeks,
                coverImage = R.drawable.estimated_results_week_4,
                resultDescription = R.plurals.common_plural_new_phrases_without_digits,
                learnToText = R.string.onboarding_estimated_results_learn_to_order,
            ),
            EstimatedResultItem(
                position = 2,
                periodRes = R.string.onboarding_estimated_results_header_week,
                periodValue = 12,
                resultColor = "#F389FF",
                resultValue = practiceGoal.minutesTwelveWeeks,
                coverImage = R.drawable.estimated_results_week_12,
                resultDescription = R.plurals.common_plural_minutes_of_speaking_without_digits,
                learnToText = R.string.onboarding_estimated_results_learn_to_talk,
            ),
            EstimatedResultItem(
                position = 3,
                periodRes = R.string.onboarding_estimated_results_header_month,
                periodValue = 12,
                resultColor = "#D7FF19",
                resultValue = 0,
                coverImage = R.drawable.estimated_results_month_12,
                resultDescription = 0,
                learnToText = R.string.onboarding_estimated_results_learn_to_speak,
            ),
        )
        activity.get()?.displayEstimatedResults(items)
    }

    override fun presentNext() {
        activity.get()?.displayNext()
    }

    override fun presentPrevious() {
        activity.get()?.displayPrevious()
    }
}
