package com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders

import com.lolaspeak.lolaspeak.databinding.ChatGoalsAchievedItemBinding
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.chatpractice.adapters.ChatMessageAdapter
import com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatMessageItem

class GoalsAchievedViewHolder(
    private val binding: ChatGoalsAchievedItemBinding,
    private val adapter: ChatMessageAdapter,
) : ChatMessageAdapter.ChatItemViewHolder(binding.root) {

    private var item: ChatMessageItem? = null

    init {
        itemView.context?.let { context ->
            binding.itemDataContainer.background = BackgroundFactory.INSTANCE.chatInfoItem(context)
        }
    }

    override fun bind(item: ChatMessageItem) {
        this.item = item
        binding.starsTextView.text =
            "⭐ ".repeat(maxOf(item.freeSpeakingCompletedTasksCount, 1)).trim()
        if (item.autoplay) {
            binding.root.postDelayed({
                adapter.onMessagePlaybackCompleted(bindingAdapterPosition)
            }, 500L)
        }
    }
}
