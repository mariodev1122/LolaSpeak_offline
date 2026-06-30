package com.lolaspeak.lolaspeak.modules.shortonboarding.activity

import android.os.Bundle
import android.view.View
import androidx.activity.OnBackPressedCallback
import androidx.viewpager2.widget.ViewPager2
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.databinding.ActivityShortOnboardingBinding
import com.lolaspeak.lolaspeak.extensions.getViewHolderAt
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.shortonboarding.ShortOnboardingConfigurator
import com.lolaspeak.lolaspeak.modules.shortonboarding.adapters.ShortOnboardingPageAdapter
import com.lolaspeak.lolaspeak.modules.shortonboarding.interactor.ShortOnboardingInteractorInput
import com.lolaspeak.lolaspeak.modules.shortonboarding.model.ShortOnboardingPageItem
import com.lolaspeak.lolaspeak.modules.shortonboarding.router.ShortOnboardingRouterInput

class ShortOnboardingActivity : LocalizedActivity(), ShortOnboardingActivityInput {

    private lateinit var interactor: ShortOnboardingInteractorInput
    private lateinit var router: ShortOnboardingRouterInput
    private lateinit var binding: ActivityShortOnboardingBinding
    private val shortOnboardingPageAdapter = ShortOnboardingPageAdapter()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityShortOnboardingBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ShortOnboardingConfigurator.configure(this)
        configureView()
        interactor.initialize()
    }

    fun configure(interactor: ShortOnboardingInteractorInput, router: ShortOnboardingRouterInput) {
        this.interactor = interactor
        this.router = router
    }

    private fun configureView() {
        val normalBackground = BackgroundFactory.INSTANCE.segmentedProgressNormal(this, 24f, 1f)
        val currentBackground = BackgroundFactory.INSTANCE.segmentedProgressCurrent(this, 24f, 1f)
        binding.progressBar.setNormalBackground(normalBackground)
        binding.progressBar.setCurrentBackground(currentBackground)
        binding.progressBar.setPassedBackground(currentBackground)
        binding.nextButton.background = BackgroundFactory.INSTANCE.primaryButton(this, 24f, 1f)
        binding.nextButton.setOnClickListener { view ->
            view.performHapticFeedback()
            interactor.requestNextPage()
        }
        binding.contentPager.offscreenPageLimit = 1
        binding.contentPager.isUserInputEnabled = false
        binding.contentPager.adapter = shortOnboardingPageAdapter
        binding.contentPager.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                super.onPageSelected(position)
                val viewHolder = binding.contentPager.getViewHolderAt(position)
                val videoItemViewHolder = viewHolder as? ShortOnboardingPageAdapter.VideoItemViewHolder
                binding.contentPager.post {
                    videoItemViewHolder?.seekToStart()
                    binding.contentPager.postDelayed({
                        videoItemViewHolder?.startPlayback()
                    }, 300L)
                }
            }
        })
        setupBackPressedHandler()
    }

    private fun setupBackPressedHandler() {
        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                interactor.requestPrevPage()
            }
        })
    }

    override fun displayPages(pages: List<ShortOnboardingPageItem>) {
        shortOnboardingPageAdapter.submitList(pages)
        binding.progressBar.initialize(pages.size, 1)
    }

    override fun displayPage(index: Int) {
        binding.contentPager.currentItem = index
        binding.progressBar.setProgress(index + 1)
    }

    override fun displayWhatYouGetPaging(index: Int) {
        val viewHolder = binding.contentPager.getViewHolderAt(index)
        (viewHolder as? ShortOnboardingPageAdapter.WhatYouGetViewHolder)?.startPaging()
    }

    override fun displayFreeTrialEnabled(index: Int) {
        binding.progressBar.visibility = View.GONE
        binding.nextButton.visibility = View.GONE
        val viewHolder = binding.contentPager.getViewHolderAt(index)
        (viewHolder as? ShortOnboardingPageAdapter.FreeTrialItemViewHolder)?.playAnimation {
            interactor.requestNextPage()
        }
    }

    override fun displayPaywall() {
        router.openPaywall()
    }

    override fun displayLanguagesActivity() {
        router.openLanguagesActivity()
    }

    companion object {
        const val FREE_TRIAL_AVAILABLE_EXTRA = "FREE_TRIAL_AVAILABLE_EXTRA"
        const val FREE_TRIAL_DAYS_EXTRA = "FREE_TRIAL_DAYS_EXTRA"
        const val IS_SUBSCRIBED_EXTRA = "IS_SUBSCRIBED_EXTRA"
    }
}
