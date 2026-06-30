package com.lolaspeak.lolaspeak.modules.contentfilter.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.ImageView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.databinding.ContentFilterItemBinding
import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilter
import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilterKind
import com.lolaspeak.lolaspeak.networking.DownloadImageTask

class ContentFilterAdapter(
    private val itemClickListener: (ContentFilter) -> Unit,
) : ListAdapter<ContentFilter, RecyclerView.ViewHolder>(ContentFilterDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val binding = ContentFilterItemBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false,
        )
        return ContentFilterViewHolder(binding)
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        (holder as ContentFilterViewHolder).bind(getItem(position))
    }

    override fun getItemCount(): Int = currentList.size

    private inner class ContentFilterViewHolder(
        private val binding: ContentFilterItemBinding,
    ) : RecyclerView.ViewHolder(binding.root) {

        init {
            itemView.background = BackgroundFactory.INSTANCE.secondaryButton(itemView.context, 0f, 0f)
        }

        fun bind(data: ContentFilter) {
            val context = itemView.context ?: return
            val smallSize = UIHelper.dip2px(context, 32f)
            val largeSize = UIHelper.dip2px(context, 40f)
            binding.root.setOnClickListener { itemClickListener(data) }
            when (data.kind) {
                ContentFilterKind.LEVEL -> {
                    binding.filterImage.layoutParams = binding.filterImage.layoutParams.apply {
                        width = largeSize
                        height = largeSize
                    }
                    binding.filterImage.setImageResource(data.imageResId)
                    binding.filterText.setText(data.titleResId)
                }
                ContentFilterKind.CATEGORY -> {
                    binding.filterImage.layoutParams = binding.filterImage.layoutParams.apply {
                        width = smallSize
                        height = smallSize
                    }
                    DownloadImageTask(binding.filterImage).execute(data.imageUrl, null)
                    binding.filterText.text = data.titleText
                }
            }
        }
    }

    private class ContentFilterDiffCallback : DiffUtil.ItemCallback<ContentFilter>() {
        override fun areItemsTheSame(oldItem: ContentFilter, newItem: ContentFilter): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: ContentFilter, newItem: ContentFilter): Boolean {
            return oldItem == newItem
        }
    }
}
