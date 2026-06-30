package com.lolaspeak.lolaspeak.components

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.databinding.GenericListHeaderBinding

class GenericListHeaderAdapter(
    private val onCloseClickListener: () -> Unit,
) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    enum class CloseButtonType {
        ARROW,
        CROSS,
    }

    private var titlePaddingTop = 0
    private var titleText = ""
    private var closeButtonType = CloseButtonType.ARROW

    override fun getItemCount(): Int = 1

    fun setTitleText(value: String) {
        titleText = value
        notifyItemChanged(0)
    }

    fun setTitlePaddingTop(value: Int) {
        titlePaddingTop = value
        notifyItemChanged(0)
    }

    fun setCloseButtonType(type: CloseButtonType) {
        closeButtonType = type
        notifyItemChanged(0)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val binding = GenericListHeaderBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false,
        )
        return ListHeaderViewHolder(binding)
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        (holder as ListHeaderViewHolder).bind()
    }

    private inner class ListHeaderViewHolder(
        private val binding: GenericListHeaderBinding,
    ) : RecyclerView.ViewHolder(binding.root) {

        init {
            binding.arrowCloseButton.setOnClickListener { onCloseClickListener() }
            binding.crossCloseButton.setOnClickListener { onCloseClickListener() }
        }

        fun bind() {
            binding.titleLabel.text = titleText
            binding.titleLabel.setPadding(0, titlePaddingTop, 0, 0)
            binding.arrowCloseButton.visibility =
                if (closeButtonType == CloseButtonType.ARROW) View.VISIBLE else View.GONE
            binding.crossCloseButton.visibility =
                if (closeButtonType == CloseButtonType.CROSS) View.VISIBLE else View.GONE
        }
    }
}
