package com.lolaspeak.lolaspeak.components

import android.app.Dialog
import android.content.DialogInterface
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.os.bundleOf
import androidx.fragment.app.setFragmentResult
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.FiveStarRateModalBinding
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.extensions.visible
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.journey.model.JourneyItemType

class FiveStarRateModal : EdgeToEdgeBottomSheetDialogFragment() {

    enum class JourneyItemTypeSettingsMode {
        FULL_EXTENDED_UI,
        SETTINGS_BUTTON_ONLY,
        HIDDEN,
    }

    private var _binding: FiveStarRateModalBinding? = null
    private val binding get() = _binding!!

    private var result = 0
    private var showGratitude = false
    private var showJourneyItemTypeSettings = JourneyItemTypeSettingsMode.HIDDEN
    private var requestJourneySettings = false
    private var requestToDisableItemType = false
    private var journeyItemType: JourneyItemType? = null

    private val mainHandler = Handler(Looper.getMainLooper())
    private val starIcons = mutableListOf<android.widget.ImageView>()

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        return super.onCreateDialog(savedInstanceState).apply {
            context.setTheme(R.style.BottomSheetDialogTheme)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        _binding = FiveStarRateModalBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        configureView()
    }

    private fun configureView() {
        arguments?.let { args ->
            showGratitude = args.getBoolean(SHOW_GRATITUDE_PARAM, false)
            showJourneyItemTypeSettings =
                args.getSerializable(SHOW_JOURNEY_ITEM_TYPE_SETTINGS_PARAM) as? JourneyItemTypeSettingsMode
                    ?: JourneyItemTypeSettingsMode.HIDDEN
            journeyItemType = args.getSerializable(JOURNEY_ITEM_TYPE_PARAM) as? JourneyItemType
        }

        starIcons.clear()
        starIcons.addAll(
            listOf(
                binding.starIcon1,
                binding.starIcon2,
                binding.starIcon3,
                binding.starIcon4,
                binding.starIcon5,
            ),
        )

        binding.starButton1.setOnClickListener { onStarClick(1) }
        binding.starButton2.setOnClickListener { onStarClick(2) }
        binding.starButton3.setOnClickListener { onStarClick(3) }
        binding.starButton4.setOnClickListener { onStarClick(4) }
        binding.starButton5.setOnClickListener { onStarClick(5) }

        context?.let {
            binding.settingsButton.background =
                BackgroundFactory.INSTANCE.secondaryButton(requireContext(), 16f, 1f)
        }
        binding.settingsButton.setOnClickListener { view ->
            view.performHapticFeedback()
            requestJourneySettings = true
            dismiss()
        }

        binding.typeSwitch.setOnCheckedChangeListener { _, _ ->
            binding.typeSwitch.performHapticFeedback()
        }

        context?.let {
            binding.continueButton.background =
                BackgroundFactory.INSTANCE.primaryButton(requireContext(), 16f, 1f)
        }
        binding.continueButton.setOnClickListener { view ->
            view.performHapticFeedback()
            requestToDisableItemType = !binding.typeSwitch.isChecked
            dismiss()
        }
    }

    private fun onStarClick(starResult: Int) {
        if (result != 0) {
            return
        }
        result = starResult
        binding.headerTextView.performHapticFeedback()
        repeat(starResult) { index ->
            starIcons[index].setImageResource(R.drawable.ic_star_34_yellow)
        }

        if (starResult < 4 && showJourneyItemTypeSettings != JourneyItemTypeSettingsMode.HIDDEN) {
            journeyItemType?.let { itemType ->
                val (titleRes, iconRes) = when (itemType) {
                    JourneyItemType.WORDS, JourneyItemType.WORDS_IN_PROGRESS ->
                        R.string.content_kind_settings_words to R.drawable.ic_journey_new_words_24

                    else -> itemType.titleTextRes to itemType.icon24Res
                }
                binding.typeTextView.setText(titleRes)
                binding.typeTextView.setCompoundDrawablesRelativeWithIntrinsicBounds(iconRes, 0, 0, 0)
                context?.let {
                    binding.typeTextView.setTextColor(requireContext().getColor(itemType.titleColorRes))
                }
            }

            binding.journeySettingsSwitchContainer.visibility =
                if (showJourneyItemTypeSettings == JourneyItemTypeSettingsMode.FULL_EXTENDED_UI) {
                    View.VISIBLE
                } else {
                    View.GONE
                }
            binding.journeySettingsContainer.alpha = 0f
            binding.journeySettingsContainer.visible(animate = true, duration = 300L)
            setFragmentResult(FIVE_STAR_RATE_MODAL_EXTENDED_UI_KEY, bundleOf())
            return
        }

        if (showGratitude) {
            binding.headerTextView.setText(R.string.banner_issue_gratitude_title)
            mainHandler.postDelayed({ dismissAllowingStateLoss() }, 500L)
        } else {
            dismiss()
        }
    }

    override fun onDismiss(dialog: DialogInterface) {
        super.onDismiss(dialog)
        mainHandler.removeCallbacksAndMessages(null)
        if (result == 0) {
            setFragmentResult(FIVE_STAR_RATE_MODAL_SKIP_KEY, bundleOf())
        } else {
            setFragmentResult(
                FIVE_STAR_RATE_MODAL_RESULT_KEY,
                bundleOf(
                    RATE_RESULT_PARAM to result,
                    REQUEST_JOURNEY_SETTINGS_RESULT_PARAM to requestJourneySettings,
                    REQUEST_TO_DISABLE_ITEM_TYPE_RESULT_PARAM to requestToDisableItemType,
                ),
            )
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {
        const val TAG = "FiveStarRateModal"
        const val FIVE_STAR_RATE_MODAL_EXTENDED_UI_KEY = "FIVE_STAR_RATE_MODAL_EXTENDED_UI_KEY"
        const val FIVE_STAR_RATE_MODAL_SKIP_KEY = "FIVE_STAR_RATE_MODAL_SKIP_KEY"
        const val FIVE_STAR_RATE_MODAL_RESULT_KEY = "FIVE_STAR_RATE_MODAL_RESULT_KEY"
        const val RATE_RESULT_PARAM = "RATE_RESULT_PARAM"
        const val REQUEST_JOURNEY_SETTINGS_RESULT_PARAM = "REQUEST_JOURNEY_SETTINGS_RESULT_PARAM"
        const val REQUEST_TO_DISABLE_ITEM_TYPE_RESULT_PARAM = "REQUEST_TO_DISABLE_ITEM_TYPE_RESULT_PARAM"

        private const val SHOW_GRATITUDE_PARAM = "SHOW_GRATITUDE_PARAM"
        private const val SHOW_JOURNEY_ITEM_TYPE_SETTINGS_PARAM = "SHOW_JOURNEY_ITEM_TYPE_SETTINGS_PARAM"
        private const val JOURNEY_ITEM_TYPE_PARAM = "JOURNEY_ITEM_TYPE_PARAM"

        fun newInstance(
            showGratitude: Boolean,
            journeyItemTypeSettingsMode: JourneyItemTypeSettingsMode,
            journeyItemType: JourneyItemType?,
        ): FiveStarRateModal {
            return FiveStarRateModal().apply {
                arguments = bundleOf(
                    SHOW_GRATITUDE_PARAM to showGratitude,
                    SHOW_JOURNEY_ITEM_TYPE_SETTINGS_PARAM to journeyItemTypeSettingsMode,
                    JOURNEY_ITEM_TYPE_PARAM to journeyItemType,
                )
            }
        }
    }
}
