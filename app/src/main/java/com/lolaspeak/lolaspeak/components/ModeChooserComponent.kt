package com.lolaspeak.lolaspeak.components

import android.content.Context
import android.graphics.ColorFilter
import android.util.AttributeSet
import android.view.LayoutInflater
import android.view.MotionEvent
import android.widget.CompoundButton
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.RadioButton
import android.widget.TextView
import androidx.core.content.ContextCompat
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.PracticeModeChooserComponentBinding
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory

class ModeChooserComponent @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0,
) : LinearLayout(context, attrs, defStyleAttr) {

    interface Callback {
        fun onShuffleModeChanged(checked: Boolean)
        fun onCurrentModeChanged(index: Int)
        fun onCloseRequested()
    }

    private data class Toggle(
        val container: LinearLayout,
        val toggle: RadioButton,
        val image: ImageView,
        val label: TextView,
    )

    private val binding: PracticeModeChooserComponentBinding
    private lateinit var read: Toggle
    private lateinit var listen: Toggle
    private lateinit var remember: Toggle
    private lateinit var toggles: Array<Toggle>

    private var shuffleMode = true
    private var currentIndex = 0
    private var callback: Callback? = null
    private var initialized = false

    init {
        binding = PracticeModeChooserComponentBinding.inflate(LayoutInflater.from(context), this, true)

        binding.switchContainer.setOnClickListener {
            callback?.onCloseRequested()
        }
        binding.switchModal.setOnClickListener { }

        read = Toggle(
            binding.readContainer,
            binding.readToggle,
            binding.readIcon,
            binding.readLabel,
        )
        listen = Toggle(
            binding.listenContainer,
            binding.listenToggle,
            binding.listenIcon,
            binding.listenLabel,
        )
        remember = Toggle(
            binding.rememberContainer,
            binding.rememberToggle,
            binding.rememberIcon,
            binding.rememberLabel,
        )
        toggles = arrayOf(read, listen, remember)

        toggles.forEachIndexed { index, toggle ->
            toggle.toggle.setOnClickListener {
                callback?.onCurrentModeChanged(index)
                setChecked(index)
            }
            toggle.container.setOnTouchListener { _, _ ->
                if (shuffleMode) {
                    shuffleMode = false
                    binding.switchShuffle.isChecked = shuffleMode
                    callback?.onCurrentModeChanged(index)
                    toggle.toggle.isChecked = true
                    setChecked(index)
                }
                true
            }
        }

        binding.switchShuffle.setOnCheckedChangeListener { _: CompoundButton, checked ->
            shuffleMode = checked
            updateShuffleMode()
            if (initialized) {
                callback?.onCurrentModeChanged(currentIndex)
                callback?.onShuffleModeChanged(checked)
            } else {
                initialized = true
            }
        }
    }

    fun setPaddingBottom(paddingBottom: Int) {
        binding.switchModal.setPadding(
            binding.switchModal.paddingLeft,
            binding.switchModal.paddingTop,
            binding.switchModal.paddingRight,
            paddingBottom,
        )
    }

    fun setMode(modeIndex: Int) {
        if (modeIndex < toggles.size) {
            currentIndex = modeIndex
            toggles[modeIndex].toggle.isChecked = true
            setChecked(currentIndex)
        }
    }

    fun setShuffle(shuffleMode: Boolean) {
        this.shuffleMode = shuffleMode
        binding.switchShuffle.isChecked = shuffleMode
        updateShuffleMode()
        initialized = true
    }

    fun setCallback(callback: Callback) {
        this.callback = callback
    }

    private fun updateShuffleMode() {
        if (shuffleMode) {
            binding.titleLabel.setText(R.string.screen_practice_mode_selector_shuffle_title)
            toggles.forEach { toggle ->
                toggle.toggle.background = BackgroundFactory.INSTANCE.secondaryButton(context, 32f, 2f)
                toggle.toggle.isEnabled = false
                toggle.toggle.isClickable = false
                toggle.image.setColorFilter(ContextCompat.getColor(context, R.color.interface_int04))
                toggle.label.alpha = 0.3f
            }
            return
        }

        binding.titleLabel.setText(R.string.screen_practice_mode_selector_no_shuffle_title)
        toggles.forEach { toggle ->
            toggle.toggle.isEnabled = true
            toggle.toggle.isClickable = true
        }
        toggles[currentIndex].toggle.isChecked = true
        setChecked(currentIndex)
    }

    private fun setChecked(index: Int) {
        currentIndex = index
        toggles.forEachIndexed { toggleIndex, toggle ->
            toggle.image.colorFilter = null
            if (toggleIndex != index) {
                toggle.toggle.background = BackgroundFactory.INSTANCE.listItemNormal(context, 32f, 1f)
                toggle.toggle.isChecked = false
                toggle.label.alpha = 0.4f
            } else {
                toggle.toggle.background = BackgroundFactory.INSTANCE.highlightedButton(context, 32f, 1f)
                toggle.label.alpha = 1f
            }
        }
    }
}
