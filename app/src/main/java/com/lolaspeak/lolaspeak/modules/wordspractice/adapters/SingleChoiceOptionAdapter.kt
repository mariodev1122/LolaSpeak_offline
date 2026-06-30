package com.lolaspeak.lolaspeak.modules.wordspractice.adapters

import android.graphics.drawable.Drawable
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.WordsPairsTextOptionBinding
import com.lolaspeak.lolaspeak.databinding.WordsSingleChoiceOptionBinding
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.wordspractice.model.SingleChoiceOption

class SingleChoiceOptionAdapter(
    private val isPairs: Boolean,
    private val allowTwoLinesText: Boolean,
    private val onOptionSelected: (Int) -> Unit,
) : ListAdapter<SingleChoiceOption, RecyclerView.ViewHolder>(SingleChoiceOptionDiffCallBack()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        return if (isPairs) {
            SingleChoiceOptionViewHolder(
                WordsPairsTextOptionBinding.inflate(inflater, parent, false),
            )
        } else {
            SingleChoiceOptionViewHolder(
                WordsSingleChoiceOptionBinding.inflate(inflater, parent, false),
            )
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        (holder as SingleChoiceOptionViewHolder).bind(getItem(position))
    }

    inner class SingleChoiceOptionViewHolder private constructor(
        itemView: View,
        private val optionText: TextView,
        private val resultIcon: View,
    ) : RecyclerView.ViewHolder(itemView) {

        private val normalBackground: Drawable
        private val selectedBackground: Drawable
        private val correctBackground: Drawable
        private val incorrectBackground: Drawable
        private var currentState = SingleChoiceOption.State.NORMAL

        constructor(binding: WordsSingleChoiceOptionBinding) : this(
            binding.root,
            binding.optionText,
            binding.resultIcon,
        )

        constructor(binding: WordsPairsTextOptionBinding) : this(
            binding.root,
            binding.optionText,
            binding.resultIcon,
        )

        init {
            val context = itemView.context
            normalBackground = BackgroundFactory.INSTANCE.listItemNormal(context, 0f, 0f)
            selectedBackground = BackgroundFactory.INSTANCE.listItemSelected(context, 0f, 0f)
            correctBackground = BackgroundFactory.INSTANCE.listItemCorrect(context, 0f, 0f)
            incorrectBackground = BackgroundFactory.INSTANCE.listItemIncorrect(context, 0f, 0f)
        }

        fun bind(item: SingleChoiceOption) {
            itemView.setOnClickListener { onOptionClick(item.id) }
            optionText.maxLines = if (allowTwoLinesText && item.word.contains(' ')) 2 else 1
            optionText.text = item.word
            bindOptionState(item.state)
        }

        private fun onOptionClick(id: Int) {
            if (currentState == SingleChoiceOption.State.NORMAL) {
                itemView.performHapticFeedback()
                onOptionSelected(id)
            }
        }

        fun bindOptionState(state: SingleChoiceOption.State) {
            currentState = state
            val context = itemView.context ?: return
            optionText.setTextColor(context.getColor(R.color.text_label01))
            resultIcon.alpha = 0f

            when (state) {
                SingleChoiceOption.State.NORMAL -> itemView.background = normalBackground
                SingleChoiceOption.State.SELECTED,
                SingleChoiceOption.State.SELECTED_PLAYING,
                -> itemView.background = selectedBackground
                SingleChoiceOption.State.SELECTED_CORRECT_TEXT,
                SingleChoiceOption.State.SELECTED_CORRECT_WAVE,
                -> {
                    optionText.setTextColor(context.getColor(R.color.warnings_green))
                    itemView.background = correctBackground
                }
                SingleChoiceOption.State.SELECTED_INCORRECT -> {
                    optionText.setTextColor(context.getColor(R.color.warnings_red))
                    resultIcon.setBackgroundResource(R.drawable.ic_cross_in_red_circle_20)
                    resultIcon.alpha = 1f
                    itemView.background = incorrectBackground
                }
                SingleChoiceOption.State.CORRECT -> {
                    optionText.setTextColor(context.getColor(R.color.warnings_green))
                    resultIcon.setBackgroundResource(R.drawable.ic_tick_in_green_circle_20)
                    resultIcon.alpha = 1f
                    itemView.background = correctBackground
                }
                SingleChoiceOption.State.DISABLED_TEXT,
                SingleChoiceOption.State.DISABLED_WAVE,
                -> itemView.background = normalBackground
            }
        }
    }

    private class SingleChoiceOptionDiffCallBack : DiffUtil.ItemCallback<SingleChoiceOption>() {
        override fun areItemsTheSame(
            oldItem: SingleChoiceOption,
            newItem: SingleChoiceOption,
        ): Boolean = oldItem.id == newItem.id

        override fun areContentsTheSame(
            oldItem: SingleChoiceOption,
            newItem: SingleChoiceOption,
        ): Boolean = oldItem == newItem
    }
}
