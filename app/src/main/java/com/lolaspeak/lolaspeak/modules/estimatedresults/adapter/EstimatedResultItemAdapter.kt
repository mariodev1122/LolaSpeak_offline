package com.lolaspeak.lolaspeak.modules.estimatedresults.adapter

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.databinding.EstimatedResultItemBinding
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.estimatedresults.model.EstimatedResultItem

class EstimatedResultItemAdapter :
    ListAdapter<EstimatedResultItem, RecyclerView.ViewHolder>(ItemDiffCallBack()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val binding = EstimatedResultItemBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false,
        )
        return EstimatedResultItemViewHolder(binding)
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        (holder as EstimatedResultItemViewHolder).bind(getItem(position))
    }

    inner class EstimatedResultItemViewHolder(
        private val binding: EstimatedResultItemBinding,
    ) : RecyclerView.ViewHolder(binding.root) {

        private var item: EstimatedResultItem? = null
        private var animationPlayed = false

        init {
            binding.root.background = BackgroundFactory.INSTANCE.cardViewNormal(itemView.context, 0f, 0f)
        }

        fun bind(item: EstimatedResultItem) {
            this.item = item
            val context = binding.root.context ?: return
            binding.periodText.text = context.getString(item.periodRes, item.periodValue)
            if (item.resultValue != 0) {
                binding.resultDescriptionLastText.visibility = View.GONE
                binding.resultValueText.visibility = View.VISIBLE
                binding.resultDescriptionText.visibility = View.VISIBLE
                binding.resultValueText.text = item.resultValue.toString()
                binding.resultDescriptionText.text = context.resources.getQuantityString(
                    item.resultDescription,
                    item.resultValue,
                )
            } else {
                binding.resultDescriptionLastText.visibility = View.VISIBLE
                binding.resultValueText.visibility = View.GONE
                binding.resultDescriptionText.visibility = View.GONE
            }
            binding.coverImage.setImageResource(item.coverImage)
            binding.learnToText.setText(item.learnToText)
        }

        fun playAnimation() {
            if (animationPlayed) return
            animationPlayed = true
            binding.resultDescriptionText.animate().alpha(1f).setDuration(200L).withLayer().start()
            binding.resultValueText.animate()
                .scaleX(1.2f)
                .scaleY(1.2f)
                .setDuration(100L)
                .withLayer()
                .withEndAction {
                    item?.resultColor?.let { color ->
                        binding.resultValueText.setTextColor(Color.parseColor(color))
                    }
                    binding.resultValueText.animate().scaleX(1f).scaleY(1f).setDuration(100L).withLayer().start()
                }
                .start()
            binding.resultDescriptionLastText.animate()
                .alpha(1f)
                .setDuration(200L)
                .withLayer()
                .withEndAction {
                    binding.resultDescriptionLastText.animate()
                        .scaleX(1.2f)
                        .scaleY(1.2f)
                        .setDuration(100L)
                        .withLayer()
                        .withEndAction {
                            item?.resultColor?.let { color ->
                                binding.resultDescriptionLastText.setTextColor(Color.parseColor(color))
                            }
                            binding.resultDescriptionLastText.animate()
                                .scaleX(1f)
                                .scaleY(1f)
                                .setDuration(100L)
                                .withLayer()
                                .start()
                        }
                        .start()
                }
                .start()
        }
    }

    private class ItemDiffCallBack : DiffUtil.ItemCallback<EstimatedResultItem>() {
        override fun areItemsTheSame(oldItem: EstimatedResultItem, newItem: EstimatedResultItem): Boolean {
            return oldItem.position == newItem.position
        }

        override fun areContentsTheSame(oldItem: EstimatedResultItem, newItem: EstimatedResultItem): Boolean {
            return oldItem == newItem
        }
    }
}
