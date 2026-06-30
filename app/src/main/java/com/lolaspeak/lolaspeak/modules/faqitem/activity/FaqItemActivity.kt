package com.lolaspeak.lolaspeak.modules.faqitem.activity

import android.os.Bundle
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.databinding.ActivityFaqItemBinding
import com.lolaspeak.lolaspeak.extensions.isRtl
import com.lolaspeak.lolaspeak.modules.faqitem.FaqItemConfigurator
import com.lolaspeak.lolaspeak.modules.faqitem.interactor.FaqItemInteractorInput
import com.lolaspeak.lolaspeak.modules.faqitem.router.FaqItemRouterInput
import com.lolaspeak.lolaspeak.networking.model.faq.FaqItem
import com.r0adkll.slidr.Slidr

class FaqItemActivity : LocalizedActivity(), FaqItemActivityInput {

    private lateinit var interactor: FaqItemInteractorInput
    private lateinit var router: FaqItemRouterInput
    private lateinit var binding: ActivityFaqItemBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityFaqItemBinding.inflate(layoutInflater)
        setContentView(binding.root)
        if (!resources.isRtl) {
            Slidr.attach(this)
        }
        FaqItemConfigurator.configure(this)
        configureView()
        interactor.initialize()
    }

    fun configure(interactor: FaqItemInteractorInput, router: FaqItemRouterInput) {
        this.interactor = interactor
        this.router = router
    }

    private fun configureView() {
        binding.closeButton.setOnClickListener {
            interactor.close()
        }
    }

    override fun close() {
        router.close()
    }

    override fun displayFaqItem(item: FaqItem) {
        binding.titleTextView.text = item.name
        binding.descriptionTextView.text = item.description
    }

    companion object {
        const val FAQ_ITEM_EXTRA = "FAQ_ITEM_EXTRA"
    }
}
