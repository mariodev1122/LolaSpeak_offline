package com.lolaspeak.lolaspeak.components

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.databinding.SpeakListHeaderBinding
import com.lolaspeak.lolaspeak.modules.contentfilter.components.ContentFilterComponent
import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilter
import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilterKind
import com.lolaspeak.lolaspeak.modules.speak.model.SpeakPracticeType

class SpeakListHeaderAdapter(
    private val onCloseClickListener: () -> Unit,
    private val onRemoveFilterClickListener: () -> Unit = {},
    private val onFilterButtonClickListener: (ContentFilterKind) -> Unit = {},
) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    private var practiceKind: SpeakPracticeType? = null
    private var isFilterVisible: Boolean = false
    private var contentFilter: ContentFilter? = null

    override fun getItemCount(): Int = 1

    fun setData(practiceKind: SpeakPracticeType, isFilterVisible: Boolean) {
        this.practiceKind = practiceKind
        this.isFilterVisible = isFilterVisible
        notifyItemChanged(0)
    }

    fun setFilter(contentFilter: ContentFilter) {
        this.contentFilter = contentFilter
        notifyItemChanged(0)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val binding = SpeakListHeaderBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false,
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        (holder as ViewHolder).bind()
    }

    private inner class ViewHolder(
        private val binding: SpeakListHeaderBinding,
    ) : RecyclerView.ViewHolder(binding.root) {

        init {
            binding.closeButton.setOnClickListener { onCloseClickListener() }
            binding.contentFilterComponent.setOnFilterButtonClickListener { kind ->
                onFilterButtonClickListener(kind)
            }
            binding.contentFilterComponent.setOnRemoveButtonClickListener {
                contentFilter = null
                onRemoveFilterClickListener()
            }
        }

        fun bind() {
            val kind = practiceKind
            if (kind != null) {
                binding.iconImage.visibility = View.VISIBLE
                binding.iconImage.setImageResource(kind.iconRes)
                binding.titleLabel.setText(kind.titleRes)
            } else {
                binding.iconImage.visibility = View.GONE
                binding.titleLabel.text = ""
            }
            binding.contentFilterComponent.visibility =
                if (isFilterVisible) View.VISIBLE else View.GONE
            val filter = contentFilter
            if (filter != null) {
                binding.contentFilterComponent.setFilter(filter)
            }
        }
    }
}
