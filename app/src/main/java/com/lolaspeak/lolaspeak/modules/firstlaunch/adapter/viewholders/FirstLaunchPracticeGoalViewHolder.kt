package com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders

import com.google.android.flexbox.FlexboxLayoutManager
import com.lolaspeak.lolaspeak.databinding.FirstLaunchPracticeGoalViewBinding
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.FirstLaunchListItemAdapter
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.FirstLaunchPageAdapter
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchListItem
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchPageItem
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.PracticeGoal

class FirstLaunchPracticeGoalViewHolder(
    private val binding: FirstLaunchPracticeGoalViewBinding,
    private val parentAdapter: FirstLaunchPageAdapter,
) : FirstLaunchPageAdapter.FirstLaunchPageViewHolder(binding.root) {

    private var viewAdapter: FirstLaunchListItemAdapter? = null

    init {
        binding.practiceGoalRecycler.layoutManager = FlexboxLayoutManager(itemView.context).apply {
            flexDirection = com.google.android.flexbox.FlexDirection.ROW
        }
    }

    override fun bind(item: FirstLaunchPageItem) {
        super.bind(item)
        item.items.firstOrNull { it.selected }?.let { onItemSelected(it) }
        val listAdapter = FirstLaunchListItemAdapter(
            item.itemsMatchParentWidth,
            item.multiselect,
        ) { listItem -> onItemSelected(item, listItem) }.also {
            viewAdapter = it
        }
        binding.practiceGoalRecycler.adapter = listAdapter
        listAdapter.submitList(item.items)
    }

    private fun onItemSelected(page: FirstLaunchPageItem, listItem: FirstLaunchListItem) {
        val updated = page.items.map { item ->
            when {
                page.multiselect && item == listItem -> item.copy(selected = !item.selected)
                page.multiselect -> item
                item == listItem -> item.copy(selected = true)
                else -> item.copy(selected = false)
            }
        }
        page.items = updated
        viewAdapter?.submitList(page.items)
        val selected = page.items.filter { it.selected }
        parentAdapter.onItemsSelected(page.type, selected)
        onItemSelected(listItem)
    }

    private fun onItemSelected(item: FirstLaunchListItem) {
        val practiceGoal = PracticeGoal.entries.firstOrNull { it.name == item.value } ?: return
        binding.descriptionTextView.setText(practiceGoal.descriptionResource)
        binding.graphImageOverlay.setImageResource(practiceGoal.graphResource)
        binding.graphImageOverlay.animate()
            .alpha(1f)
            .setDuration(400L)
            .withLayer()
            .withEndAction {
                binding.graphImageOverlay.alpha = 0f
                binding.graphImageBase.setImageResource(practiceGoal.graphResource)
            }
    }
}
