package com.lolaspeak.lolaspeak.modules.recent.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.databinding.ResentActivityItemViewBinding
import com.lolaspeak.lolaspeak.databinding.ResentGroupItemViewBinding
import com.lolaspeak.lolaspeak.modules.recent.model.RecentActivityItem
import com.lolaspeak.lolaspeak.modules.recent.model.RecentPeriodKind
import com.lolaspeak.lolaspeak.networking.DownloadImageTask

class RecentItemAdapter(
    private val onItemClicked: (RecentActivityItem) -> Unit,
) : ListAdapter<RecentActivityItem, RecyclerView.ViewHolder>(RecentActivityItemDiffCallBack()) {

    override fun getItemViewType(position: Int): Int {
        return if (currentList[position].isDateItem) TYPE_GROUP_ITEM else TYPE_ACTIVITY_ITEM
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        return if (viewType == TYPE_ACTIVITY_ITEM) {
            val binding = ResentActivityItemViewBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false,
            )
            RecentActivityItemViewHolder(binding)
        } else {
            val binding = ResentGroupItemViewBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false,
            )
            RecentGroupItemViewHolder(binding)
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val item = getItem(position)
        when (holder) {
            is RecentActivityItemViewHolder -> holder.bind(item)
            is RecentGroupItemViewHolder -> holder.bind(item.dateGroup)
        }
    }

    private inner class RecentGroupItemViewHolder(
        private val binding: ResentGroupItemViewBinding,
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: RecentPeriodKind?) {
            if (item != null && item.labelResId != 0) {
                binding.nameTextView.setText(item.labelResId)
            } else {
                binding.nameTextView.text = ""
            }
        }
    }

    private inner class RecentActivityItemViewHolder(
        private val binding: ResentActivityItemViewBinding,
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: RecentActivityItem) {
            itemView.setOnClickListener { onItemClicked(item) }
            DownloadImageTask(binding.itemImageView).execute(item.imageUrl, null)
            binding.itemLock.visibility = if (!item.available) View.VISIBLE else View.GONE
            item.kind?.labelResId?.takeIf { it != 0 }?.let {
                binding.contentTypeView.setText(it)
            }
            binding.nameTextView.text = when {
                !item.name.isNullOrEmpty() -> item.name
                item.nameResId != 0 -> itemView.context.getString(item.nameResId)
                else -> ""
            }
            binding.headerTextView.text = when {
                !item.header.isNullOrEmpty() -> item.header
                item.headerResId != 0 -> itemView.context.getString(item.headerResId)
                else -> ""
            }
        }
    }

    private class RecentActivityItemDiffCallBack : DiffUtil.ItemCallback<RecentActivityItem>() {
        override fun areItemsTheSame(oldItem: RecentActivityItem, newItem: RecentActivityItem): Boolean {
            return oldItem.id == newItem.id && oldItem.name == newItem.name
        }

        override fun areContentsTheSame(oldItem: RecentActivityItem, newItem: RecentActivityItem): Boolean {
            return oldItem == newItem
        }
    }

    companion object {
        private const val TYPE_ACTIVITY_ITEM = 0
        private const val TYPE_GROUP_ITEM = 1
    }
}
