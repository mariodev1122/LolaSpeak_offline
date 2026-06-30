package com.lolaspeak.lolaspeak.modules.phrasepacklist.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.components.GradientProgress
import com.lolaspeak.lolaspeak.databinding.SpeakPhrasePackListItemBinding
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.phrasepacklist.model.PhrasePackListItem
import com.lolaspeak.lolaspeak.networking.DownloadImageTask

class PhrasePackListItemAdapter(
    private val onItemClicked: (PhrasePackListItem) -> Unit,
) : ListAdapter<PhrasePackListItem, RecyclerView.ViewHolder>(ItemDiffCallBack()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val binding = SpeakPhrasePackListItemBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false,
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        (holder as ViewHolder).bind(getItem(position))
    }

    private inner class ViewHolder(
        private val binding: SpeakPhrasePackListItemBinding,
    ) : RecyclerView.ViewHolder(binding.root) {

        init {
            itemView.context?.let { context ->
                binding.progressBackgroundView.background =
                    BackgroundFactory.INSTANCE.normalTextInput(context, 3f, 1f)
            }
        }

        fun bind(item: PhrasePackListItem) {
            itemView.setOnClickListener { onItemClicked(item) }

            itemView.context?.let { context ->
                val margin = UIHelper.dip2px(context, 8f)
                val params = itemView.layoutParams as ViewGroup.MarginLayoutParams
                if (bindingAdapterPosition % 2 == 0) {
                    params.marginStart = margin
                    params.marginEnd = 0
                } else {
                    params.marginEnd = margin
                    params.marginStart = 0
                }
                itemView.layoutParams = params
            }

            DownloadImageTask(binding.coverImage).execute(item.cover, null)
            binding.titleLabel.text = item.title
            binding.completedIcon.visibility = if (item.completed) View.VISIBLE else View.GONE
            binding.lockedIcon.visibility = if (item.available) View.GONE else View.VISIBLE

            var progress = (item.completedPhrasesCount.toFloat() / item.phrasesCount) * 100f
            if (progress.isNaN()) progress = 0f
            binding.progressBar.setProgress(progress, 0L, null)
        }
    }

    private class ItemDiffCallBack : DiffUtil.ItemCallback<PhrasePackListItem>() {
        override fun areItemsTheSame(oldItem: PhrasePackListItem, newItem: PhrasePackListItem): Boolean =
            oldItem.id == newItem.id

        override fun areContentsTheSame(oldItem: PhrasePackListItem, newItem: PhrasePackListItem): Boolean =
            oldItem == newItem
    }
}
