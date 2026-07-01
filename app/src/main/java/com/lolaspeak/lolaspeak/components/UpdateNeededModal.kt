package com.lolaspeak.lolaspeak.components

import android.app.Dialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.UpdateNeededModalBinding
import com.lolaspeak.lolaspeak.extensions.openGooglePlayAppDetails
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory

class UpdateNeededModal : EdgeToEdgeBottomSheetDialogFragment() {

    private var _binding: UpdateNeededModalBinding? = null
    private val binding get() = _binding!!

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
        _binding = UpdateNeededModalBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        configureView()
    }

    private fun configureView() {
        context?.let {
            binding.updateButton.background = BackgroundFactory.primaryButton(it, 16f, 1f)
        }
        binding.updateButton.setOnClickListener {
            context?.openGooglePlayAppDetails()
        }
        binding.skipTextView.setOnClickListener {
            dismiss()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {
        const val TAG = "UpdateNeededModal"

        @JvmField
        val INSTANCE = Companion

        fun newInstance(): UpdateNeededModal = UpdateNeededModal()
    }
}
