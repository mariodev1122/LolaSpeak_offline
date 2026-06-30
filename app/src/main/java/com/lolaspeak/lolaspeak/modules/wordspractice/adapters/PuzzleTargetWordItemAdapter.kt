package com.lolaspeak.lolaspeak.modules.wordspractice.adapters

import android.content.res.Resources
import android.view.LayoutInflater
import android.view.MotionEvent
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.WordsPuzzleTargetWordItemBinding
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.wordspractice.model.PuzzleTargetWordItem
import kotlin.math.abs

class PuzzleTargetWordItemAdapter(
    private val onItemDrag: (RecyclerView.ViewHolder) -> Unit,
    private val onItemClicked: (Int) -> Unit,
    private val onTextToSpeech: (String) -> Unit,
) : ListAdapter<PuzzleTargetWordItem, RecyclerView.ViewHolder>(PuzzleTargetWordItemDiffCallback()) {

    var isLocked: Boolean = false

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val binding = WordsPuzzleTargetWordItemBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false,
        )
        return PuzzleTargetWordItemViewHolder(binding)
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int, payloads: MutableList<Any>) {
        val payload = payloads.lastOrNull()
        if (payload is StatePayload) {
            (holder as PuzzleTargetWordItemViewHolder).bindItemState(payload.state)
        } else {
            onBindViewHolder(holder, position)
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        (holder as PuzzleTargetWordItemViewHolder).bind(getItem(position))
    }

    inner class PuzzleTargetWordItemViewHolder(
        private val binding: WordsPuzzleTargetWordItemBinding,
    ) : RecyclerView.ViewHolder(binding.root) {

        private val dragThreshold = (2 * Resources.getSystem().displayMetrics.density).toInt()
        private var startX = 0f
        private var startY = 0f

        init {
            binding.wordBackground.background = BackgroundFactory.INSTANCE.listItemNormal(
                itemView.context,
                12f,
                1f,
            )
        }

        fun bind(item: PuzzleTargetWordItem) {
            itemView.setOnTouchListener { _, event ->
                if (isLocked) {
                    return@setOnTouchListener false
                }
                when (event.action) {
                    MotionEvent.ACTION_DOWN -> {
                        itemView.performHapticFeedback()
                        onTextToSpeech(item.text)
                        startX = event.x
                        startY = event.y
                        false
                    }
                    MotionEvent.ACTION_UP -> {
                        if (isClick(event)) {
                            onItemClicked(item.id)
                        }
                        startX = 0f
                        startY = 0f
                        false
                    }
                    MotionEvent.ACTION_MOVE -> {
                        if (isClick(event)) {
                            false
                        } else {
                            onItemDrag(this)
                            false
                        }
                    }
                    else -> false
                }
            }
            binding.wordTextView.text = item.text
            bindItemState(item.state)
        }

        fun bindItemState(state: PuzzleTargetWordItem.State) {
            val context = itemView.context ?: return
            val colorRes = when (state) {
                PuzzleTargetWordItem.State.NORMAL -> R.color.text_label01
                PuzzleTargetWordItem.State.INCORRECT -> R.color.warnings_red
            }
            binding.wordTextView.setTextColor(context.getColor(colorRes))
        }

        private fun isClick(event: MotionEvent): Boolean {
            return abs(event.x - startX) <= dragThreshold && abs(event.y - startY) <= dragThreshold
        }
    }

    private class PuzzleTargetWordItemDiffCallback : DiffUtil.ItemCallback<PuzzleTargetWordItem>() {
        override fun areItemsTheSame(oldItem: PuzzleTargetWordItem, newItem: PuzzleTargetWordItem): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: PuzzleTargetWordItem, newItem: PuzzleTargetWordItem): Boolean {
            return oldItem == newItem
        }

        override fun getChangePayload(oldItem: PuzzleTargetWordItem, newItem: PuzzleTargetWordItem): Any? {
            return if (oldItem.state != newItem.state) {
                StatePayload(newItem.state)
            } else {
                super.getChangePayload(oldItem, newItem)
            }
        }
    }

    private data class StatePayload(val state: PuzzleTargetWordItem.State)
}
