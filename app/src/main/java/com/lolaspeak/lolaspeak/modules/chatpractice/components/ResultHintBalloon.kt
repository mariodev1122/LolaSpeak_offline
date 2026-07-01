package com.lolaspeak.lolaspeak.modules.chatpractice.components

import android.content.Context
import androidx.lifecycle.LifecycleOwner
import com.lolaspeak.lolaspeak.R
import com.skydoves.balloon.ArrowPositionRules
import com.skydoves.balloon.Balloon

object ResultHintBalloon {

    fun create(context: Context, lifecycle: LifecycleOwner?): Balloon {
        return Balloon.Builder(context)
            .setWidthRatio(1f)
            .setHeight(Int.MIN_VALUE)
            .setLayout(R.layout.result_hint_balloon_content)
            .setArrowSize(Int.MIN_VALUE)
            .setMarginBottom(10)
            .setMarginLeft(10)
            .setMarginRight(10)
            .setArrowPositionRules(ArrowPositionRules.ALIGN_ANCHOR)
            .setArrowDrawableResource(R.drawable.tooltip_arrow_white)
            .setArrowPosition(0.5f)
            .setCornerRadius(16f)
            .setElevation(2)
            .setBackgroundColorResource(R.color.bg_ui01)
            .setArrowColorMatchBalloon(true)
            .setDismissWhenTouchOutside(false)
            .setDismissWhenShowAgain(true)
            .setDismissWhenLifecycleOnPause(false)
            .setLifecycleOwner(lifecycle)
            .build()
    }
}
