package com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders

import android.view.MotionEvent
import android.view.View
import androidx.constraintlayout.widget.ConstraintLayout
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.ChatMessageTextItemBinding
import com.lolaspeak.lolaspeak.modules.chatpractice.adapters.ChatMessageAdapter
import com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatMessageItem
import com.lolaspeak.lolaspeak.networking.DownloadImageTask

class ChatMessageTextViewHolder(
    private val binding: ChatMessageTextItemBinding,
    private val adapter: ChatMessageAdapter,
) : ChatMessageAdapter.ChatItemViewHolder(binding.root),
    ChatMessageAdapter.EnabledStateChatItemViewHolder {

    private var item: ChatMessageItem? = null

    init {
        binding.favoritesButton.setOnClickListener {
            if (adapter.interactionsEnabled) {
                adapter.onFavoritesClicked(bindingAdapterPosition)
            }
        }
        binding.translateButton.setOnTouchListener { view, event ->
            when (event.action) {
                MotionEvent.ACTION_DOWN -> {
                    if (adapter.interactionsEnabled) {
                        binding.messageTextView.visibility = View.GONE
                        binding.translationTextView.visibility = View.VISIBLE
                    }
                }
                MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> {
                    binding.messageTextView.visibility = View.VISIBLE
                    binding.translationTextView.visibility = View.GONE
                }
            }
            view.onTouchEvent(event)
        }
    }

    override fun bind(item: ChatMessageItem) {
        this.item = item
        binding.messageTextView.text = item.text
        binding.translationTextView.text = item.translation
        if (item.coverImage.isNotEmpty()) {
            DownloadImageTask(binding.messageImage).execute(item.coverImage, false, null)
            binding.messageImageContainer.visibility = View.VISIBLE
            (binding.messageImageContainer.layoutParams as ConstraintLayout.LayoutParams).horizontalBias =
                if (item.translation.isNotEmpty() || item.showFavorites) 1f else 0f
        } else {
            binding.messageImage.setImageResource(R.color.transparent)
            binding.messageImageContainer.visibility = View.GONE
            (binding.messageImageContainer.layoutParams as ConstraintLayout.LayoutParams).horizontalBias = 1f
        }
        binding.translateButton.visibility =
            if (item.translation.isEmpty()) View.GONE else View.VISIBLE
        binding.favoritesButton.visibility =
            if (item.showFavorites) View.VISIBLE else View.GONE
        binding.textMessageContainer.setBackgroundResource(item.partnerMessageTheme.backgroundRes)
        binding.textMessageContainer.setPadding(
            binding.textMessageContainer.paddingLeft,
            binding.textMessageContainer.paddingTop,
            binding.textMessageContainer.paddingRight,
            if (hasVisibleButtons) adapter.dp64 else adapter.dp16,
        )
        val minWidth = if (!item.showFavorites || item.translation.isEmpty()) {
            adapter.dp96
        } else {
            adapter.dp160
        }
        binding.messageTextView.minimumWidth = minWidth
        binding.translationTextView.minimumWidth = minWidth
        setEnabledState(adapter.isEnabled)
        if (item.autoplay) {
            binding.root.postDelayed({
                adapter.onMessagePlaybackCompleted(bindingAdapterPosition)
            }, 500L)
        }
    }

    private val hasVisibleButtons: Boolean
        get() {
            val currentItem = item ?: return false
            if (currentItem.showFavorites) return true
            if (currentItem.translation.isNotEmpty()) return true
            return currentItem.coverImage.isNotEmpty()
        }

    override fun setEnabledState(enabled: Boolean) {
        val alpha = if (enabled) 0.5f else 0.25f
        binding.favoritesButton.alpha = alpha
        binding.translateButton.alpha = alpha
    }
}
