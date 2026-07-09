package com.lolaspeak.lolaspeak.modules.languagetest.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.google.android.flexbox.FlexDirection
import com.google.android.flexbox.FlexboxLayoutManager
import com.lolaspeak.lolaspeak.databinding.VocabularyTestPageBinding
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.FirstLaunchListItemAdapter
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchListItem
import com.lolaspeak.lolaspeak.modules.languagetest.model.VocabularyTestPage
import com.lolaspeak.lolaspeak.modules.languagetest.model.VocabularyTestWordsLevel

class VocabularyTestPageAdapter(
    val onSelectionChanged: (VocabularyTestWordsLevel, List<FirstLaunchListItem>) -> Unit,
) : ListAdapter<VocabularyTestPage, RecyclerView.ViewHolder>(ItemDiffCallBack()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val binding = VocabularyTestPageBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false,
        )
        return ItemViewHolder(binding)
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        (holder as ItemViewHolder).bind(getItem(position))
    }

    private inner class ItemViewHolder(
        private val binding: VocabularyTestPageBinding,
    ) : RecyclerView.ViewHolder(binding.root) {

        private var viewAdapter: FirstLaunchListItemAdapter? = null

        init {
            val flexboxLayoutManager = FlexboxLayoutManager(itemView.context)
            flexboxLayoutManager.flexDirection = FlexDirection.ROW
            binding.wordsPageRecycler.layoutManager = flexboxLayoutManager
        }

        fun bind(item: VocabularyTestPage) {
            binding.wordsPageTitle.setText(item.level.titleRes)
            viewAdapter = FirstLaunchListItemAdapter(
                itemsMatchParentWidth = false,
                multiselect = true,
                onItemSelected = { listItem ->
                    val updatedItems = item.items.map { current ->
                        if (current == listItem) {
                            current.copy(selected = !current.selected)
                        } else {
                            current.copy(selected = false)
                        }
                    }
                    item.items = updatedItems
                    viewAdapter?.submitList(item.items)
                    onSelectionChanged(item.level, item.items)
                },
            )
            binding.wordsPageRecycler.adapter = viewAdapter
            viewAdapter?.submitList(item.items)
        }
    }

    private class ItemDiffCallBack : DiffUtil.ItemCallback<VocabularyTestPage>() {
        override fun areItemsTheSame(oldItem: VocabularyTestPage, newItem: VocabularyTestPage): Boolean {
            return oldItem.level == newItem.level
        }

        override fun areContentsTheSame(oldItem: VocabularyTestPage, newItem: VocabularyTestPage): Boolean {
            return oldItem == newItem
        }
    }
}
