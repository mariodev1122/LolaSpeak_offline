package com.lolaspeak.lolaspeak.modules.faqlist.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.databinding.FaqListItemBinding
import com.lolaspeak.lolaspeak.networking.model.faq.FaqItem

class FaqListItemAdapter(
    private val onItemClicked: (FaqItem) -> Unit,
) : ListAdapter<FaqItem, RecyclerView.ViewHolder>(FaqItemDiffCallBack()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val binding = FaqListItemBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false,
        )
        return FaqItemViewHolder(binding)
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        (holder as FaqItemViewHolder).bind(getItem(position))
    }

    private inner class FaqItemViewHolder(
        private val binding: FaqListItemBinding,
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: FaqItem) {
            binding.root.setOnClickListener { onItemClicked(item) }
            binding.topLine.visibility =
                if (bindingAdapterPosition == 0) View.VISIBLE else View.GONE
            binding.buttonLabel.text = item.name
        }
    }

    private class FaqItemDiffCallBack : DiffUtil.ItemCallback<FaqItem>() {
        override fun areItemsTheSame(oldItem: FaqItem, newItem: FaqItem): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: FaqItem, newItem: FaqItem): Boolean {
            return oldItem == newItem
        }
    }
}
