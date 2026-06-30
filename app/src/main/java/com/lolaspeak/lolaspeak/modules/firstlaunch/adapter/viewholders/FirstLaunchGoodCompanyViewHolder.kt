package com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders

import com.lolaspeak.lolaspeak.databinding.FirstLaunchGoodCompanyViewBinding
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.FirstLaunchPageAdapter

class FirstLaunchGoodCompanyViewHolder(
    private val binding: FirstLaunchGoodCompanyViewBinding,
) : FirstLaunchPageAdapter.FirstLaunchPageViewHolder(binding.root) {

    fun playAnimation() {
        val context = itemView.context ?: return
        val offset = -UIHelper.dip2px(context, 140f).toFloat()
        binding.usersView.animate().cancel()
        binding.usersView.alpha = 0f
        binding.usersView.translationY = offset
        binding.ratingsView.animate().cancel()
        binding.ratingsView.alpha = 0f
        binding.ratingsView.translationY = offset
        binding.averageRatingView.animate().cancel()
        binding.averageRatingView.alpha = 0f
        binding.averageRatingView.translationY = offset
        binding.usersView.animate()
            .alpha(1f)
            .translationY(0f)
            .setDuration(500L)
            .withLayer()
            .withEndAction {
                binding.ratingsView.animate()
                    .alpha(1f)
                    .translationY(0f)
                    .setDuration(500L)
                    .withLayer()
                    .withEndAction {
                        binding.averageRatingView.animate()
                            .alpha(1f)
                            .translationY(0f)
                            .setDuration(500L)
                            .withLayer()
                            .start()
                    }
                    .start()
            }
            .setStartDelay(300L)
            .start()
    }
}
