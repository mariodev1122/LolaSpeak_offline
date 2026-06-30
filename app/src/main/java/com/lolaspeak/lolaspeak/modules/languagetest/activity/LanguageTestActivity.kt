package com.lolaspeak.lolaspeak.modules.languagetest.activity

import android.animation.ValueAnimator
import android.content.Intent
import android.media.MediaPlayer
import android.os.Bundle
import android.text.SpannableString
import android.text.style.ForegroundColorSpan
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.activity.OnBackPressedCallback
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.isVisible
import androidx.viewpager2.widget.ViewPager2
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.components.RewardProgress
import com.lolaspeak.lolaspeak.components.TimerView
import com.lolaspeak.lolaspeak.databinding.ActivityLanguageTestBinding
import com.lolaspeak.lolaspeak.databinding.GrammarTestResultsBinding
import com.lolaspeak.lolaspeak.databinding.VocabularyTestResultsBinding
import com.lolaspeak.lolaspeak.extensions.isRtl
import com.lolaspeak.lolaspeak.extensions.isSmallScreen
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.languagetest.LanguageTestConfigurator
import com.lolaspeak.lolaspeak.modules.languagetest.adapters.GrammarTestPageAdapter
import com.lolaspeak.lolaspeak.modules.languagetest.adapters.LexicalTestPageAdapter
import com.lolaspeak.lolaspeak.modules.languagetest.adapters.VocabularyTestPageAdapter
import com.lolaspeak.lolaspeak.modules.languagetest.interactor.LanguageTestInteractorInput
import com.lolaspeak.lolaspeak.modules.languagetest.model.NextDate
import com.lolaspeak.lolaspeak.modules.languagetest.model.VocabularyTestPage
import com.lolaspeak.lolaspeak.modules.languagetest.model.VocabularyTestWordsLevel
import com.lolaspeak.lolaspeak.modules.languagetest.router.LanguageTestRouterInput
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.GrammarTestItem
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.LexicalTestItem
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale

class LanguageTestActivity : LocalizedActivity(), LanguageTestActivityInput {

    private lateinit var interactor: LanguageTestInteractorInput
    private lateinit var router: LanguageTestRouterInput
    private lateinit var binding: ActivityLanguageTestBinding
    private lateinit var vocabularyTestPageAdapter: VocabularyTestPageAdapter
    private lateinit var grammarTestPageAdapter: GrammarTestPageAdapter
    private lateinit var lexicalTestPageAdapter: LexicalTestPageAdapter

    private var fillingProgressAudioPlayer: MediaPlayer? = null
    private var fillingProgressCompletedAudioPlayer: MediaPlayer? = null
    private val resultIntent = Intent()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLanguageTestBinding.inflate(layoutInflater)
        setContentView(binding.root)
        LanguageTestConfigurator.configure(this)
        configureView()
        interactor.initialize()
    }

    fun configure(interactor: LanguageTestInteractorInput, router: LanguageTestRouterInput) {
        this.interactor = interactor
        this.router = router
    }

    private fun configureView() {
        fillingProgressAudioPlayer = MediaPlayer.create(this, R.raw.filling_progress)
        fillingProgressCompletedAudioPlayer = MediaPlayer.create(this, R.raw.success)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { _, insets ->
            val systemInsets = insets.getInsets(
                WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout(),
            )
            val bottomPadding = systemInsets.bottom + UIHelper.dip2px(this, 76f)
            binding.prepareScreen.setPadding(
                binding.prepareScreen.paddingLeft,
                binding.prepareScreen.paddingTop,
                binding.prepareScreen.paddingRight,
                bottomPadding,
            )
            binding.vocabularyTestContainer.setPadding(
                binding.vocabularyTestContainer.paddingLeft,
                binding.vocabularyTestContainer.paddingTop,
                binding.vocabularyTestContainer.paddingRight,
                bottomPadding,
            )
            binding.vocabularyTestResultsContainer.setPadding(
                binding.vocabularyTestResultsContainer.paddingLeft,
                binding.vocabularyTestResultsContainer.paddingTop,
                binding.vocabularyTestResultsContainer.paddingRight,
                bottomPadding,
            )
            binding.grammarPager.setPadding(
                binding.grammarPager.paddingLeft,
                binding.grammarPager.paddingTop,
                binding.grammarPager.paddingRight,
                bottomPadding,
            )
            binding.grammarTestResultsContainer.setPadding(
                binding.grammarTestResultsContainer.paddingLeft,
                binding.grammarTestResultsContainer.paddingTop,
                binding.grammarTestResultsContainer.paddingRight,
                bottomPadding,
            )
            binding.lexicalPager.setPadding(
                binding.lexicalPager.paddingLeft,
                binding.lexicalPager.paddingTop,
                binding.lexicalPager.paddingRight,
                bottomPadding,
            )
            binding.lexicalTestResultsContainer.setPadding(
                binding.lexicalTestResultsContainer.paddingLeft,
                binding.lexicalTestResultsContainer.paddingTop,
                binding.lexicalTestResultsContainer.paddingRight,
                bottomPadding,
            )
            binding.bottomButtonsContainer.setPadding(
                binding.bottomButtonsContainer.paddingLeft,
                binding.bottomButtonsContainer.paddingTop,
                binding.bottomButtonsContainer.paddingRight,
                systemInsets.bottom,
            )
            insets
        }

        binding.closeButton.setOnClickListener { interactor.requestToClose() }
        binding.nextButton.background = BackgroundFactory.INSTANCE.primaryButton(this, 0f, 0f)
        binding.nextButton.setOnClickListener { view ->
            view.performHapticFeedback()
            interactor.requestNextPage()
        }
        binding.skipButton.setOnClickListener { view ->
            view.performHapticFeedback()
            interactor.requestSkipPage()
        }

        binding.vocabularyPager.offscreenPageLimit = 2
        binding.vocabularyPager.isUserInputEnabled = false
        vocabularyTestPageAdapter = VocabularyTestPageAdapter { level, items ->
            interactor.onSelectionChanged(level, items)
        }
        binding.vocabularyPager.adapter = vocabularyTestPageAdapter

        binding.grammarPager.offscreenPageLimit = 2
        binding.grammarPager.isUserInputEnabled = false
        grammarTestPageAdapter = GrammarTestPageAdapter { index, isCorrect ->
            binding.grammarPager.performHapticFeedback()
            binding.grammarPager.postDelayed({
                interactor.onGrammarResultReceived(index, isCorrect)
                interactor.requestNextPage()
            }, 300L)
        }
        binding.grammarPager.adapter = grammarTestPageAdapter

        binding.lexicalPager.offscreenPageLimit = 2
        binding.lexicalPager.isUserInputEnabled = false
        lexicalTestPageAdapter = LexicalTestPageAdapter { index, isCorrect ->
            binding.lexicalPager.performHapticFeedback()
            binding.lexicalPager.postDelayed({
                interactor.onLexicalResultReceived(index, isCorrect)
                interactor.requestNextPage()
            }, 300L)
        }
        binding.lexicalPager.adapter = lexicalTestPageAdapter

        binding.vocabularyTestResults.resultsAnimation.setAnimation("vocabulary_test_results.json")
        binding.grammarTestResults.resultsAnimation.setAnimation("vocabulary_test_results.json")
        binding.prepareAnimation.setAnimation("vocabulary_test_prepare.json")
        binding.prepareAnimation.repeatMode = com.airbnb.lottie.LottieDrawable.RESTART
        binding.prepareAnimation.repeatCount = com.airbnb.lottie.LottieDrawable.INFINITE

        setInvitationTimeTextColor(binding.grammarTestInvitation.timeTextView)
        setInvitationTimeTextColor(binding.lexicalTestInvitation.timeTextView)
        setInvitationLogoSize(binding.grammarTestInvitation.logoImage)
        setInvitationLogoSize(binding.lexicalTestInvitation.logoImage)
        setupBackPressedHandler()
    }

    private fun setInvitationTimeTextColor(textView: TextView) {
        val text = textView.text?.toString() ?: return
        val newlineIndex = text.indexOf('\n')
        if (newlineIndex == -1 || newlineIndex >= text.length - 1) return
        val spannable = SpannableString(text)
        val colorStart = newlineIndex + 1
        spannable.setSpan(
            ForegroundColorSpan(ContextCompat.getColor(this, R.color.warnings_blue)),
            colorStart,
            text.length,
            SpannableString.SPAN_EXCLUSIVE_EXCLUSIVE,
        )
        textView.text = spannable
    }

    private fun setInvitationLogoSize(imageView: ImageView) {
        val sizeDp = if (isSmallScreen()) 200f else 280f
        val sizePx = UIHelper.dip2px(this, sizeDp)
        val params = imageView.layoutParams
        params.height = sizePx
        params.width = sizePx
        imageView.layoutParams = params
    }

    private fun setupBackPressedHandler() {
        onBackPressedDispatcher.addCallback(
            this,
            object : OnBackPressedCallback(true) {
                override fun handleOnBackPressed() {
                    interactor.requestToClose()
                }
            },
        )
    }

    override fun close() = router.close()

    override fun displayLoaderState(visible: Boolean) {
        binding.loader.isVisible = visible
    }

    override fun displayVocabularyPages(vocabularyPages: List<VocabularyTestPage>) {
        vocabularyTestPageAdapter.submitList(vocabularyPages)
    }

    override fun displayVocabularyPage(index: Int) {
        binding.vocabularyPager.currentItem = index
    }

    override fun displayVocabularyTestResult(vocabSizeToday: Int, vocabSizeNext: Int) {
        binding.mainPager.currentItem = 1
        val nextDate = calculateNextDate()
        binding.vocabularyTestResults.nextWordsDate.text = nextDate.day
        binding.vocabularyTestResults.nextWordsMonth.text = nextDate.month
        binding.vocabularyTestResults.resultsAnimation.postDelayed({
            animateVocabularyTestResult(vocabSizeToday, vocabSizeNext)
        }, 300L)
    }

    override fun displayVocabularyTestResultHidden() {
        binding.vocabularyTestResultsContainer.isVisible = false
    }

    private fun animateVocabularyTestResult(vocabSizeToday: Int, vocabSizeNext: Int) {
        val results = binding.vocabularyTestResults
        results.resultsAnimation.playAnimation()
        results.todayText.animate().alpha(1f).setDuration(700L).setStartDelay(500L).withLayer().start()
        results.todayWordsCount.animate().alpha(1f).setDuration(200L).setStartDelay(600L)
            .withStartAction {
                ValueAnimator.ofInt(0, vocabSizeToday).apply {
                    duration = 1000L
                    addUpdateListener { animator ->
                        results.todayWordsCount.text = animator.animatedValue.toString()
                    }
                    start()
                }
            }.withLayer().start()
        results.estimatedText.animate().alpha(1f).setDuration(400L).setStartDelay(800L).withLayer().start()
        results.todayWordsText.animate().alpha(1f).setDuration(400L).setStartDelay(800L).withLayer().start()
        results.nextWordsCount.animate().alpha(1f).setDuration(200L).setStartDelay(2100L)
            .withStartAction {
                ValueAnimator.ofInt(0, vocabSizeNext).apply {
                    duration = 1000L
                    addUpdateListener { animator ->
                        results.nextWordsCount.text = animator.animatedValue.toString()
                    }
                    start()
                }
            }.withLayer().start()
        results.nextMilestoneText.animate().alpha(1f).setDuration(400L).setStartDelay(2200L).withLayer().start()
        results.nextWordsText.animate().alpha(1f).setDuration(400L).setStartDelay(2200L).withLayer().start()
        results.nextWordsDate.animate().alpha(1f).setDuration(400L).setStartDelay(2200L).withLayer().start()
        results.nextWordsMonth.animate().alpha(1f).setDuration(400L).setStartDelay(2200L).withLayer().start()
    }

    override fun displayStartPracticeAfterResult(startPracticeAfter: Boolean) {
        resultIntent.putExtra(START_PRACTICE_AFTER_EXTRA, startPracticeAfter)
        setResult(RESULT_OK, resultIntent)
    }

    override fun displayTestCompletedActivityResult() {
        resultIntent.putExtra(VOCABULARY_TEST_COMPLETED_EXTRA, true)
        setResult(RESULT_OK, resultIntent)
    }

    override fun displayPrepareScreen() {
        binding.mainPager.animate().alpha(0f).setDuration(300L).withLayer().start()
        binding.nextButton.animate().alpha(0f).setDuration(300L).withLayer()
            .withStartAction { binding.nextButton.isVisible = false }
            .start()
        binding.prepareScreen.isVisible = true
        binding.prepareScreen.animate().alpha(1f).setDuration(300L).withLayer().start()
        binding.prepareAnimation.playAnimation()
    }

    override fun displayGrammarPages(grammarPages: List<GrammarTestItem>) {
        grammarTestPageAdapter.submitList(grammarPages)
    }

    override fun displayGrammarTestInvitation() {
        binding.mainPager.currentItem = 2
        binding.nextButton.setText(R.string.personalizing_button_start)
        binding.nextButton.isVisible = true
        binding.skipButton.isVisible = true
    }

    override fun displayGrammarTest() {
        binding.mainPager.currentItem = 3
        binding.nextButton.isVisible = false
        binding.skipButton.isVisible = true
    }

    override fun displayGrammarTestHidden() {
        binding.grammarPager.isVisible = false
    }

    override fun displayGrammarTestResultHidden() {
        binding.grammarTestResultsContainer.isVisible = false
    }

    override fun displayGrammarPage(index: Int) {
        binding.grammarPager.currentItem = index
    }

    override fun displayGrammarTestResult(levelToday: String, levelNext: String) {
        binding.mainPager.currentItem = 4
        binding.nextButton.setText(R.string.screen_practice_guide_control_next)
        binding.nextButton.isVisible = true
        binding.skipButton.isVisible = false
        val nextDate = calculateNextDate()
        binding.grammarTestResults.nextLevelDate.text = nextDate.day
        binding.grammarTestResults.nextLevelMonth.text = nextDate.month
        binding.grammarTestResults.resultsAnimation.postDelayed({
            animateGrammarTestResult(levelToday, levelNext)
        }, 300L)
    }

    override fun displayLexicalPages(lexicalPages: List<LexicalTestItem>) {
        lexicalTestPageAdapter.submitList(lexicalPages)
    }

    override fun displayLexicalTestInvitation() {
        binding.mainPager.currentItem = 5
        binding.nextButton.setText(R.string.personalizing_button_start)
        binding.nextButton.isVisible = true
        binding.skipButton.isVisible = true
    }

    override fun displayLexicalTest() {
        binding.mainPager.currentItem = 6
        binding.nextButton.isVisible = false
        binding.skipButton.isVisible = true
        binding.timerView.isVisible = true
        binding.timerView.start()
    }

    override fun displayLexicalPage(index: Int) {
        binding.lexicalPager.currentItem = index
    }

    override fun displayStopLexicalTestTimer() {
        binding.timerView.isVisible = false
        binding.timerView.pause()
        interactor.requestLexicalTestResult(binding.timerView.getElapsedTimeSeconds())
    }

    override fun displayLexicalTestResult(quality: Int, percentage: String, seconds: Int) {
        binding.mainPager.currentItem = 7
        binding.nextButton.setText(R.string.screen_practice_guide_control_next)
        binding.nextButton.isVisible = true
        binding.skipButton.isVisible = false

        if (percentage.isNotEmpty()) {
            val percentageText = if (resources.isRtl) "%$percentage" else "$percentage%"
            val subtitle = getString(R.string.onboarding_lexical_test_result_subtitle, percentageText)
            val spannable = SpannableString(subtitle)
            val startIndex = subtitle.indexOf(percentageText)
            if (startIndex != -1) {
                spannable.setSpan(
                    ForegroundColorSpan(ContextCompat.getColor(this, R.color.warnings_blue)),
                    startIndex,
                    startIndex + percentageText.length,
                    SpannableString.SPAN_EXCLUSIVE_EXCLUSIVE,
                )
            }
            binding.lexicalTestResults.subtitleText.text = spannable
        } else {
            binding.lexicalTestResults.subtitleText.isVisible = false
        }

        binding.lexicalTestResults.progressBar.setListener(object : RewardProgress.OnRewardProgressListener {
            override fun onProgressAnimationEnd(x: Double, y: Double) {
                stopProgressAudio()
                fillingProgressCompletedAudioPlayer = MediaPlayer.create(this@LanguageTestActivity, R.raw.success)
                fillingProgressCompletedAudioPlayer?.start()
            }
        })
        binding.lexicalTestResults.progressBar.setDuration(2100)
        binding.lexicalTestResults.progressBar.setProgress(quality)
        fillingProgressAudioPlayer?.start()
        binding.lexicalTestResults.secondsNumber.text = seconds.toString()
        binding.lexicalTestResults.secondsLabel.text =
            resources.getQuantityString(R.plurals.common_plural_seconds_without_digits, seconds)
    }

    private fun stopProgressAudio() {
        try {
            fillingProgressAudioPlayer?.stop()
        } catch (_: Exception) {
        }
        try {
            fillingProgressCompletedAudioPlayer?.stop()
        } catch (_: Exception) {
        }
    }

    private fun animateGrammarTestResult(levelToday: String, levelNext: String) {
        val results = binding.grammarTestResults
        results.todayLevel.text = levelToday
        results.nextLevel.text = levelNext
        results.resultsAnimation.playAnimation()
        results.todayText.animate().alpha(1f).setDuration(700L).setStartDelay(500L).withLayer().start()
        results.todayLevel.animate().alpha(1f).setDuration(200L).setStartDelay(600L).withLayer().start()
        results.estimatedText.animate().alpha(1f).setDuration(400L).setStartDelay(800L).withLayer().start()
        results.nextLevel.animate().alpha(1f).setDuration(200L).setStartDelay(2100L).withLayer().start()
        results.nextMilestoneText.animate().alpha(1f).setDuration(400L).setStartDelay(2200L).withLayer().start()
        results.nextLevelDate.animate().alpha(1f).setDuration(400L).setStartDelay(2200L).withLayer().start()
        results.nextLevelMonth.animate().alpha(1f).setDuration(400L).setStartDelay(2200L).withLayer().start()
    }

    private fun calculateNextDate(): NextDate {
        val locale = Locale.getDefault()
        val nextMonth = LocalDate.now().plusMonths(1)
        val day = nextMonth.format(DateTimeFormatter.ofPattern("d", locale))
        var month = nextMonth.format(DateTimeFormatter.ofPattern("MMMM", locale))
        if (month.isNotEmpty()) {
            month = month.replaceFirstChar { if (it.isLowerCase()) it.titlecase(locale) else it.toString() }
        }
        return NextDate(day, month)
    }

    override fun onDestroy() {
        super.onDestroy()
        stopProgressAudio()
    }

    companion object {
        const val SHOW_EXTENDED_TEST_EXTRA = "SHOW_EXTENDED_TEST_EXTRA"
        const val SHOW_PREPARE_SCREEN_EXTRA = "SHOW_PREPARE_SCREEN_EXTRA"
        const val START_PRACTICE_AFTER_EXTRA = "START_PRACTICE_AFTER_EXTRA"
        const val VOCABULARY_TEST_COMPLETED_EXTRA = "VOCABULARY_TEST_COMPLETED_EXTRA"
    }
}
