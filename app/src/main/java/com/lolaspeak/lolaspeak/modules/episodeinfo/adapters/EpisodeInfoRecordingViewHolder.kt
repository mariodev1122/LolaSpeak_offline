package com.lolaspeak.lolaspeak.modules.episodeinfo.adapters

import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.databinding.EpisodeInfoRecyclerRowRecordingBinding

class EpisodeInfoRecordingViewHolder(
    private val binding: EpisodeInfoRecyclerRowRecordingBinding,
) : RecyclerView.ViewHolder(binding.root) {

    fun setOnClickListener(listener: () -> Unit) {
        binding.root.setOnClickListener { listener() }
    }
}
