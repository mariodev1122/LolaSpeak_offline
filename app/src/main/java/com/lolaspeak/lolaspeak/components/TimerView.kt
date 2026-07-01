package com.lolaspeak.lolaspeak.components

import android.content.Context
import android.os.Handler
import android.os.Looper
import android.util.AttributeSet
import androidx.appcompat.widget.AppCompatTextView

class TimerView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0,
) : AppCompatTextView(context, attrs, defStyleAttr) {

    private val handler = Handler(Looper.getMainLooper())
    private var runnable: Runnable? = null
    private var startTime: Long = 0L
    private var pausedTime: Long = 0L
    private var isRunning: Boolean = false
    private var isPaused: Boolean = false
    private var onTickListener: ((minutes: Int, seconds: Int) -> Unit)? = null

    init {
        text = "00:00"
    }

    fun start() {
        if (isRunning) {
            return
        }
        startTime = System.currentTimeMillis()
        pausedTime = 0L
        isRunning = true
        isPaused = false
        startTicking()
    }

    fun stop() {
        isRunning = false
        isPaused = false
        runnable?.let { handler.removeCallbacks(it) }
        startTime = 0L
        pausedTime = 0L
        updateDisplay(0, 0)
    }

    fun pause() {
        if (!isRunning || isPaused) {
            return
        }
        pausedTime = computeElapsedTimeMillis()
        isPaused = true
        runnable?.let { handler.removeCallbacks(it) }
    }

    fun resume() {
        if (isRunning && isPaused) {
            isPaused = false
            startTime = System.currentTimeMillis() - pausedTime
            startTicking()
        }
    }

    fun isRunning(): Boolean = isRunning && !isPaused

    fun isPaused(): Boolean = isPaused

    private fun computeElapsedTimeMillis(): Long = when {
        !isRunning -> 0L
        isPaused -> pausedTime
        else -> System.currentTimeMillis() - startTime
    }

    fun getElapsedTimeMillis(): Long = computeElapsedTimeMillis()

    fun getElapsedTimeSeconds(): Int = (computeElapsedTimeMillis() / 1000).toInt()

    fun setOnTickListener(listener: (minutes: Int, seconds: Int) -> Unit) {
        onTickListener = listener
    }

    private fun startTicking() {
        val tickRunnable = object : Runnable {
            override fun run() {
                if (!isRunning || isPaused) {
                    return
                }
                val totalSeconds = ((System.currentTimeMillis() - startTime) / 1000).toInt()
                val minutes = totalSeconds / 60
                val seconds = totalSeconds % 60
                updateDisplay(minutes, seconds)
                onTickListener?.invoke(minutes, seconds)
                handler.postDelayed(this, 1000L)
            }
        }
        runnable = tickRunnable
        handler.post(tickRunnable)
    }

    private fun updateDisplay(minutes: Int, seconds: Int) {
        val minutesText = if (minutes < 10) "0$minutes" else minutes.toString()
        val secondsText = if (seconds < 10) "0$seconds" else seconds.toString()
        text = "$minutesText:$secondsText"
    }

    override fun onDetachedFromWindow() {
        runnable?.let { handler.removeCallbacks(it) }
        super.onDetachedFromWindow()
    }
}
