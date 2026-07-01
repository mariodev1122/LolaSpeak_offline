package com.lolaspeak.lolaspeak.modules.readingchatreward.components

import android.content.Context
import androidx.lifecycle.LifecycleOwner
import com.lolaspeak.lolaspeak.R
import com.skydoves.balloon.ArrowPositionRules
import com.skydoves.balloon.Balloon
import com.skydoves.balloon.BalloonHighlightAnimation

object GuidedSpeakingBalloon {

    fun create(context: Context, lifecycle: LifecycleOwner?): Balloon {
        return Balloon.Builder(context)
            .setWidth(Int.MIN_VALUE)
            .setHeight(Int.MIN_VALUE)
            .setLayout(R.layout.chat_reward_tooltip_content)
            .setPaddingHorizontal(16)
            .setPaddingVertical(12)
            .setMarginBottom(4)
            .setArrowSize(Int.MIN_VALUE)
            .setArrowPositionRules(ArrowPositionRules.ALIGN_ANCHOR)
            .setArrowDrawableResource(R.drawable.tooltip_arrow_white)
            .setArrowPosition(0.5f)
            .setElevation(2)
            .setBackgroundDrawableResource(R.drawable.bg_chat_reward_tooltip)
            .setBalloonHighlightAnimation(BalloonHighlightAnimation.SHAKE)
            .setArrowColorMatchBalloon(true)
            .setDismissWhenTouchOutside(false)
            .setDismissWhenShowAgain(true)
            .setDismissWhenLifecycleOnPause(false)
            .setLifecycleOwner(lifecycle)
            .build()
    }
}
