package com.lolaspeak.lolaspeak.modules.wordspractice.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.databinding.WordsBlanksPracticeItemBinding
import com.lolaspeak.lolaspeak.databinding.WordsPairsPracticeItemBinding
import com.lolaspeak.lolaspeak.databinding.WordsPuzzlePracticeItemBinding
import com.lolaspeak.lolaspeak.databinding.WordsSingleChoicePracticeItemBinding
import com.lolaspeak.lolaspeak.databinding.WordsSpeakPracticeItemBinding
import com.lolaspeak.lolaspeak.modules.wordspractice.adapters.viewholders.BlanksItemViewHolder
import com.lolaspeak.lolaspeak.modules.wordspractice.adapters.viewholders.PairsItemViewHolder
import com.lolaspeak.lolaspeak.modules.wordspractice.adapters.viewholders.PuzzleItemViewHolder
import com.lolaspeak.lolaspeak.modules.wordspractice.adapters.viewholders.SingleChoiceItemViewHolder
import com.lolaspeak.lolaspeak.modules.wordspractice.adapters.viewholders.SpeakItemViewHolder
import com.lolaspeak.lolaspeak.modules.wordspractice.model.WordAudioItem
import com.lolaspeak.lolaspeak.modules.wordspractice.model.WordsPracticeItem
import com.lolaspeak.lolaspeak.modules.wordspractice.model.WordsPracticeItemKind
import com.lolaspeak.lolaspeak.modules.wordspractice.model.WordsPracticeItemResult

class WordsPracticeItemsAdapter(
    val onCheck: () -> Unit,
    val onWordAudio: (WordAudioItem) -> Unit,
    val onRecognitionStart: () -> Unit,
    val onRecognitionStop: () -> Unit,
    val onExtraRecognitionNeeded: (String) -> Unit,
    val onCantSpeak: () -> Unit,
) : ListAdapter<WordsPracticeItem, RecyclerView.ViewHolder>(WordsPracticeItemDiffCallBack()) {

    override fun getItemViewType(position: Int): Int = when (getItem(position).kind) {
        WordsPracticeItemKind.TRANSLATE_SINGLE_CHOICE,
        WordsPracticeItemKind.LISTEN_SINGLE_CHOICE,
        -> ITEM_TYPE_SINGLE_CHOICE
        WordsPracticeItemKind.TRANSLATE_PUZZLE,
        WordsPracticeItemKind.LISTEN_PUZZLE,
        -> ITEM_TYPE_PUZZLE
        WordsPracticeItemKind.TRANSLATE_PAIRS,
        WordsPracticeItemKind.LISTEN_PAIRS,
        -> ITEM_TYPE_PAIRS
        WordsPracticeItemKind.FILL_IN_BLANKS -> ITEM_TYPE_BLANKS
        WordsPracticeItemKind.TRANSLATE_SPEAK,
        WordsPracticeItemKind.READ_SPEAK,
        -> ITEM_TYPE_SPEAK
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        return when (viewType) {
            ITEM_TYPE_PUZZLE -> PuzzleItemViewHolder(
                WordsPuzzlePracticeItemBinding.inflate(inflater, parent, false),
                this,
            )
            ITEM_TYPE_PAIRS -> PairsItemViewHolder(
                WordsPairsPracticeItemBinding.inflate(inflater, parent, false),
                this,
            )
            ITEM_TYPE_BLANKS -> BlanksItemViewHolder(
                WordsBlanksPracticeItemBinding.inflate(inflater, parent, false),
                this,
            )
            ITEM_TYPE_SPEAK -> SpeakItemViewHolder(
                WordsSpeakPracticeItemBinding.inflate(inflater, parent, false),
                this,
            )
            else -> SingleChoiceItemViewHolder(
                WordsSingleChoicePracticeItemBinding.inflate(inflater, parent, false),
                this,
            )
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        (holder as WordsPracticeItemsViewHolder).bind(getItem(position))
    }

    override fun onViewRecycled(holder: RecyclerView.ViewHolder) {
        super.onViewRecycled(holder)
        (holder as WordsPracticeItemsViewHolder).releaseResources()
    }

    abstract class WordsPracticeItemsViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        protected var item: WordsPracticeItem? = null

        abstract fun bind(item: WordsPracticeItem)
        abstract fun check(): WordsPracticeItemResult?

        open fun releaseResources() = Unit
        open fun playAudio() = Unit
        open fun stopAudio() = Unit
        open fun onWordAudioDone() = Unit
    }

    private class WordsPracticeItemDiffCallBack : DiffUtil.ItemCallback<WordsPracticeItem>() {
        override fun areItemsTheSame(
            oldItem: WordsPracticeItem,
            newItem: WordsPracticeItem,
        ): Boolean = oldItem.data.correctId == newItem.data.correctId

        override fun areContentsTheSame(
            oldItem: WordsPracticeItem,
            newItem: WordsPracticeItem,
        ): Boolean = oldItem == newItem
    }

    companion object {
        private const val ITEM_TYPE_SINGLE_CHOICE = 0
        private const val ITEM_TYPE_PUZZLE = 1
        private const val ITEM_TYPE_PAIRS = 2
        private const val ITEM_TYPE_BLANKS = 3
        private const val ITEM_TYPE_SPEAK = 4
    }
}
