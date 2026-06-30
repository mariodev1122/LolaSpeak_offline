package com.lolaspeak.lolaspeak.modules.wordstolearn.activity

import android.content.Intent
import android.graphics.drawable.Drawable
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.core.view.get
import androidx.core.view.isVisible
import androidx.lifecycle.lifecycleScope
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.exoplayer.ExoPlayer
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager2.widget.MarginPageTransformer
import androidx.viewpager2.widget.ViewPager2
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.components.ModalTextTooltip
import com.lolaspeak.lolaspeak.components.SegmentedProgressBar
import com.lolaspeak.lolaspeak.databinding.ActivityWordsToLearnBinding
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.wordstolearn.WordsToLearnConfigurator
import com.lolaspeak.lolaspeak.modules.wordstolearn.adapters.WordsToLearnItemAdapter
import com.lolaspeak.lolaspeak.modules.wordstolearn.interactor.WordsToLearnInteractorInput
import com.lolaspeak.lolaspeak.modules.wordstolearn.model.WordsToLearnItem
import com.lolaspeak.lolaspeak.modules.wordstolearn.router.WordsToLearnRouterInput
import com.lolaspeak.lolaspeak.R
import com.skydoves.balloon.BalloonAlign
import kotlinx.coroutines.launch

class WordsToLearnActivity : LocalizedActivity(), WordsToLearnActivityInput {

    private lateinit var interactor: WordsToLearnInteractorInput
    private lateinit var router: WordsToLearnRouterInput
    private lateinit var binding: ActivityWordsToLearnBinding
    private lateinit var wordsAdapter: WordsToLearnItemAdapter
    private var wordAudioPlayer: ExoPlayer? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityWordsToLearnBinding.inflate(layoutInflater)
        setContentView(binding.root)
        WordsToLearnConfigurator.configure(this)
        configureView()
        interactor.initialize()
    }

    fun configure(interactor: WordsToLearnInteractorInput, router: WordsToLearnRouterInput) {
        this.interactor = interactor
        this.router = router
    }

    private fun configureView() {
        wordAudioPlayer = ExoPlayer.Builder(this).build().apply {
            addListener(
                object : Player.Listener {
                    override fun onPlaybackStateChanged(playbackState: Int) {
                        if (playbackState == Player.STATE_ENDED) {
                            showPlayButton()
                        }
                    }
                },
            )
        }
        val normalProgress = BackgroundFactory.INSTANCE.segmentedProgressNormal(this, 0f, 0f)
        val currentProgress = BackgroundFactory.INSTANCE.segmentedProgressCurrent(this, 0f, 0f)
        binding.segmentedProgressBar.apply {
            setNormalBackground(normalProgress)
            setCurrentBackground(currentProgress)
            setPassedBackground(currentProgress)
        }
        binding.closeButton.setOnClickListener { interactor.requestToClose() }
        binding.issueButton.setOnClickListener { interactor.reportIssue() }
        binding.skipButton.background = BackgroundFactory.INSTANCE.secondaryButton(this, 0f, 0f)
        binding.skipButton.setOnClickListener {
            if (binding.skipButton.alpha == 1f) {
                binding.skipButton.performHapticFeedback()
            }
            interactor.skipCurrentWord()
        }
        binding.learnButton.background = BackgroundFactory.INSTANCE.primaryButton(this, 0f, 0f)
        binding.learnButton.setOnClickListener {
            if (binding.learnButton.alpha == 1f) {
                binding.learnButton.performHapticFeedback()
            }
            interactor.learnCurrentWord()
        }
        binding.wordsPager.offscreenPageLimit = 1
        binding.wordsPager.isUserInputEnabled = false
        binding.wordsPager.setPageTransformer(
            MarginPageTransformer((16 * resources.displayMetrics.density).toInt()),
        )
        wordsAdapter = WordsToLearnItemAdapter(
            { interactor.playCurrentWordSound() },
            { interactor.stopCurrentWordSound() },
        )
        binding.wordsPager.adapter = wordsAdapter
        binding.noMoreWordsModal.continueButton.background =
            BackgroundFactory.INSTANCE.primaryButton(this, 0f, 0f)
        binding.noMoreWordsModal.continueButton.setOnClickListener {
            it.performHapticFeedback()
            interactor.requestPracticeIfNoMoreWords()
        }
    }

    private fun getWordViewHolder(position: Int): WordsToLearnItemAdapter.WordsToLearnItemViewHolder? {
        val recyclerView = binding.wordsPager[0] as RecyclerView
        val holder = recyclerView.findViewHolderForAdapterPosition(position)
        return holder as? WordsToLearnItemAdapter.WordsToLearnItemViewHolder
    }

    override fun close() = router.close()

    override fun displaySelectedWordsResult(words: Set<Int>, launchedFromWidget: Boolean) {
        val intent = Intent().apply {
            putExtra(WORDS_TO_LEARN_EXTRA, words.toIntArray())
            putExtra(LAUNCHED_FROM_WIDGET_EXTRA, launchedFromWidget)
        }
        setResult(RESULT_OK, intent)
    }

    override fun displayAlreadyLearnedWordsResult() {
        setResult(RESULT_OK, Intent().putExtra(PRACTICE_ALREADY_LEARNED_WORDS_EXTRA, true))
    }

    override fun displayLoaderState(visible: Boolean) {
        binding.loader.isVisible = visible
    }

    override fun displaySelectedWordsCount(selectedCount: Int) {
        binding.selectedWordsCount.text = selectedCount.toString()
        binding.segmentedProgressBar.setProgress(selectedCount + 1)
    }

    override fun displayTotalWordsCount(totalCount: Int) {
        binding.totalWordsCount.text = totalCount.toString()
        binding.segmentedProgressBar.initialize(totalCount, 0)
    }

    override fun displayWordsToLearn(wordsToLearn: List<WordsToLearnItem>) {
        wordsAdapter.submitList(wordsToLearn) {
            interactor.requestScrollToCurrentWord()
        }
    }

    override fun displayIssueReportModal(wordId: Int) = router.openIssueReportModal(wordId)

    override fun displayWordItem(index: Int) {
        binding.wordsPager.currentItem = index
    }

    override fun displayWordSoundPlay(audio: String) {
        wordAudioPlayer?.apply {
            setMediaItem(MediaItem.fromUri(Uri.parse(audio)))
            prepare()
            play()
        }
        showStopButton()
    }

    override fun displayWordSoundStop() {
        wordAudioPlayer?.stop()
        showPlayButton()
    }

    override fun displayNoMoreWordsModal() {
        binding.noMoreWordsModal.root.isVisible = true
    }

    override fun displayButtonsEnabledState(enabled: Boolean) {
        binding.skipButton.isEnabled = enabled
        binding.learnButton.isEnabled = enabled
    }

    override fun displayWordsToLearnTooltips(translationsEnabled: Boolean) {
        lifecycleScope.launch {
            val viewHolder = getWordViewHolder(binding.wordsPager.currentItem) ?: return@launch
            val translationTooltip = ModalTextTooltip(
                this@WordsToLearnActivity,
                this@WordsToLearnActivity,
                viewHolder.translationImageView,
                BalloonAlign.TOP,
                ModalTextTooltip.WRAP_CONTENT,
                ModalTextTooltip.HighlightShape.OVAL,
                ModalTextTooltip.AnchorActionType.TOUCH,
                R.string.words_tooltip_words_selector_translation,
            )
            val meaningTooltip = ModalTextTooltip(
                this@WordsToLearnActivity,
                this@WordsToLearnActivity,
                viewHolder.itemView.findViewById(R.id.wordButtonPlay),
                BalloonAlign.TOP,
                ModalTextTooltip.WRAP_CONTENT,
                ModalTextTooltip.HighlightShape.OVAL,
                ModalTextTooltip.AnchorActionType.CLICK,
                R.string.words_tooltip_words_selector_meaning,
            )
            val skipLearnTooltip = ModalTextTooltip(
                this@WordsToLearnActivity,
                this@WordsToLearnActivity,
                binding.learnButton,
                BalloonAlign.TOP,
                ModalTextTooltip.WRAP_CONTENT,
                ModalTextTooltip.HighlightShape.ROUND_RECT,
                ModalTextTooltip.AnchorActionType.CLICK,
                R.string.words_tooltip_words_selector_skip_or_learn,
            ).setClickableViews(listOf(binding.skipButton, binding.learnButton))
            if (translationsEnabled) {
                translationTooltip.await()
            } else {
                meaningTooltip.await()
            }
            skipLearnTooltip.show()
        }
    }

    private fun showPlayButton() {
        repeat(wordsAdapter.itemCount) { index ->
            getWordViewHolder(index)?.showPlayButton()
        }
    }

    private fun showStopButton() {
        getWordViewHolder(binding.wordsPager.currentItem)?.showStopButton()
    }

    override fun onDestroy() {
        super.onDestroy()
        wordAudioPlayer?.stop()
        wordAudioPlayer?.release()
        wordAudioPlayer = null
    }

    companion object {
        const val AI_CONTENT_ID_EXTRA = "AI_CONTENT_ID_EXTRA"
        const val JOURNEY_ITEM_ID_EXTRA = "JOURNEY_ITEM_ID_EXTRA"
        const val LAUNCHED_FROM_WIDGET_EXTRA = "LAUNCHED_FROM_WIDGET_EXTRA"
        const val PRACTICE_ALREADY_LEARNED_WORDS_EXTRA = "PRACTICE_ALREADY_LEARNED_WORDS_EXTRA"
        const val USE_WORD_FROM_WIDGET_EXTRA = "USE_WORD_FROM_WIDGET_EXTRA"
        const val WORDS_TO_LEARN_EXTRA = "WORDS_TO_LEARN_EXTRA"
    }
}
