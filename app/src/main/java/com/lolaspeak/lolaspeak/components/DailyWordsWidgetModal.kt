package com.lolaspeak.lolaspeak.components

import android.app.Dialog
import android.content.DialogInterface
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.os.bundleOf
import androidx.fragment.app.setFragmentResult
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.DailyWordsWidgetModalBinding
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.dailywords.widget.DailyWordsWidget

class DailyWordsWidgetModal : AdaptivePeekHeightBottomSheetDialogFragment() {

    private var _binding: DailyWordsWidgetModalBinding? = null
    private val binding get() = _binding!!

    private var result = false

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
        _binding = DailyWordsWidgetModalBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        configureView()
    }

    private fun configureView() {
        val ignoreWidgetAdded = arguments?.getBoolean(IGNORE_WIDGET_ADDED_PARAM) ?: false
        context?.let {
            binding.addButton.background = BackgroundFactory.primaryButton(it, 16f, 1f)
        }
        binding.addButton.setOnClickListener {
            context?.let { ctx ->
                DailyWordsWidget.showWidgetPicker(ctx, ignoreWidgetAdded)
            }
            result = true
            dismiss()
        }
    }

    override fun onDismiss(dialog: DialogInterface) {
        super.onDismiss(dialog)
        setFragmentResult(
            DAILY_WORDS_WIDGET_MODAL_REQUEST_KEY,
            bundleOf(DAILY_WORDS_WIDGET_MODAL_RESULT_PARAM to result),
        )
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {
        const val TAG = "DailyWordsWidgetModal"
        const val DAILY_WORDS_WIDGET_MODAL_REQUEST_KEY = "DAILY_WORDS_WIDGET_MODAL_REQUEST_KEY"
        const val DAILY_WORDS_WIDGET_MODAL_RESULT_PARAM = "DAILY_WORDS_WIDGET_MODAL_RESULT_PARAM"
        private const val IGNORE_WIDGET_ADDED_PARAM = "IGNORE_WIDGET_ADDED_PARAM"

        @JvmField
        val INSTANCE = Companion

        @JvmOverloads
        @JvmStatic
        fun newInstance(ignoreWidgetAdded: Boolean = false): DailyWordsWidgetModal {
            return DailyWordsWidgetModal().apply {
                arguments = bundleOf(IGNORE_WIDGET_ADDED_PARAM to ignoreWidgetAdded)
            }
        }
    }
}
