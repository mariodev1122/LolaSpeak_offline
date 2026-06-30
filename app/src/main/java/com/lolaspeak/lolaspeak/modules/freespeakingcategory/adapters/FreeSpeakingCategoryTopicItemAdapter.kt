package com.lolaspeak.lolaspeak.modules.freespeakingcategory.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.FreeSpeakingCategoryTopicItemBinding
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.freespeakingcategory.model.FreeSpeakingCategoryTopicItem
import com.lolaspeak.lolaspeak.networking.DownloadImageTask

class FreeSpeakingCategoryTopicItemAdapter(
    private val onItemClicked: (FreeSpeakingCategoryTopicItem) -> Unit,
) : ListAdapter<FreeSpeakingCategoryTopicItem, RecyclerView.ViewHolder>(ItemDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val binding = FreeSpeakingCategoryTopicItemBinding.inflate(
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
        private val binding: FreeSpeakingCategoryTopicItemBinding,
    ) : RecyclerView.ViewHolder(binding.root) {

        init {
            itemView.background = BackgroundFactory.INSTANCE.listItemNormal(
                itemView.context,
                0f,
                0f,
            )
        }

        fun bind(item: FreeSpeakingCategoryTopicItem) {
            itemView.setOnClickListener { onItemClicked(item) }
            DownloadImageTask(binding.topicImage).execute(item.image) { }
            binding.topicDescription.text = item.description
            if (item.available) {
                binding.lockIcon.visibility = View.GONE
                binding.topicGoalsProgress.visibility = View.VISIBLE
                binding.topicGoalsStar.visibility = View.VISIBLE
                binding.topicGoalsProgress.setDashCount(item.totalTopics)
                binding.topicGoalsProgress.setProgress(item.completedTopics)
                binding.topicGoalsStar.setImageResource(
                    if (item.completedTopics > 0) {
                        R.drawable.ic_star_24_yellow
                    } else {
                        R.drawable.ic_star_24_label02
                    },
                )
            } else {
                binding.lockIcon.visibility = View.VISIBLE
                binding.topicGoalsProgress.visibility = View.GONE
                binding.topicGoalsStar.visibility = View.GONE
            }
        }
    }

    private class ItemDiffCallback : DiffUtil.ItemCallback<FreeSpeakingCategoryTopicItem>() {
        override fun areItemsTheSame(
            oldItem: FreeSpeakingCategoryTopicItem,
            newItem: FreeSpeakingCategoryTopicItem,
        ): Boolean = oldItem.id == newItem.id

        override fun areContentsTheSame(
            oldItem: FreeSpeakingCategoryTopicItem,
            newItem: FreeSpeakingCategoryTopicItem,
        ): Boolean = oldItem == newItem
    }
}
