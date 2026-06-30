package com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders

import android.content.res.Resources
import android.view.View
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.NumberPicker
import android.widget.TimePicker
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.FirstLaunchNotificationTimeViewBinding
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.FirstLaunchPageAdapter
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchPageItem

class FirstLaunchNotificationTimeViewHolder(
    binding: FirstLaunchNotificationTimeViewBinding,
    private val parentAdapter: FirstLaunchPageAdapter,
) : FirstLaunchPageAdapter.FirstLaunchPageViewHolder(binding.root) {

    private val timePicker: TimePicker = binding.timePicker
    private val timeImageBase: ImageView = binding.timeImageBase
    private val timeImageOverlay: ImageView = binding.timeImageOverlay
    private val timePickerContainer: FrameLayout = binding.timePickerContainer
    private var lastHour = 19

    init {
        timePickerContainer.background = BackgroundFactory.INSTANCE.focusedTextInput(itemView.context, 0f, 0f)
        timePicker.setIs24HourView(true)
        timePicker.hour = lastHour
        timePicker.minute = 0
        timePicker.setOnTimeChangedListener { _, hour, minute ->
            onTimeChanged(hour, minute)
        }
        setupHoursAndMinutes()
    }

    override fun bind(item: FirstLaunchPageItem) {
        super.bind(item)
        onTimeChanged(timePicker.hour, timePicker.minute)
    }

    private fun onTimeChanged(hour: Int, minute: Int) {
        parentAdapter.onNotificationTimeChanged(hour, minute * MINUTES_INTERVAL)
        checkTimeOfDay(hour)
    }

    private fun checkTimeOfDay(hour: Int) {
        when {
            lastHour == 5 && hour == 6 -> animateTimeImage(R.drawable.first_launch_sunrise)
            lastHour == 11 && hour == 12 -> animateTimeImage(R.drawable.first_launch_afternoon)
            lastHour == 17 && hour == 18 -> animateTimeImage(R.drawable.first_launch_sunset)
            lastHour == 23 && hour == 0 -> animateTimeImage(R.drawable.first_launch_night)
            lastHour == 6 && hour == 5 -> animateTimeImage(R.drawable.first_launch_night)
            lastHour == 12 && hour == 11 -> animateTimeImage(R.drawable.first_launch_sunrise)
            lastHour == 18 && hour == 17 -> animateTimeImage(R.drawable.first_launch_afternoon)
            lastHour == 0 && hour == 23 -> animateTimeImage(R.drawable.first_launch_sunset)
        }
        lastHour = hour
    }

    private fun animateTimeImage(imageRes: Int) {
        timeImageBase.animate()
            .alpha(0f)
            .setDuration(400L)
            .withLayer()
            .withEndAction {
                timeImageBase.alpha = 1f
                timeImageBase.setImageResource(imageRes)
            }
        timeImageOverlay.setImageResource(imageRes)
        timeImageOverlay.animate()
            .alpha(1f)
            .setDuration(400L)
            .withLayer()
            .withEndAction {
                timeImageOverlay.alpha = 0f
            }
    }

    private fun setupHoursAndMinutes() {
        val hourPicker = timePicker.findViewById<View>(
            Resources.getSystem().getIdentifier("hour", "id", "android"),
        )
        if (hourPicker is NumberPicker) {
            hourPicker.minValue = 0
            hourPicker.maxValue = 23
            hourPicker.displayedValues = HOURS.toTypedArray()
        }
        val minutePicker = timePicker.findViewById<View>(
            Resources.getSystem().getIdentifier("minute", "id", "android"),
        )
        if (minutePicker is NumberPicker) {
            minutePicker.minValue = 0
            minutePicker.maxValue = 3
            minutePicker.displayedValues = MINUTES.toTypedArray()
        }
    }

    companion object {
        const val MINUTES_INTERVAL = 15

        private val MINUTES = listOf("00", "15", "30", "45")
        private val HOURS = listOf(
            "00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11",
            "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23",
        )
    }
}
