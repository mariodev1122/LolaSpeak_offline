package com.lolaspeak.lolaspeak.modules.wordspractice.adapters

import android.graphics.drawable.Drawable
import android.view.LayoutInflater
import android.view.MotionEvent
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.databinding.WordsPuzzleSourceWordItemBinding
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.wordspractice.model.PuzzleSourceWordItem

class PuzzleSourceWordItemAdapter(
    private val onItemClicked: (Int) -> Unit,
    private val onTextToSpeech: (String) -> Unit,
) : ListAdapter<PuzzleSourceWordItem, RecyclerView.ViewHolder>(PuzzleSourceWordItemDiffCallback()) {

    var isLocked: Boolean = false

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val binding = WordsPuzzleSourceWordItemBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false,
        )
        return PuzzleSourceWordItemViewHolder(binding)
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int, payloads: MutableList<Any>) {
        val payload = payloads.lastOrNull()
        if (payload is IsSelectedPayload) {
            (holder as PuzzleSourceWordItemViewHolder).bindIsSelected(payload.isSelected)
        } else {
            onBindViewHolder(holder, position)
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        (holder as PuzzleSourceWordItemViewHolder).bind(getItem(position))
    }

    inner class PuzzleSourceWordItemViewHolder(
        private val binding: WordsPuzzleSourceWordItemBinding,
    ) : RecyclerView.ViewHolder(binding.root) {

        private val normalBackground: Drawable
        private val selectedBackground: Drawable
        private var itemId: Int = -1
        private var isSelected: Boolean = false

        init {
            val context = itemView.context
            normalBackground = BackgroundFactory.INSTANCE.listItemNormal(context, 16f, 1f)
            selectedBackground = BackgroundFactory.INSTANCE.listItemSelected(context, 16f, 1f)
        }

        fun bind(item: PuzzleSourceWordItem) {
            itemView.setOnClickListener {
                if (isLocked || isSelected) {
                    return@setOnClickListener
                }
                onItemClicked(itemId)
            }
            itemView.setOnTouchListener { _, event ->
                if (isLocked || isSelected || event.action != MotionEvent.ACTION_DOWN) {
                    return@setOnTouchListener false
                }
                itemView.performHapticFeedback()
                onTextToSpeech(item.text)
                false
            }
            itemId = item.id
            binding.wordTextView.text = item.text
            bindIsSelected(item.isSelected)
        }

        fun bindIsSelected(selected: Boolean) {
            isSelected = selected
            if (selected) {
                binding.wordTextView.visibility = View.INVISIBLE
                binding.wordBackground.background = selectedBackground
            } else {
                binding.wordTextView.visibility = View.VISIBLE
                binding.wordBackground.background = normalBackground
            }
        }
    }

    private class PuzzleSourceWordItemDiffCallback : DiffUtil.ItemCallback<PuzzleSourceWordItem>() {
        override fun areItemsTheSame(oldItem: PuzzleSourceWordItem, newItem: PuzzleSourceWordItem): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: PuzzleSourceWordItem, newItem: PuzzleSourceWordItem): Boolean {
            return oldItem == newItem
        }

        override fun getChangePayload(oldItem: PuzzleSourceWordItem, newItem: PuzzleSourceWordItem): Any? {
            return if (oldItem.isSelected != newItem.isSelected) {
                IsSelectedPayload(newItem.isSelected)
            } else {
                super.getChangePayload(oldItem, newItem)
            }
        }
    }

    private data class IsSelectedPayload(val isSelected: Boolean)
}
