package com.lolaspeak.lolaspeak.modules.appiconselector.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.ViewGroup.LayoutParams
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.AppIconSelectorItemBinding
import com.lolaspeak.lolaspeak.modules.appiconselector.model.AppIconItem

class AppIconItemAdapter(
    private val onIconSelected: (Int) -> Unit,
) : ListAdapter<AppIconItem, RecyclerView.ViewHolder>(AppIconDiffCallBack()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val binding = AppIconSelectorItemBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false,
        )
        return AppIconViewHolder(binding)
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        (holder as AppIconViewHolder).bind(getItem(position))
    }

    private inner class AppIconViewHolder(
        private val binding: AppIconSelectorItemBinding,
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: AppIconItem) {
            binding.root.layoutParams = binding.root.layoutParams.apply {
                width = if (currentList.size > 2) LayoutParams.WRAP_CONTENT else LayoutParams.MATCH_PARENT
            }
            binding.root.setOnClickListener {
                onIconSelected(item.appIcon.id)
            }
            binding.iconImage.setImageResource(item.appIcon.iconResource)
            binding.iconButtonBorder.setBackgroundResource(
                if (item.isSelected) {
                    R.drawable.list_item_gradient_border_square_112
                } else {
                    R.color.transparent
                },
            )
        }
    }

    private class AppIconDiffCallBack : DiffUtil.ItemCallback<AppIconItem>() {
        override fun areItemsTheSame(oldItem: AppIconItem, newItem: AppIconItem): Boolean {
            return oldItem.appIcon.id == newItem.appIcon.id
        }

        override fun areContentsTheSame(oldItem: AppIconItem, newItem: AppIconItem): Boolean {
            return oldItem == newItem
        }
    }
}
