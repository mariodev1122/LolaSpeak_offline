package com.lolaspeak.lolaspeak.modules.recent.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.databinding.RecentRecyclerHeaderBinding

class RecentHeaderAdapter(
    private val onCloseClickListener: () -> Unit,
) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    override fun getItemCount(): Int = 1

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val binding = RecentRecyclerHeaderBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false,
        )
        return RecentHeaderViewHolder(binding)
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) = Unit

    private inner class RecentHeaderViewHolder(
        binding: RecentRecyclerHeaderBinding,
    ) : RecyclerView.ViewHolder(binding.root) {

        init {
            binding.closeButton.setOnClickListener { onCloseClickListener() }
        }
    }
}
