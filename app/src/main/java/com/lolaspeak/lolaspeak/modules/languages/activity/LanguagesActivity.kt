package com.lolaspeak.lolaspeak.modules.languages.activity

import android.content.res.Resources
import android.os.Bundle
import android.view.ViewGroup
import android.view.inputmethod.InputMethodManager
import android.widget.TextView
import androidx.activity.OnBackPressedCallback
import androidx.core.view.isVisible
import androidx.recyclerview.widget.ConcatAdapter
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.AlphaGradientConstraintLayout
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.components.ScalingHeaderAdapter
import com.lolaspeak.lolaspeak.components.ScalingHeaderView
import com.lolaspeak.lolaspeak.databinding.ActivityLanguagesBinding
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.FirstLaunchListItemAdapter
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchListItem
import com.lolaspeak.lolaspeak.modules.languages.LanguagesConfigurator
import com.lolaspeak.lolaspeak.modules.languages.adapters.LanguagesDescriptionAdapter
import com.lolaspeak.lolaspeak.modules.languages.interactor.LanguagesInteractorInput
import com.lolaspeak.lolaspeak.modules.languages.model.LanguagesScreenType
import com.lolaspeak.lolaspeak.modules.languages.router.LanguagesRouterInput
import java.util.Locale

class LanguagesActivity : LocalizedActivity(), LanguagesActivityInput {

    private lateinit var interactor: LanguagesInteractorInput
    private lateinit var router: LanguagesRouterInput
    private lateinit var binding: ActivityLanguagesBinding
    private lateinit var viewAdapter: FirstLaunchListItemAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLanguagesBinding.inflate(layoutInflater)
        setContentView(binding.root)
        LanguagesConfigurator.configure(this)
        configureView()
        val keyboardLanguages = buildKeyboardLanguages()
        interactor.initialize(keyboardLanguages)
    }

    fun configure(interactor: LanguagesInteractorInput, router: LanguagesRouterInput) {
        this.interactor = interactor
        this.router = router
    }

    private fun configureView() {
        binding.closeButton.setOnClickListener { interactor.requestClose() }
        binding.skipTextView.setOnClickListener {
            binding.skipTextView.performHapticFeedback()
            interactor.requestClose()
        }
        binding.continueButton.background = BackgroundFactory.primaryButton(this)
        binding.continueButton.setOnClickListener {
            binding.continueButton.performHapticFeedback()
            interactor.requestApply()
        }
        binding.languageRecyclerView.layoutManager = LinearLayoutManager(this)
    }

    private fun buildKeyboardLanguages(): List<String> {
        val languages = mutableListOf<String>()
        val systemLanguage = try {
            val locale = Resources.getSystem().configuration.locales[0]
            if (locale == Locale("pt", "BR")) {
                "pt-BR"
            } else {
                locale.language.take(2).lowercase(Locale.ROOT)
            }
        } catch (_: Exception) {
            ""
        }
        if (systemLanguage.isNotEmpty()) {
            languages.add(systemLanguage)
        }
        val inputMethodManager = getSystemService(INPUT_METHOD_SERVICE) as InputMethodManager
        inputMethodManager.getEnabledInputMethodSubtypeList(null, true).forEach { subtype ->
            val languageTag = subtype.languageTag
            if (languageTag.length >= 2) {
                val code = languageTag.substring(0, 2).lowercase(Locale.ROOT)
                if (code != systemLanguage) {
                    languages.add(code)
                }
            }
        }
        return languages
    }

    override fun displaySkipButtonState(visible: Boolean) {
        binding.skipTextView.isVisible = visible
    }

    override fun displayHeadersAndList(screenType: LanguagesScreenType) {
        val scalingHeaderAdapter = if (screenType == LanguagesScreenType.FIRST_LAUNCH) {
            binding.closeButton.visibility = android.view.View.GONE
            binding.languagesAlphaGradientContainer.layoutParams =
                (binding.languagesAlphaGradientContainer.layoutParams as ViewGroup.MarginLayoutParams).apply {
                    topMargin = 0
                }
            onBackPressedDispatcher.addCallback(
                this,
                object : OnBackPressedCallback(true) {
                    override fun handleOnBackPressed() = Unit
                },
            )
            ScalingHeaderAdapter(ScalingHeaderView.TextStyle.BIG)
        } else {
            binding.closeButton.visibility = android.view.View.VISIBLE
            binding.languagesAlphaGradientContainer.layoutParams =
                (binding.languagesAlphaGradientContainer.layoutParams as ViewGroup.MarginLayoutParams).apply {
                    topMargin = UIHelper.dip2px(this@LanguagesActivity, 60f)
                }
            ScalingHeaderAdapter(ScalingHeaderView.TextStyle.SMALL)
        }
        val titleResId = when (screenType) {
            LanguagesScreenType.FIRST_LAUNCH,
            LanguagesScreenType.COMMON_LANGUAGE,
            -> R.string.screen_language_select_title
            LanguagesScreenType.INTERFACE_LANGUAGE -> R.string.screen_language_select_interface_language_title
            LanguagesScreenType.NATIVE_LANGUAGE -> R.string.screen_language_select_native_language_title
        }
        scalingHeaderAdapter.setTitleText(getString(titleResId))
        val languagesDescriptionAdapter = LanguagesDescriptionAdapter().apply {
            setDescription(getString(R.string.screen_language_native_language_description))
        }
        viewAdapter = FirstLaunchListItemAdapter(true, false) { item ->
            interactor.chooseLanguage(item)
        }
        val adapters = if (screenType == LanguagesScreenType.NATIVE_LANGUAGE) {
            arrayOf(scalingHeaderAdapter, languagesDescriptionAdapter, viewAdapter)
        } else {
            arrayOf(scalingHeaderAdapter, viewAdapter)
        }
        binding.languageRecyclerView.adapter = ConcatAdapter(*adapters)
        binding.languageRecyclerView.addOnScrollListener(
            object : RecyclerView.OnScrollListener() {
                private var currentOffset = 0

                override fun onScrolled(recyclerView: RecyclerView, dx: Int, dy: Int) {
                    super.onScrolled(recyclerView, dx, dy)
                    currentOffset += dy
                    scalingHeaderAdapter.onScrolled(currentOffset)
                }
            },
        )
    }

    override fun displayLanguages(languageList: List<FirstLaunchListItem>) {
        binding.loader.visibility = android.view.View.GONE
        viewAdapter.submitList(languageList)
    }

    override fun displayMainActivity(isFirstStart: Boolean) {
        router.openMainActivity(isFirstStart)
    }

    override fun displayContinueButtonEnabledState(enabled: Boolean) {
        binding.continueButton.isEnabled = enabled
    }

    override fun displayActivityResult() {
        setResult(RESULT_OK)
    }

    override fun close() {
        router.close()
    }

    companion object {
        const val SCREEN_TYPE_EXTRA = "SCREEN_TYPE_EXTRA"
        const val SHOW_SKIP_EXTRA = "SHOW_SKIP_EXTRA"
    }
}
