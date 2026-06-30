package com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders

import android.content.Context
import android.content.res.Resources
import android.view.View
import android.view.ViewGroup
import android.view.inputmethod.EditorInfo
import android.view.inputmethod.InputMethodManager
import android.widget.EditText
import android.widget.TextView
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.graphics.Insets
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.widget.doOnTextChanged
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.FirstLaunchNameViewBinding
import com.lolaspeak.lolaspeak.extensions.getSystemInsets
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.FirstLaunchPageAdapter
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchPageItem

class FirstLaunchNameViewHolder(
    private val binding: FirstLaunchNameViewBinding,
    private val parentAdapter: FirstLaunchPageAdapter,
) : FirstLaunchPageAdapter.FirstLaunchPageViewHolder(binding.root) {

    private var item: FirstLaunchPageItem? = null

    init {
        itemView.context?.let { context ->
            binding.nameInput.background = BackgroundFactory.INSTANCE.textInput(context, 0f, 0f)
        }
        binding.nameInput.setOnEditorActionListener { _, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_DONE) {
                val trimmed = binding.nameInput.text?.trim().toString()
                if (trimmed.length > 1) {
                    parentAdapter.onNameEntered()
                    return@setOnEditorActionListener false
                }
            }
            true
        }
        binding.nameInput.doOnTextChanged { text, _, _, _ ->
            val value = text?.toString().orEmpty()
            item?.textValue = value
            parentAdapter.onNameChanged(value)
        }
    }

    override fun applyWindowInsets() {
        val context = itemView.context ?: return
        val systemInsets: Insets = context.getSystemInsets()
        itemView.setPadding(
            itemView.paddingLeft,
            systemInsets.top,
            itemView.paddingRight,
            systemInsets.bottom,
        )
        ViewCompat.setOnApplyWindowInsetsListener(itemView) { _, insets ->
            val imeVisible = insets.isVisible(WindowInsetsCompat.Type.ime())
            val imeBottom = insets.getInsets(WindowInsetsCompat.Type.ime()).bottom
            val bars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout(),
            )
            itemView.setPadding(
                itemView.paddingLeft,
                bars.top,
                itemView.paddingRight,
                if (imeVisible) imeBottom else bars.bottom,
            )
            insets
        }
    }

    override fun bind(item: FirstLaunchPageItem) {
        super.bind(item)
        this.item = item
        binding.nameInput.setText(item.textValue)
    }

    fun initialize() {
        val currentName = item?.textValue.orEmpty()
        parentAdapter.onNameChanged(currentName)
        val context = itemView.context ?: return
        binding.nameInput.isFocusable = true
        binding.nameInput.isFocusableInTouchMode = true
        binding.nameInput.post {
            binding.nameInput.requestFocus()
            val imm = context.getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
            imm.showSoftInput(binding.nameInput, InputMethodManager.SHOW_IMPLICIT)
        }
    }

    fun onKeyboardStateChanged(visible: Boolean) {
        itemView.addOnLayoutChangeListener(
            object : View.OnLayoutChangeListener {
                override fun onLayoutChange(
                    view: View,
                    left: Int,
                    top: Int,
                    right: Int,
                    bottom: Int,
                    oldLeft: Int,
                    oldTop: Int,
                    oldRight: Int,
                    oldBottom: Int,
                ) {
                    view.removeOnLayoutChangeListener(this)
                    val density = Resources.getSystem().displayMetrics.density
                    val topMarginSmall = (42 * density).toInt()
                    val topMarginLarge = (74 * density).toInt()
                    val inputTopMargin = (48 * density).toInt()
                    val compactHeight = (440 * density).toInt()
                    if (visible && itemView.height < compactHeight) {
                        updateTitleLayout(topMarginSmall, R.id.nameInput)
                        updateInputLayout(0, ConstraintLayout.LayoutParams.PARENT_ID)
                    } else {
                        updateTitleLayout(topMarginLarge, ConstraintLayout.LayoutParams.UNSET)
                        updateInputLayout(inputTopMargin, ConstraintLayout.LayoutParams.UNSET)
                    }
                }
            },
        )
    }

    private fun updateTitleLayout(topMargin: Int, bottomToTop: Int) {
        val title = binding.titleTextView
        val params = title.layoutParams as ConstraintLayout.LayoutParams
        params.topMargin = topMargin
        params.bottomToTop = bottomToTop
        title.layoutParams = params
    }

    private fun updateInputLayout(topMargin: Int, bottomToBottom: Int) {
        val input = binding.nameInput
        val params = input.layoutParams as ConstraintLayout.LayoutParams
        params.topMargin = topMargin
        params.bottomToBottom = bottomToBottom
        input.layoutParams = params
    }
}
