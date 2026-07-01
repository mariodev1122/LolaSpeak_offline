package com.lolaspeak.lolaspeak.components

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.PorterDuff
import android.graphics.PorterDuffXfermode
import android.graphics.drawable.AnimationDrawable
import android.graphics.drawable.Drawable
import android.os.Handler
import android.os.Looper
import android.util.AttributeSet
import android.view.ViewTreeObserver
import android.widget.FrameLayout
import androidx.appcompat.content.res.AppCompatResources
import com.lolaspeak.lolaspeak.R

open class MaskableFrameLayout @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0,
) : FrameLayout(context, attrs, defStyleAttr) {

    private var drawableMask: Drawable? = null
    private var finalMask: Bitmap? = null
    private val handler = Handler(Looper.getMainLooper())
    private var paint: Paint? = null
    private var porterDuffXferMode: PorterDuffXfermode? = null

    init {
        construct(context, attrs)
    }

    private fun construct(context: Context, attrs: AttributeSet?) {
        isDrawingCacheEnabled = true
        setLayerType(LAYER_TYPE_SOFTWARE, null)
        paint = createPaint(antiAlias = false)
        val theme = context.theme ?: return
        val typedArray = theme.obtainStyledAttributes(attrs, R.styleable.MaskableLayout, 0, 0)
        try {
            initMask(loadMask(typedArray))
            porterDuffXferMode = getModeFromInteger(
                typedArray.getInteger(R.styleable.MaskableLayout_porterduffxfermode, 0),
            )
            initMask(drawableMask)
            if (typedArray.getBoolean(R.styleable.MaskableLayout_anti_aliasing, false)) {
                paint = createPaint(antiAlias = true)
            }
        } finally {
            typedArray.recycle()
        }
        registerMeasure()
    }

    private fun createPaint(antiAlias: Boolean): Paint {
        return Paint(Paint.ANTI_ALIAS_FLAG).apply {
            isAntiAlias = antiAlias
            xfermode = porterDuffXferMode
        }
    }

    private fun loadMask(typedArray: android.content.res.TypedArray): Drawable? {
        val resourceId = typedArray.getResourceId(R.styleable.MaskableLayout_mask, -1)
        if (resourceId == -1) {
            return null
        }
        return AppCompatResources.getDrawable(context, resourceId)
    }

    private fun initMask(drawable: Drawable?) {
        if (drawable == null) {
            return
        }
        drawableMask = drawable
        if (drawable is AnimationDrawable) {
            drawable.callback = this
        }
    }

    fun getDrawableMask(): Drawable? = drawableMask

    private fun makeBitmapMask(drawable: Drawable?): Bitmap? {
        if (drawable == null || measuredWidth <= 0 || measuredHeight <= 0) {
            return null
        }
        return Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888).also { bitmap ->
            val canvas = Canvas(bitmap)
            drawable.setBounds(0, 0, measuredWidth, measuredHeight)
            drawable.draw(canvas)
        }
    }

    fun setMask(resourceId: Int) {
        setMask(AppCompatResources.getDrawable(context, resourceId))
    }

    fun setMask(drawable: Drawable?) {
        initMask(drawable)
        swapBitmapMask(makeBitmapMask(drawableMask))
        invalidate()
    }

    fun setPorterDuffXferMode(mode: PorterDuff.Mode) {
        porterDuffXferMode = PorterDuffXfermode(mode)
    }

    override fun onSizeChanged(w: Int, h: Int, oldw: Int, oldh: Int) {
        super.onSizeChanged(w, h, oldw, oldh)
        setSize(w, h)
    }

    private fun setSize(w: Int, h: Int) {
        val drawable = drawableMask ?: return
        if (w <= 0 || h <= 0) {
            return
        }
        swapBitmapMask(makeBitmapMask(drawable))
    }

    override fun dispatchDraw(canvas: Canvas) {
        super.dispatchDraw(canvas)
        val mask = finalMask ?: return
        val maskPaint = paint ?: return
        maskPaint.xfermode = porterDuffXferMode
        canvas.drawBitmap(mask, 0f, 0f, maskPaint)
        maskPaint.xfermode = null
    }

    private fun registerMeasure() {
        val observer = viewTreeObserver ?: return
        if (!observer.isAlive) {
            return
        }
        observer.addOnGlobalLayoutListener(object : ViewTreeObserver.OnGlobalLayoutListener {
            override fun onGlobalLayout() {
                var treeObserver = observer
                if (!treeObserver.isAlive) {
                    treeObserver = viewTreeObserver
                }
                treeObserver?.removeOnGlobalLayoutListener(this)
                swapBitmapMask(makeBitmapMask(drawableMask))
            }
        })
    }

    override fun invalidateDrawable(who: Drawable) {
        initMask(who)
        swapBitmapMask(makeBitmapMask(who))
        invalidate()
    }

    override fun scheduleDrawable(who: Drawable, what: Runnable, `when`: Long) {
        handler.postAtTime(what, `when`)
    }

    override fun unscheduleDrawable(who: Drawable, what: Runnable) {
        handler.removeCallbacks(what)
    }

    private fun swapBitmapMask(bitmap: Bitmap?) {
        if (bitmap == null) {
            return
        }
        finalMask?.takeIf { !it.isRecycled }?.recycle()
        finalMask = bitmap
    }

    private fun getModeFromInteger(mode: Int): PorterDuffXfermode {
        val porterMode = when (mode) {
            MODE_ADD -> PorterDuff.Mode.ADD
            MODE_CLEAR -> PorterDuff.Mode.CLEAR
            MODE_DARKEN -> PorterDuff.Mode.DARKEN
            MODE_DST -> PorterDuff.Mode.DST
            MODE_DST_ATOP -> PorterDuff.Mode.DST_ATOP
            MODE_DST_IN -> PorterDuff.Mode.DST_IN
            MODE_DST_OUT -> PorterDuff.Mode.DST_OUT
            MODE_DST_OVER -> PorterDuff.Mode.DST_OVER
            MODE_LIGHTEN -> PorterDuff.Mode.LIGHTEN
            MODE_MULTIPLY -> PorterDuff.Mode.MULTIPLY
            MODE_OVERLAY -> PorterDuff.Mode.OVERLAY
            MODE_SCREEN -> PorterDuff.Mode.SCREEN
            MODE_SRC -> PorterDuff.Mode.SRC
            MODE_SRC_ATOP -> PorterDuff.Mode.SRC_ATOP
            MODE_SRC_IN -> PorterDuff.Mode.SRC_IN
            MODE_SRC_OUT -> PorterDuff.Mode.SRC_OUT
            MODE_SRC_OVER -> PorterDuff.Mode.SRC_OVER
            MODE_XOR -> PorterDuff.Mode.XOR
            else -> PorterDuff.Mode.DST_IN
        }
        return PorterDuffXfermode(porterMode)
    }

    companion object {
        private const val MODE_ADD = 0
        private const val MODE_CLEAR = 1
        private const val MODE_DARKEN = 2
        private const val MODE_DST = 3
        private const val MODE_DST_ATOP = 4
        private const val MODE_DST_IN = 5
        private const val MODE_DST_OUT = 6
        private const val MODE_DST_OVER = 7
        private const val MODE_LIGHTEN = 8
        private const val MODE_MULTIPLY = 9
        private const val MODE_OVERLAY = 10
        private const val MODE_SCREEN = 11
        private const val MODE_SRC = 12
        private const val MODE_SRC_ATOP = 13
        private const val MODE_SRC_IN = 14
        private const val MODE_SRC_OUT = 15
        private const val MODE_SRC_OVER = 16
        private const val MODE_XOR = 17
    }
}
