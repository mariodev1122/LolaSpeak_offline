package com.lolaspeak.lolaspeak.components

import android.content.Context
import android.os.CountDownTimer
import android.util.AttributeSet
import androidx.appcompat.widget.AppCompatTextView
import com.lolaspeak.lolaspeak.R

class CountDownTimerView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0,
) : AppCompatTextView(context, attrs, defStyleAttr) {

    private var onFinishListener: (() -> Unit)? = null
    private var timer: CountDownTimer? = null

    fun start(expiresInMillis: Long, warnUntilExpiredMillis: Long) {
        timer?.cancel()
        if (expiresInMillis <= 0) {
            onFinish()
            return
        }
        setTextColor(-1)
        timer = object : CountDownTimer(expiresInMillis, 1000L) {
            override fun onTick(millisUntilFinished: Long) {
                val hourMs = 60L * 60L * 1000L
                val minuteMs = 60L * 1000L
                val hours = millisUntilFinished / hourMs
                val minutes = (millisUntilFinished % hourMs) / minuteMs
                val seconds = (millisUntilFinished % minuteMs) / 1000L
                text = formatTimePart(hours) + ":" + formatTimePart(minutes) + ":" + formatTimePart(seconds)
                if (millisUntilFinished < warnUntilExpiredMillis) {
                    setTextColor(context.getColor(R.color.warnings_red))
                }
            }

            override fun onFinish() {
                this@CountDownTimerView.onFinish()
            }
        }.start()
    }

    fun stop() {
        timer?.cancel()
    }

    private fun onFinish() {
        text = "00:00:00"
        setTextColor(context.getColor(R.color.warnings_red))
        onFinishListener?.invoke()
    }

    fun setOnFinishListener(listener: () -> Unit) {
        onFinishListener = listener
    }

    private fun formatTimePart(value: Long): String {
        return if (value < 10) "0$value" else value.toString()
    }

    override fun onDetachedFromWindow() {
        timer?.cancel()
        super.onDetachedFromWindow()
    }
}
