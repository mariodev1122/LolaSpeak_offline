package com.lolaspeak.lolaspeak.modules.studybuddyreward.adapters

import android.content.Context
import android.content.res.Resources
import android.transition.ChangeBounds
import android.transition.TransitionManager
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.ViewGroup.LayoutParams
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.StudyBuddyResultGroupBinding
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.studybuddyreward.model.StudyBuddyResultGroup

class StudyBuddyResultGroupAdapter(
    private val groups: List<StudyBuddyResultGroup>,
) : RecyclerView.Adapter<StudyBuddyResultGroupAdapter.StudyBuddyResultGroupViewHolder>() {

    private var expandedPosition: Int = groups.indexOfFirst { it.isExpanded }
    private var initialBinding: Boolean = true

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): StudyBuddyResultGroupViewHolder {
        val binding = StudyBuddyResultGroupBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false,
        )
        return StudyBuddyResultGroupViewHolder(binding)
    }

    override fun onBindViewHolder(holder: StudyBuddyResultGroupViewHolder, position: Int) {
        holder.bind(groups[position])
    }

    override fun getItemCount(): Int = groups.size

    inner class StudyBuddyResultGroupViewHolder(
        private val binding: StudyBuddyResultGroupBinding,
    ) : RecyclerView.ViewHolder(binding.root) {

        private var group: StudyBuddyResultGroup? = null
        private val itemsAdapter = StudyBuddyResultItemAdapter()

        init {
            itemView.context?.let { context ->
                itemView.background = BackgroundFactory.INSTANCE.cardViewNormal(context, 0f, 0f)
            }
            binding.recyclerView.adapter = itemsAdapter
            binding.recyclerView.layoutManager = LinearLayoutManager(itemView.context)
            binding.headerContainer.setOnClickListener { view ->
                view.performHapticFeedback()
                initialBinding = false
                val position = bindingAdapterPosition
                if (position == RecyclerView.NO_POSITION) return@setOnClickListener

                if (expandedPosition == position) {
                    groups[position].isExpanded = false
                    notifyItemChanged(position)
                    expandedPosition = -1
                } else {
                    if (expandedPosition >= 0) {
                        groups[expandedPosition].isExpanded = false
                        notifyItemChanged(expandedPosition)
                    }
                    groups[position].isExpanded = true
                    notifyItemChanged(position)
                    expandedPosition = position
                }
                val parent = itemView.parent as? ViewGroup ?: return@setOnClickListener
                TransitionManager.beginDelayedTransition(parent, ChangeBounds())
            }
        }

        fun bind(group: StudyBuddyResultGroup) {
            this.group = group
            val context = itemView.context ?: return

            binding.amountTextView.text = group.items.size.toString()
            if (group.isCorrect) {
                binding.amountTextView.setTextColor(context.getColor(R.color.warnings_green))
                binding.headerTextView.setTextColor(context.getColor(R.color.warnings_green))
                binding.headerTextView.setText(R.string.screen_study_buddy_result_correct)
                binding.headerTextView.setCompoundDrawablesRelativeWithIntrinsicBounds(
                    R.drawable.ic_green_tick_in_circle_24, 0, 0, 0,
                )
            } else {
                binding.amountTextView.setTextColor(context.getColor(R.color.warnings_red))
                binding.headerTextView.setTextColor(context.getColor(R.color.warnings_red))
                binding.headerTextView.setText(R.string.screen_study_buddy_result_incorrect)
                binding.headerTextView.setCompoundDrawablesRelativeWithIntrinsicBounds(
                    R.drawable.ic_red_cross_in_circle_24, 0, 0, 0,
                )
            }
            itemsAdapter.submitList(group.items)

            if (group.isExpanded) {
                itemView.layoutParams = itemView.layoutParams.apply { height = LayoutParams.WRAP_CONTENT }
                if (initialBinding) {
                    binding.chevronIcon.rotation = 180f
                } else {
                    binding.chevronIcon.animate().rotation(180f).setDuration(300).withLayer().start()
                }
            } else {
                binding.recyclerView.layoutParams = binding.recyclerView.layoutParams.apply {
                    height = binding.recyclerView.height
                }
                itemView.layoutParams = itemView.layoutParams.apply {
                    height = (64 * Resources.getSystem().displayMetrics.density).toInt()
                }
                if (initialBinding) {
                    binding.chevronIcon.rotation = 0f
                } else {
                    binding.chevronIcon.animate().rotation(0f).setDuration(300).withLayer().start()
                }
            }
        }
    }
}
