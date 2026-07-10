package com.lolaspeak.lolaspeak.components

import android.content.Context
import android.view.MotionEvent
import android.view.View
import android.widget.TextView
import androidx.annotation.StringRes
import androidx.lifecycle.LifecycleOwner
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.extensions.isTouchEventInsideView
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.skydoves.balloon.ArrowOrientation
import com.skydoves.balloon.ArrowOrientationRules
import com.skydoves.balloon.ArrowPositionRules
import com.skydoves.balloon.Balloon
import com.skydoves.balloon.BalloonAlign
import com.skydoves.balloon.BalloonAnimation
import com.skydoves.balloon.overlay.BalloonOverlayOval
import com.skydoves.balloon.overlay.BalloonOverlayRoundRect

class ModalTextTooltip(
    context: Context,
    lifecycleOwner: LifecycleOwner,
    private val anchor: View,
    private val align: BalloonAlign,
    width: Int,
    anchorHighlightShape: HighlightShape,
    private val anchorActionType: AnchorActionType,
    text: String,
) {
    enum class HighlightShape {
        OVAL,
        ROUND_RECT,
    }

    enum class AnchorActionType {
        CLICK,
        TOUCH,
    }

    private val tooltipView: Balloon
    private var clickableViews: List<View> = emptyList()
    private var onDismissListener: ((anchorTouched: Boolean) -> Unit)? = null

    constructor(
        context: Context,
        lifecycleOwner: LifecycleOwner,
        anchor: View,
        align: BalloonAlign,
        width: Int,
        anchorHighlightShape: HighlightShape,
        anchorActionType: AnchorActionType,
        @StringRes textResId: Int,
    ) : this(
        context,
        lifecycleOwner,
        anchor,
        align,
        width,
        anchorHighlightShape,
        anchorActionType,
        context.getString(textResId),
    )

    init {
        val cornerRadius = UIHelper.dip2px(context, 16f)
        val overlayShape = when (anchorHighlightShape) {
            HighlightShape.OVAL -> BalloonOverlayOval
            HighlightShape.ROUND_RECT -> BalloonOverlayRoundRect(cornerRadius.toFloat(), cornerRadius.toFloat())
        }

        val builder = Balloon.Builder(context)
            .setHeight(Int.MIN_VALUE)
            .setLayout(R.layout.modal_text_tooltip)
            .setArrowSize(Int.MIN_VALUE)
            .setArrowDrawableResource(R.drawable.tooltip_arrow_white)
            .setArrowPosition(0.5f)
            .setMargin(8)
            .setCornerRadius(16f)
            .setBackgroundColorResource(R.color.bg_ui01)
            .setBalloonAnimation(BalloonAnimation.FADE)
            .setIsVisibleOverlay(true)
            .setOverlayColorResource(R.color.m_black_80)
            .setOverlayShape(overlayShape)
            .setOverlayPadding(8f)
            .setDismissWhenOverlayClicked(false)
            .setDismissWhenTouchOutside(false)
            .setDismissWhenLifecycleOnPause(false)
            .setLifecycleOwner(lifecycleOwner)

        when (width) {
            WRAP_CONTENT -> builder.setWidth(Int.MIN_VALUE)
            MATCH_PARENT -> builder.setWidthRatio(1f)
            else -> builder.setWidth(width)
        }

        when (align) {
            BalloonAlign.TOP, BalloonAlign.BOTTOM -> {
                builder.setArrowOrientationRules(ArrowOrientationRules.ALIGN_ANCHOR)
                builder.setArrowPositionRules(ArrowPositionRules.ALIGN_ANCHOR)
            }

            BalloonAlign.START -> {
                builder.setArrowOrientationRules(ArrowOrientationRules.ALIGN_FIXED)
                builder.setArrowOrientation(ArrowOrientation.END)
                builder.setArrowPositionRules(ArrowPositionRules.ALIGN_BALLOON)
            }

            BalloonAlign.END -> {
                builder.setArrowOrientationRules(ArrowOrientationRules.ALIGN_FIXED)
                builder.setArrowOrientation(ArrowOrientation.START)
                builder.setArrowPositionRules(ArrowPositionRules.ALIGN_BALLOON)
            }
        }

        tooltipView = builder.build()
        tooltipView.getContentView().findViewById<TextView>(R.id.tooltipTextView).text = text
        tooltipView.setOnBalloonOverlayTouchListener { _, motionEvent ->
            handleOverlayTouch(motionEvent)
            true
        }
    }

    private fun handleOverlayTouch(motionEvent: MotionEvent): Boolean {
        return when (anchorActionType) {
            AnchorActionType.CLICK -> {
                val anchorTouched = if (clickableViews.isEmpty()) {
                    if (anchor.isTouchEventInsideView(motionEvent)) {
                        anchor.callOnClick()
                        true
                    } else {
                        false
                    }
                } else {
                    clickableViews.any { view ->
                        if (view.isTouchEventInsideView(motionEvent)) {
                            view.callOnClick()
                            true
                        } else {
                            false
                        }
                    }
                }
                tooltipView.dismiss()
                onDismissListener?.invoke(anchorTouched)
                true
            }

            AnchorActionType.TOUCH -> {
                var anchorTouched = false
                if (motionEvent.action == MotionEvent.ACTION_DOWN) {
                    tooltipView.overlayWindow.contentView.alpha = 0f
                    tooltipView.bodyWindow.contentView.alpha = 0f
                    if (anchor.isTouchEventInsideView(motionEvent)) {
                        anchor.dispatchTouchEvent(motionEvent)
                        anchorTouched = true
                    }
                }
                if (motionEvent.action == MotionEvent.ACTION_UP) {
                    anchor.dispatchTouchEvent(motionEvent)
                    tooltipView.dismiss()
                    onDismissListener?.invoke(anchorTouched)
                }
                true
            }
        }
    }

    fun setClickableViews(views: List<View>): ModalTextTooltip {
        clickableViews = views
        return this
    }

    fun setOnDismissListener(listener: (anchorTouched: Boolean) -> Unit): ModalTextTooltip {
        onDismissListener = listener
        return this
    }

    fun show() {
        tooltipView.showAlign(align, anchor)
    }

    fun relayShow(anotherTooltip: ModalTextTooltip): ModalTextTooltip {
        tooltipView.relayShowAlign(
            anotherTooltip.align,
            anotherTooltip.tooltipView,
            anotherTooltip.anchor,
        )
        return anotherTooltip
    }

    suspend fun await() {
        tooltipView.awaitAlign(align, anchor)
    }

    companion object {
        const val MATCH_PARENT = -1
        const val WRAP_CONTENT = -2
    }
}
