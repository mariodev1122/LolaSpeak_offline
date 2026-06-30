package com.lolaspeak.lolaspeak.modules.wordspractice.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.WordsFillInBlankWordItemBinding
import com.lolaspeak.lolaspeak.extensions.isSmallScreen
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.wordspractice.model.FillInBlanksWordItem
import kotlin.math.roundToInt

class FillInBlanksWordItemAdapter :
    ListAdapter<FillInBlanksWordItem, RecyclerView.ViewHolder>(FillInBlanksWordItemDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val binding = WordsFillInBlankWordItemBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false,
        )
        return FillInBlanksWordItemViewHolder(binding)
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int, payloads: MutableList<Any>) {
        val payload = payloads.lastOrNull()
        if (payload is WordItemStateAndTextPayload) {
            (holder as FillInBlanksWordItemViewHolder).bindItemStateAndText(payload.state, payload.text)
        } else {
            onBindViewHolder(holder, position)
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        (holder as FillInBlanksWordItemViewHolder).bind(getItem(position))
    }

    inner class FillInBlanksWordItemViewHolder(
        private val binding: WordsFillInBlankWordItemBinding,
    ) : RecyclerView.ViewHolder(binding.root) {

        init {
            binding.blankBackground.background = BackgroundFactory.INSTANCE.listItemNormal(
                itemView.context,
                16f,
                1f,
            )
        }

        fun bind(item: FillInBlanksWordItem) {
            if (item.isBlank) {
                val maxTextWidth = item.options.maxOfOrNull { option ->
                    binding.wordTextViewBlank.paint.measureText(option)
                }
                val context = itemView.context
                if (maxTextWidth != null && !maxTextWidth.isNaN()) {
                    val horizontalPadding = UIHelper.dip2px(
                        context,
                        if (context.isSmallScreen()) 12f else 20f,
                    )
                    itemView.layoutParams = itemView.layoutParams.apply {
                        width = (maxTextWidth + horizontalPadding).roundToInt()
                    }
                }
                binding.wordTextViewNormal.visibility = View.GONE
                binding.wordTextViewBlank.visibility = View.VISIBLE
                binding.blankBackground.visibility = View.VISIBLE
            } else {
                itemView.layoutParams = itemView.layoutParams.apply {
                    width = ViewGroup.LayoutParams.WRAP_CONTENT
                }
                binding.wordTextViewNormal.visibility = View.VISIBLE
                binding.wordTextViewBlank.visibility = View.GONE
                binding.blankBackground.visibility = View.GONE
            }
            bindItemStateAndText(item.state, item.text)
        }

        fun bindItemStateAndText(state: FillInBlanksWordItem.State, text: String) {
            val context = itemView.context ?: return
            val colorRes = when (state) {
                FillInBlanksWordItem.State.NORMAL -> R.color.text_label01
                FillInBlanksWordItem.State.CORRECT -> R.color.warnings_green
                FillInBlanksWordItem.State.INCORRECT -> R.color.warnings_red
            }
            val color = context.getColor(colorRes)
            binding.wordTextViewNormal.setTextColor(color)
            binding.wordTextViewBlank.setTextColor(color)
            binding.wordTextViewNormal.text = text
            binding.wordTextViewBlank.text = text
        }
    }

    private class FillInBlanksWordItemDiffCallback : DiffUtil.ItemCallback<FillInBlanksWordItem>() {
        override fun areItemsTheSame(oldItem: FillInBlanksWordItem, newItem: FillInBlanksWordItem): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: FillInBlanksWordItem, newItem: FillInBlanksWordItem): Boolean {
            return oldItem == newItem
        }

        override fun getChangePayload(oldItem: FillInBlanksWordItem, newItem: FillInBlanksWordItem): Any? {
            return if (oldItem.state != newItem.state || oldItem.text != newItem.text) {
                WordItemStateAndTextPayload(newItem.state, newItem.text)
            } else {
                super.getChangePayload(oldItem, newItem)
            }
        }
    }

    private data class WordItemStateAndTextPayload(
        val state: FillInBlanksWordItem.State,
        val text: String,
    )
}
