package com.lolaspeak.lolaspeak.modules.courselist.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.SpeakCourseListItemBinding
import com.lolaspeak.lolaspeak.extensions.isRtl
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.networking.DownloadImageTask
import com.lolaspeak.lolaspeak.networking.model.speak.Course

class CourseListItemAdapter(
    private val onItemClicked: (Course) -> Unit,
) : ListAdapter<Course, RecyclerView.ViewHolder>(ItemDiffCallBack()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val binding = SpeakCourseListItemBinding.inflate(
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
        private val binding: SpeakCourseListItemBinding,
    ) : RecyclerView.ViewHolder(binding.root) {

        init {
            itemView.context?.let { context ->
                binding.progressBackgroundView.background =
                    BackgroundFactory.INSTANCE.normalTextInput(context, 6f, 1f)
            }
        }

        fun bind(item: Course) {
            binding.root.setOnClickListener { onItemClicked(item) }
            if (!item.titleImage.isNullOrEmpty()) {
                DownloadImageTask(binding.titleImage).execute(item.titleImage, null)
            }
            if (!item.coverImage.isNullOrEmpty()) {
                DownloadImageTask(binding.poster).execute(item.coverImage, null)
            }
            binding.completedIcon.visibility = if (item.completed) View.VISIBLE else View.GONE
            binding.oscarContainer.visibility = if (item.hasLoscar) View.VISIBLE else View.GONE
            val episodesLabel = binding.root.context.resources.getQuantityString(
                R.plurals.screen_courses_row_episodes,
                item.episodesCount,
            )
            val progressText = if (binding.root.resources.isRtl) {
                "${item.episodesCount}/${item.completedEpisodesCount} $episodesLabel"
            } else {
                "${item.completedEpisodesCount}/${item.episodesCount} $episodesLabel"
            }
            binding.progressLabel.text = progressText
            var progress = (item.completedEpisodesCount.toFloat() / item.episodesCount) * 100f
            if (progress.isNaN()) progress = 0f
            binding.progressBar.setProgress(progress, 0L, null)
        }
    }

    private class ItemDiffCallBack : DiffUtil.ItemCallback<Course>() {
        override fun areItemsTheSame(oldItem: Course, newItem: Course): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Course, newItem: Course): Boolean {
            return oldItem == newItem
        }
    }
}
