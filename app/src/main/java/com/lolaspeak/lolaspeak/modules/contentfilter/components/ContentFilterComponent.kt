package com.lolaspeak.lolaspeak.modules.contentfilter.components

import android.content.Context
import android.util.AttributeSet
import android.view.LayoutInflater
import android.view.MotionEvent
import android.widget.FrameLayout
import androidx.core.view.isVisible
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.SpeakFilterComponentBinding
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilter
import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilterKind
import com.lolaspeak.lolaspeak.networking.DownloadImageTask

class ContentFilterComponent @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
) : FrameLayout(context, attrs) {

    private val binding: SpeakFilterComponentBinding =
        SpeakFilterComponentBinding.inflate(LayoutInflater.from(context), this, true)

    private var onRemoveButtonClicked: (() -> Unit)? = null
    private var onFilterButtonClicked: ((ContentFilterKind) -> Unit)? = null

    init {
        binding.removeFiltersButton.setOnClickListener { view ->
            view.performHapticFeedback()
            resetFilters()
            onRemoveButtonClicked?.invoke()
        }
        binding.levelButton.setOnClickListener { view ->
            view.performHapticFeedback()
            onFilterButtonClicked?.invoke(ContentFilterKind.LEVEL)
        }
        binding.categoryButton.setOnClickListener { view ->
            view.performHapticFeedback()
            onFilterButtonClicked?.invoke(ContentFilterKind.CATEGORY)
        }
        resetFilters()
    }

    private fun resetFilters() {
        binding.removeFiltersButton.isVisible = false
        binding.levelChevron.isVisible = true
        binding.levelImage.isVisible = false
        binding.levelImage.setImageResource(R.color.transparent)
        binding.levelButton.background = BackgroundFactory.listItemNormal(context, 16f, 1f)
        binding.levelText.setText(R.string.screen_speak_filter_all_levels)
        binding.categoryChevron.isVisible = true
        binding.categoryImage.isVisible = false
        binding.categoryImage.setImageResource(R.color.transparent)
        binding.categoryButton.background = BackgroundFactory.listItemNormal(context, 16f, 1f)
        binding.categoryText.setText(R.string.screen_speak_filter_all_categories)
    }

    fun setFilter(contentFilter: ContentFilter) {
        binding.removeFiltersButton.isVisible = true
        when (contentFilter.kind) {
            ContentFilterKind.LEVEL -> {
                binding.levelChevron.isVisible = false
                binding.levelImage.isVisible = true
                binding.levelImage.setImageResource(contentFilter.imageResId)
                binding.levelButton.background = BackgroundFactory.listItemSelected(context, 16f, 1f)
                binding.levelText.setText(contentFilter.titleResId)
            }
            ContentFilterKind.CATEGORY -> {
                binding.categoryChevron.isVisible = false
                binding.categoryImage.isVisible = true
                DownloadImageTask(binding.categoryImage).execute(contentFilter.imageUrl, null)
                binding.categoryButton.background = BackgroundFactory.listItemSelected(context, 16f, 1f)
                binding.categoryText.text = contentFilter.titleText
            }
        }
    }

    fun setOnRemoveButtonClickListener(listener: () -> Unit) {
        onRemoveButtonClicked = listener
    }

    fun setOnFilterButtonClickListener(listener: (ContentFilterKind) -> Unit) {
        onFilterButtonClicked = listener
    }

    override fun onInterceptTouchEvent(e: MotionEvent): Boolean {
        parent.requestDisallowInterceptTouchEvent(true)
        return super.onInterceptTouchEvent(e)
    }
}
