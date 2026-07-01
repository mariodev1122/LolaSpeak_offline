package com.lolaspeak.lolaspeak.helpers

import android.content.Context
import android.view.View

object UIHelper {

    @JvmStatic
    fun dip2px(context: Context, dpValue: Float): Int =
        (dpValue * context.resources.displayMetrics.density + 0.5f).toInt()

    @JvmStatic
    fun px2dip(context: Context, pxValue: Float): Int =
        (pxValue / context.resources.displayMetrics.density + 0.5f).toInt()

    @JvmStatic
    fun getRelativeTop(theView: View, topView: View): Int {
        if (theView.parent === topView) {
            return theView.top
        }
        return theView.top + getRelativeTop(theView.parent as View, topView)
    }

    @JvmStatic
    fun formatSecondsTo_mm_ss(durationInSeconds: Int): String {
        val minutes = durationInSeconds / 60
        val seconds = durationInSeconds % 60
        val secondsText = if (seconds < 10) {
            "0$seconds"
        } else {
            seconds.toString()
        }
        return "$minutes:$secondsText"
    }

    @JvmStatic
    fun calculateSizeToFit(
        originalWidth: Int,
        originalHeight: Int,
        maxWidth: Int,
        maxHeight: Int,
    ): Pair<Int, Int> {
        val aspectRatio = originalWidth.toFloat() / originalHeight
        var width = originalWidth
        var height = originalHeight
        if (width > maxWidth) {
            height = (maxWidth / aspectRatio).toInt()
            width = maxWidth
        }
        val fittedHeight = if (height > maxHeight) {
            width = (maxHeight * aspectRatio).toInt()
            maxHeight
        } else {
            height
        }
        return width to fittedHeight
    }
}
