package com.lolaspeak.lolaspeak.modules.grammardetails.adapters

import android.transition.ChangeBounds
import android.transition.TransitionManager
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.databinding.GrammarDetailsItemBinding
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.grammardetails.model.GrammarDetailsItem

class GrammarDetailsItemAdapter(
    private val items: List<GrammarDetailsItem>,
) : RecyclerView.Adapter<GrammarDetailsItemAdapter.GrammarDetailsItemViewHolder>() {

    private var expandedPosition = items.indexOfFirst { it.isExpanded }
    private var initialBinding = true

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): GrammarDetailsItemViewHolder {
        val binding = GrammarDetailsItemBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false,
        )
        return GrammarDetailsItemViewHolder(binding)
    }

    override fun onBindViewHolder(holder: GrammarDetailsItemViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int = items.size

    inner class GrammarDetailsItemViewHolder(
        private val binding: GrammarDetailsItemBinding,
    ) : RecyclerView.ViewHolder(binding.root) {

        init {
            itemView.context?.let { context ->
                itemView.background = BackgroundFactory.INSTANCE.cardViewNormal(context, 0f, 0f)
            }
            binding.headerContainer.setOnClickListener {
                initialBinding = false
                val position = bindingAdapterPosition
                if (position == -1) return@setOnClickListener

                if (expandedPosition == position) {
                    items[position].isExpanded = false
                    notifyItemChanged(position)
                    expandedPosition = -1
                } else {
                    if (expandedPosition >= 0) {
                        items[expandedPosition].isExpanded = false
                        notifyItemChanged(expandedPosition)
                    }
                    items[position].isExpanded = true
                    notifyItemChanged(position)
                    expandedPosition = position
                }
                val parent = itemView.parent as? ViewGroup ?: return@setOnClickListener
                TransitionManager.beginDelayedTransition(parent, ChangeBounds())
            }
            binding.correctionRecyclerView.layoutManager =
                LinearLayoutManager(itemView.context)
        }

        fun bind(item: GrammarDetailsItem) {
            binding.headerTextView.text = item.item.explanations
            binding.contentTextView.text = item.item.explanations

            val correctionAdapter = GrammarCorrectionAdapter()
            binding.correctionRecyclerView.adapter = correctionAdapter
            correctionAdapter.submitList(item.item.corrections)

            val collapsedHeight = (68 * itemView.resources.displayMetrics.density).toInt()
            val params = itemView.layoutParams

            if (item.isExpanded) {
                params.height = ViewGroup.LayoutParams.WRAP_CONTENT
                itemView.layoutParams = params
                if (initialBinding) {
                    binding.headerTextView.alpha = 0f
                    binding.contentContainer.alpha = 1f
                    binding.chevronIcon.rotation = 180f
                    binding.grammarDetailsHeaderTextGradient.alpha = 0f
                } else {
                    binding.headerTextView.animate().alpha(0f).setDuration(300).withLayer().start()
                    binding.contentContainer.animate().alpha(1f).setDuration(300).withLayer().start()
                    binding.chevronIcon.animate().rotation(180f).setDuration(300).withLayer().start()
                    binding.grammarDetailsHeaderTextGradient.animate()
                        .alpha(0f).setDuration(300).withLayer().start()
                }
            } else {
                params.height = collapsedHeight
                itemView.layoutParams = params
                if (initialBinding) {
                    binding.headerTextView.alpha = 1f
                    binding.contentContainer.alpha = 0f
                    binding.chevronIcon.rotation = 0f
                    binding.grammarDetailsHeaderTextGradient.alpha = 1f
                } else {
                    binding.headerTextView.animate().alpha(1f).setDuration(300).withLayer().start()
                    binding.contentContainer.animate().alpha(0f).setDuration(300).withLayer().start()
                    binding.chevronIcon.animate().rotation(0f).setDuration(300).withLayer().start()
                    binding.grammarDetailsHeaderTextGradient.animate()
                        .alpha(1f).setDuration(300).withLayer().start()
                }
            }
        }
    }
}
