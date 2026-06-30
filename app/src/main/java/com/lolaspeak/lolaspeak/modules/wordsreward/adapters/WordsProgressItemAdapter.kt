package com.lolaspeak.lolaspeak.modules.wordsreward.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.WordsRewardProgressItemBinding
import com.lolaspeak.lolaspeak.networking.model.words.packs.WordsProgressPackItem

class WordsProgressItemAdapter :
    ListAdapter<WordsProgressPackItem, RecyclerView.ViewHolder>(WordsProgressItemDiffCallBack()) {

    var showTranslations: Boolean = true

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val binding = WordsRewardProgressItemBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false,
        )
        return WordsProgressItemViewHolder(binding)
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        (holder as WordsProgressItemViewHolder).bind(getItem(position))
    }

    private inner class WordsProgressItemViewHolder(
        private val binding: WordsRewardProgressItemBinding,
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: WordsProgressPackItem) {
            binding.topLineView.visibility =
                if (bindingAdapterPosition == 0) View.INVISIBLE else View.VISIBLE
            binding.textView.text = item.word
            binding.translationView.text = item.translation
            binding.translationView.visibility =
                if (showTranslations) View.VISIBLE else View.GONE

            val trainTotal = item.trainTotal - item.mistakeTotal
            binding.progressIcon.setImageResource(
                when {
                    item.completed -> R.drawable.list_icon_selected_24
                    trainTotal >= 8 -> R.drawable.ic_in_progress_8_glassy
                    trainTotal == 7 -> R.drawable.ic_in_progress_7_glassy
                    trainTotal == 6 -> R.drawable.ic_in_progress_6_glassy
                    trainTotal == 5 -> R.drawable.ic_in_progress_5_glassy
                    trainTotal == 4 -> R.drawable.ic_in_progress_4_glassy
                    trainTotal == 3 -> R.drawable.ic_in_progress_3_glassy
                    trainTotal == 2 -> R.drawable.ic_in_progress_2_glassy
                    trainTotal == 1 -> R.drawable.ic_in_progress_1_glassy
                    else -> R.color.transparent
                },
            )
        }
    }

    private class WordsProgressItemDiffCallBack : DiffUtil.ItemCallback<WordsProgressPackItem>() {
        override fun areItemsTheSame(oldItem: WordsProgressPackItem, newItem: WordsProgressPackItem): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: WordsProgressPackItem, newItem: WordsProgressPackItem): Boolean {
            return oldItem == newItem
        }
    }
}
