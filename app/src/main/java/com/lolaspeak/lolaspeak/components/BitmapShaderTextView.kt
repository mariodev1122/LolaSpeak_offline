package com.lolaspeak.lolaspeak.components

import android.content.Context
import android.graphics.BitmapShader
import android.graphics.Shader
import android.graphics.drawable.Drawable
import android.util.AttributeSet
import androidx.appcompat.widget.AppCompatTextView
import androidx.core.graphics.drawable.toBitmap
import com.lolaspeak.lolaspeak.R

class BitmapShaderTextView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0,
) : AppCompatTextView(context, attrs, defStyleAttr) {

    private var shaderDrawable: Drawable? = null

    init {
        if (attrs != null) {
            context.obtainStyledAttributes(attrs, R.styleable.BitmapShaderTextView, defStyleAttr, 0).apply {
                shaderDrawable = getDrawable(R.styleable.BitmapShaderTextView_bitmapShaderDrawable)
                recycle()
            }
        }
    }

    override fun onLayout(changed: Boolean, left: Int, top: Int, right: Int, bottom: Int) {
        super.onLayout(changed, left, top, right, bottom)
        val drawable = shaderDrawable ?: return
        if (!changed || width <= 0 || height <= 0) {
            return
        }
        paint.shader = BitmapShader(
            drawable.toBitmap(width, height),
            Shader.TileMode.CLAMP,
            Shader.TileMode.CLAMP,
        )
    }
}
