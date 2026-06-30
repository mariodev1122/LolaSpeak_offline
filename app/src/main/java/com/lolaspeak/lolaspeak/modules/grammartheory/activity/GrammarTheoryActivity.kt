package com.lolaspeak.lolaspeak.modules.grammartheory.activity

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.webkit.WebView
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.databinding.ActivityGrammarTheoryBinding
import com.lolaspeak.lolaspeak.extensions.loadHtml
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.grammartheory.GrammarTheoryConfigurator
import com.lolaspeak.lolaspeak.modules.grammartheory.interactor.GrammarTheoryInteractorInput
import com.lolaspeak.lolaspeak.modules.grammartheory.router.GrammarTheoryRouterInput
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarNextPractice

class GrammarTheoryActivity : LocalizedActivity(), GrammarTheoryActivityInput {

    private lateinit var interactor: GrammarTheoryInteractorInput
    private lateinit var router: GrammarTheoryRouterInput
    private lateinit var binding: ActivityGrammarTheoryBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityGrammarTheoryBinding.inflate(layoutInflater)
        setContentView(binding.root)
        GrammarTheoryConfigurator.configure(this)
        configureView()
        interactor.initialize()
    }

    fun configure(interactor: GrammarTheoryInteractorInput, router: GrammarTheoryRouterInput) {
        this.interactor = interactor
        this.router = router
    }

    private fun configureView() {
        binding.issueButton.setOnClickListener {
            interactor.requestIssue()
        }
        binding.closeButton.setOnClickListener {
            interactor.requestClose()
        }
        binding.nextButton.background = BackgroundFactory.INSTANCE.primaryButton(this, 24f, 1f)
        binding.nextButton.setOnClickListener {
            interactor.requestNextPractice()
        }
    }

    override fun close() {
        router.close()
    }

    override fun displayLoaderState(visible: Boolean) {
        binding.loader.visibility = if (visible) View.VISIBLE else View.GONE
    }

    override fun displayGrammarTheory(data: String) {
        binding.webView.loadHtml(data) {
            interactor.onPageLoaded()
        }
    }

    override fun displayActivityResult(nextPractice: GrammarNextPractice) {
        setResult(
            Activity.RESULT_OK,
            Intent().putExtra(NEXT_PRACTICE_EXTRA, nextPractice),
        )
    }

    override fun displayIssueReportModal(contentId: Int) {
        router.openIssueReportModal(contentId)
    }

    override fun displayNextButtonState(visible: Boolean) {
        binding.nextButton.visibility = if (visible) View.VISIBLE else View.GONE
    }

    companion object {
        const val GRAMMAR_THEORY_ID_EXTRA = "GRAMMAR_THEORY_ID_EXTRA"
        const val GRAMMAR_PROGRAM_ID_EXTRA = "GRAMMAR_PROGRAM_ID_EXTRA"
        const val GRAMMAR_EXERCISE_SOURCE_EXTRA = "GRAMMAR_EXERCISE_SOURCE_EXTRA"
        const val IS_AI_CONTENT_EXTRA = "IS_AI_CONTENT_EXTRA"
        const val SHOW_NEXT_BUTTON_EXTRA = "SHOW_NEXT_BUTTON_EXTRA"
        const val NEXT_PRACTICE_EXTRA = "NEXT_PRACTICE_EXTRA"
    }
}
