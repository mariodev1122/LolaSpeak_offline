package com.lolaspeak.lolaspeak.modules.wordspractice.adapters.viewholders

import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.RecyclerViewSpacerItemDecoration
import com.lolaspeak.lolaspeak.databinding.WordsPairsPracticeItemBinding
import com.lolaspeak.lolaspeak.extensions.isSmallScreen
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.wordspractice.adapters.SingleChoiceAudioAdapter
import com.lolaspeak.lolaspeak.modules.wordspractice.adapters.SingleChoiceOptionAdapter
import com.lolaspeak.lolaspeak.modules.wordspractice.adapters.WordsPracticeItemsAdapter
import com.lolaspeak.lolaspeak.modules.wordspractice.model.SingleChoiceOption
import com.lolaspeak.lolaspeak.modules.wordspractice.model.WordAudioItem
import com.lolaspeak.lolaspeak.modules.wordspractice.model.WordsPracticeItem
import com.lolaspeak.lolaspeak.modules.wordspractice.model.WordsPracticeItemKind
import com.lolaspeak.lolaspeak.modules.wordspractice.model.WordsPracticeItemResult
import com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeItemOption
import java.util.ArrayDeque

class PairsItemViewHolder(
    private val binding: WordsPairsPracticeItemBinding,
    private val parentAdapter: WordsPracticeItemsAdapter,
) : WordsPracticeItemsAdapter.WordsPracticeItemsViewHolder(binding.root) {

    private var selectedTranslationId = -1
    private var selectedWordId = -1
    private var wordAudioPlaying = false

    private val translationsAdapter = SingleChoiceOptionAdapter(
        isPairs = true,
        allowTwoLinesText = true,
        onOptionSelected = ::onTranslationSelected,
    )

    private val matchedIds = linkedSetOf<Int>()
    private val translationsQueue = ArrayDeque<Int>()
    private val wordsQueue = ArrayDeque<Int>()
    private var translationsSource: List<WordsPracticeItemOption> = emptyList()
    private var wordsSource: List<WordsPracticeItemOption> = emptyList()
    private var wordsAdapter: ListAdapter<SingleChoiceOption, RecyclerView.ViewHolder>? = null

    init {
        itemView.context?.let { context ->
            val spacerDp = if (context.isSmallScreen()) 8f else 12f
            val bottomMarginDp = if (context.isSmallScreen()) 96f else 108f
            val spacerPx = UIHelper.dip2px(context, spacerDp)

            binding.optionsListsContainer.apply {
                (layoutParams as? ViewGroup.MarginLayoutParams)?.let { params ->
                    params.bottomMargin = UIHelper.dip2px(context, bottomMarginDp)
                    layoutParams = params
                }
            }

            binding.translationsRecyclerView.apply {
                layoutManager = LinearLayoutManager(context)
                addItemDecoration(RecyclerViewSpacerItemDecoration(spacerPx, 0, false))
                adapter = translationsAdapter
            }
            binding.wordsRecyclerView.apply {
                layoutManager = LinearLayoutManager(context)
                addItemDecoration(RecyclerViewSpacerItemDecoration(spacerPx, 0, false))
            }
        }
    }

    private val selectedWord: WordsPracticeItemOption?
        get() = wordsSource.find { it.id == selectedWordId }

    override fun bind(item: WordsPracticeItem) {
        this.item = item
        wordsAdapter = if (item.kind == WordsPracticeItemKind.LISTEN_PAIRS) {
            SingleChoiceAudioAdapter(allowTwoLinesText = true, onOptionSelected = ::onWordSelected)
        } else {
            SingleChoiceOptionAdapter(
                isPairs = true,
                allowTwoLinesText = true,
                onOptionSelected = ::onWordSelected,
            )
        }
        binding.wordsRecyclerView.adapter = wordsAdapter
        translationsSource = item.data.options.shuffled()
        wordsSource = item.data.options.shuffled()
        selectedTranslationId = -1
        selectedWordId = -1
        wordAudioPlaying = false
        matchedIds.clear()
        translationsQueue.clear()
        wordsQueue.clear()
        wordsAdapter?.submitList(null)
        translationsAdapter.submitList(null)
        binding.resultTextView.alpha = 0f
        val task = item.data.task
        binding.taskDescriptionTextView.text = if (task.isNullOrEmpty()) {
            itemView.context.getString(item.kind.descriptionRes)
        } else {
            task
        }
        updateLists()
    }

    override fun onWordAudioDone() {
        if (wordAudioPlaying) {
            wordAudioPlaying = false
            updateLists()
        }
    }

    private fun onTranslationSelected(id: Int) {
        selectedTranslationId = id
        if (selectedWordId != -1) {
            onSecondOptionSelected()
        } else {
            updateLists()
        }
    }

    private fun onWordSelected(id: Int) {
        selectedWordId = id
        wordAudioPlaying = true
        selectedWord?.let { parentAdapter.onWordAudio.invoke(WordAudioItem(it)) }
        if (selectedTranslationId != -1) {
            onSecondOptionSelected()
        } else {
            updateLists()
        }
    }

    private fun onSecondOptionSelected() {
        if (selectedTranslationId == selectedWordId) {
            matchedIds.add(selectedWordId)
        }
        translationsQueue.add(selectedTranslationId)
        wordsQueue.add(selectedWordId)
        updateLists()
        selectedTranslationId = -1
        selectedWordId = -1
        val optionsCount = item?.data?.options?.size
        if (optionsCount != null && matchedIds.size == optionsCount) {
            translationsQueue.clear()
            wordsQueue.clear()
            parentAdapter.onCheck.invoke()
        } else {
            itemView.postDelayed({
                translationsQueue.poll()
                wordsQueue.poll()
                updateLists()
            }, 500L)
        }
    }

    private fun updateLists() {
        translationsAdapter.submitList(getTranslationsOptions())
        wordsAdapter?.submitList(getWordsOptions())
    }

    private fun getTranslationsOptions(): List<SingleChoiceOption> {
        val allMatched = item?.data?.options?.let { matchedIds.size == it.size } == true
        return translationsSource.map { option ->
            val state = when {
                allMatched -> SingleChoiceOption.State.SELECTED_CORRECT_TEXT
                translationsQueue.contains(option.id) -> {
                    if (matchedIds.contains(option.id)) {
                        SingleChoiceOption.State.SELECTED_CORRECT_TEXT
                    } else {
                        SingleChoiceOption.State.SELECTED_INCORRECT
                    }
                }
                matchedIds.contains(option.id) -> SingleChoiceOption.State.SELECTED_CORRECT_TEXT
                option.id == selectedTranslationId -> SingleChoiceOption.State.SELECTED
                else -> SingleChoiceOption.State.NORMAL
            }
            val word = if (item?.translationsEnabled == true) {
                option.translation.orEmpty()
            } else {
                option.word
            }
            SingleChoiceOption(option.id, word, state)
        }
    }

    private fun getWordsOptions(): List<SingleChoiceOption> {
        val allMatched = item?.data?.options?.let { matchedIds.size == it.size } == true
        return wordsSource.mapIndexed { index, option ->
            val state = when {
                allMatched -> {
                    if (item?.translationsEnabled == true) {
                        SingleChoiceOption.State.SELECTED_CORRECT_TEXT
                    } else {
                        SingleChoiceOption.State.SELECTED_CORRECT_WAVE
                    }
                }
                wordsQueue.contains(option.id) -> {
                    if (matchedIds.contains(option.id)) {
                        if (item?.kind == WordsPracticeItemKind.LISTEN_PAIRS && item?.translationsEnabled != true) {
                            SingleChoiceOption.State.SELECTED_CORRECT_WAVE
                        } else {
                            SingleChoiceOption.State.SELECTED_CORRECT_TEXT
                        }
                    } else {
                        SingleChoiceOption.State.SELECTED_INCORRECT
                    }
                }
                matchedIds.contains(option.id) -> {
                    if (item?.kind == WordsPracticeItemKind.LISTEN_PAIRS && item?.translationsEnabled != true) {
                        SingleChoiceOption.State.SELECTED_CORRECT_WAVE
                    } else {
                        SingleChoiceOption.State.SELECTED_CORRECT_TEXT
                    }
                }
                option.id == selectedWordId -> {
                    if (wordAudioPlaying) {
                        SingleChoiceOption.State.SELECTED_PLAYING
                    } else {
                        SingleChoiceOption.State.SELECTED
                    }
                }
                else -> SingleChoiceOption.State.NORMAL
            }
            val word = if (item?.kind != WordsPracticeItemKind.LISTEN_PAIRS || item?.translationsEnabled == true) {
                option.word
            } else {
                ""
            }
            SingleChoiceOption(option.id, word, state, position = index)
        }
    }

    override fun check(): WordsPracticeItemResult {
        val context = itemView.context
        if (context != null) {
            binding.resultTextView.setTextColor(context.getColor(R.color.warnings_green))
            binding.resultTextView.setText(R.string.screen_unspeakable_modes_answer_bravo)
            binding.resultTextView.setCompoundDrawablesRelativeWithIntrinsicBounds(
                R.drawable.ic_tick_in_green_circle_20,
                0,
                0,
                0,
            )
        }
        binding.resultTextView.animate().alpha(1f).setDuration(250L).withLayer().start()
        return WordsPracticeItemResult(
            isCorrect = true,
            itemId = item?.id ?: 0,
            wordId = item?.data?.correctId ?: 0,
        )
    }
}
