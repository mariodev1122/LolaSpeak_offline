package com.lolaspeak.lolaspeak.modules.grammartheory.interactor

import com.lolaspeak.lolaspeak.modules.grammartheory.networking.GrammarTheoryNetworkingInput
import com.lolaspeak.lolaspeak.modules.grammartheory.presenter.GrammarTheoryPresenterInput
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarExerciseType
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarHistoryRequest
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarNextPractice
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarTheoryResponse
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.GrammarExerciseSource
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class GrammarTheoryInteractor(
    private val presenter: GrammarTheoryPresenterInput,
    private val networking: GrammarTheoryNetworkingInput,
    private val mixpanelAnalytics: MixpanelAnalyticsInput,
    private val grammarTheoryId: Int,
    private val grammarProgramId: Int,
    private val showNextButton: Boolean,
    private val exerciseSource: GrammarExerciseSource,
    private val isAiContent: Boolean,
) : GrammarTheoryInteractorInput, CoroutineScope by MainScope() {

    private var nextPractice: GrammarNextPractice? = null
    private var grammarTheoryIssueId = 0

    override fun initialize() {
        launch(Dispatchers.IO) {
            if (!isAiContent) {
                networking.postGrammarHistory(
                    GrammarHistoryRequest(grammarProgramId, grammarTheoryId, GrammarExerciseType.THEORY),
                )
            }
            val response = if (isAiContent) {
                networking.getGrammarTheoryByAiContentId(grammarTheoryId) as? GrammarTheoryResponse
            } else {
                networking.getGrammarTheoryByIdAndProgramId(grammarTheoryId, grammarProgramId) as? GrammarTheoryResponse
            }
            if (response != null) {
                nextPractice = response.nextPractice
                grammarTheoryIssueId = response.id
                networking.postGrammarTheoryProgress(grammarTheoryId)
                mixpanelAnalytics.GRAMMAR_VIEW_THEORY(exerciseSource)
                withContext(Dispatchers.Main) {
                    presenter.presentNextButtonState(showNextButton)
                    presenter.presentGrammarTheory(response.data)
                }
            }
        }
    }

    override fun onPageLoaded() {
        presenter.presentLoaderState(false)
    }

    override fun requestNextPractice() {
        nextPractice?.let { presenter.presentActivityResult(it) }
        presenter.close()
    }

    override fun requestIssue() {
        presenter.presentIssueReportModal(grammarTheoryIssueId)
    }

    override fun requestClose() {
        presenter.close()
    }
}
