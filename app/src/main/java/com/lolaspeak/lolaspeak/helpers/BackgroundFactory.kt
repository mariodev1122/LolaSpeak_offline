package com.lolaspeak.lolaspeak.helpers

import android.content.Context
import android.graphics.drawable.Drawable
import android.graphics.drawable.StateListDrawable
import androidx.appcompat.content.res.AppCompatResources
import com.lolaspeak.lolaspeak.components.RoundedCompositeDrawable

object BackgroundFactory {

    private fun createRoundedCompositeDrawable(
        context: Context,
        radiusDp: Float,
        strokeWidthDp: Float,
        borderResId: Int?,
        fillResId: Int?,
    ): Drawable {
        val border = borderResId?.let {
            AppCompatResources.getDrawable(context, it)?.mutate()
        }
        val fill = fillResId?.let {
            AppCompatResources.getDrawable(context, it)?.mutate()
        }
        return RoundedCompositeDrawable(context, radiusDp, strokeWidthDp, border, fill)
    }

    private fun createRoundedCompositeDrawable(
        context: Context,
        topStartDp: Float,
        topEndDp: Float,
        bottomEndDp: Float,
        bottomStartDp: Float,
        strokeWidthDp: Float,
        borderResId: Int?,
        fillResId: Int?,
    ): Drawable {
        val border = borderResId?.let {
            AppCompatResources.getDrawable(context, it)?.mutate()
        }
        val fill = fillResId?.let {
            AppCompatResources.getDrawable(context, it)?.mutate()
        }
        return RoundedCompositeDrawable(
            context,
            topStartDp,
            topEndDp,
            bottomEndDp,
            bottomStartDp,
            strokeWidthDp,
            border,
            fill,
        )
    }

    private fun StateListDrawable.addIfNotNull(state: IntArray, drawable: Drawable?) {
        if (drawable != null) {
            addState(state, drawable)
        }
    }

    private fun buildStateListDrawable(
        normal: Drawable,
        pressed: Drawable?,
        focused: Drawable?,
        selected: Drawable?,
        disabled: Drawable?,
    ): StateListDrawable =
        StateListDrawable().apply {
            addIfNotNull(intArrayOf(-android.R.attr.state_enabled), disabled)
            addIfNotNull(intArrayOf(android.R.attr.state_selected), selected)
            addIfNotNull(intArrayOf(android.R.attr.state_pressed), pressed)
            addIfNotNull(intArrayOf(android.R.attr.state_focused), focused)
            addState(intArrayOf(), normal)
        }

    @JvmOverloads
    fun primaryButton(
        context: Context,
        radiusDp: Float = 24f,
        strokeWidthDp: Float = 1f,
    ): Drawable {
        val normal = createRoundedCompositeDrawable(
            context,
            radiusDp,
            strokeWidthDp,
            com.lolaspeak.lolaspeak.R.drawable.primary_button_border,
            com.lolaspeak.lolaspeak.R.drawable.primary_button_fill,
        )
        val pressed = createRoundedCompositeDrawable(
            context,
            radiusDp,
            strokeWidthDp,
            com.lolaspeak.lolaspeak.R.drawable.primary_button_border,
            com.lolaspeak.lolaspeak.R.drawable.primary_button_fill,
        ).apply { alpha = 204 }
        val disabled = createRoundedCompositeDrawable(
            context,
            radiusDp,
            strokeWidthDp,
            com.lolaspeak.lolaspeak.R.drawable.primary_button_disabled_border,
            com.lolaspeak.lolaspeak.R.drawable.primary_button_disabled_fill,
        )
        return buildStateListDrawable(normal, pressed, null, null, disabled)
    }

    @JvmOverloads
    fun primaryButtonLoading(
        context: Context,
        radiusDp: Float = 24f,
        strokeWidthDp: Float = 1f,
    ): Drawable =
        createRoundedCompositeDrawable(
            context,
            radiusDp,
            strokeWidthDp,
            com.lolaspeak.lolaspeak.R.drawable.primary_button_border,
            com.lolaspeak.lolaspeak.R.drawable.primary_button_fill,
        ).apply { alpha = 204 }

    @JvmOverloads
    fun secondaryButton(
        context: Context,
        radiusDp: Float = 24f,
        strokeWidthDp: Float = 1f,
    ): Drawable {
        val normal = createRoundedCompositeDrawable(
            context,
            radiusDp,
            strokeWidthDp,
            com.lolaspeak.lolaspeak.R.drawable.secondary_button_border,
            com.lolaspeak.lolaspeak.R.drawable.secondary_button_fill,
        )
        val pressed = createRoundedCompositeDrawable(
            context,
            radiusDp,
            strokeWidthDp,
            com.lolaspeak.lolaspeak.R.drawable.secondary_button_border,
            com.lolaspeak.lolaspeak.R.drawable.secondary_button_fill,
        ).apply { alpha = 0xC0 }
        val disabled = createRoundedCompositeDrawable(
            context,
            radiusDp,
            strokeWidthDp,
            com.lolaspeak.lolaspeak.R.drawable.primary_button_disabled_border,
            com.lolaspeak.lolaspeak.R.drawable.primary_button_disabled_fill,
        )
        return buildStateListDrawable(normal, pressed, null, null, disabled)
    }

    @JvmOverloads
    fun highlightedButton(
        context: Context,
        radiusDp: Float = 24f,
        strokeWidthDp: Float = 1f,
    ): Drawable {
        val normal = createRoundedCompositeDrawable(
            context,
            radiusDp,
            strokeWidthDp,
            com.lolaspeak.lolaspeak.R.drawable.highlighted_button_border,
            com.lolaspeak.lolaspeak.R.drawable.highlighted_button_fill,
        )
        val pressed = createRoundedCompositeDrawable(
            context,
            radiusDp,
            strokeWidthDp,
            com.lolaspeak.lolaspeak.R.drawable.highlighted_button_border,
            com.lolaspeak.lolaspeak.R.drawable.highlighted_button_fill,
        ).apply { alpha = 0xC0 }
        return buildStateListDrawable(normal, pressed, null, null, null)
    }

    @JvmOverloads
    fun gradientButton(
        context: Context,
        radiusDp: Float = 24f,
        strokeWidthDp: Float = 1f,
    ): Drawable {
        val normal = createRoundedCompositeDrawable(
            context,
            radiusDp,
            strokeWidthDp,
            com.lolaspeak.lolaspeak.R.drawable.gradient_button_border,
            com.lolaspeak.lolaspeak.R.drawable.gradient_button_fill,
        )
        val pressed = createRoundedCompositeDrawable(
            context,
            radiusDp,
            strokeWidthDp,
            com.lolaspeak.lolaspeak.R.drawable.gradient_button_border,
            com.lolaspeak.lolaspeak.R.drawable.gradient_button_fill,
        ).apply { alpha = 0xC0 }
        return buildStateListDrawable(normal, pressed, null, null, null)
    }

    @JvmOverloads
    fun greenButton(
        context: Context,
        radiusDp: Float = 24f,
        strokeWidthDp: Float = 1f,
    ): Drawable {
        val normal = createRoundedCompositeDrawable(
            context,
            radiusDp,
            strokeWidthDp,
            com.lolaspeak.lolaspeak.R.drawable.green_button_border,
            com.lolaspeak.lolaspeak.R.drawable.green_button_fill,
        )
        val pressed = createRoundedCompositeDrawable(
            context,
            radiusDp,
            strokeWidthDp,
            com.lolaspeak.lolaspeak.R.drawable.green_button_border,
            com.lolaspeak.lolaspeak.R.drawable.green_button_fill,
        ).apply { alpha = 0xC0 }
        return buildStateListDrawable(normal, pressed, null, null, null)
    }

    @JvmOverloads
    fun textInput(
        context: Context,
        radiusDp: Float = 24f,
        strokeWidthDp: Float = 1f,
    ): Drawable =
        buildStateListDrawable(
            createRoundedCompositeDrawable(
                context,
                radiusDp,
                strokeWidthDp,
                com.lolaspeak.lolaspeak.R.drawable.text_input_border_normal,
                com.lolaspeak.lolaspeak.R.drawable.text_input_fill,
            ),
            null,
            createRoundedCompositeDrawable(
                context,
                radiusDp,
                strokeWidthDp,
                com.lolaspeak.lolaspeak.R.drawable.text_input_border_focused,
                com.lolaspeak.lolaspeak.R.drawable.text_input_fill,
            ),
            createRoundedCompositeDrawable(
                context,
                radiusDp,
                strokeWidthDp,
                com.lolaspeak.lolaspeak.R.drawable.text_input_border_error,
                com.lolaspeak.lolaspeak.R.drawable.text_input_fill,
            ),
            null,
        )

    @JvmOverloads
    fun segmentedProgressNormal(
        context: Context,
        radiusDp: Float = 2f,
        strokeWidthDp: Float = 1f,
    ): Drawable =
        createRoundedCompositeDrawable(
            context,
            radiusDp,
            strokeWidthDp,
            com.lolaspeak.lolaspeak.R.drawable.segmented_progress_bar_border_normal,
            com.lolaspeak.lolaspeak.R.drawable.segmented_progress_bar_fill_normal,
        )

    @JvmOverloads
    fun segmentedProgressCurrent(
        context: Context,
        radiusDp: Float = 2f,
        strokeWidthDp: Float = 1f,
    ): Drawable =
        createRoundedCompositeDrawable(
            context,
            radiusDp,
            strokeWidthDp,
            com.lolaspeak.lolaspeak.R.drawable.segmented_progress_bar_border_current,
            com.lolaspeak.lolaspeak.R.drawable.segmented_progress_bar_fill_current,
        )

    @JvmOverloads
    fun listItemNormal(
        context: Context,
        radiusDp: Float = 24f,
        strokeWidthDp: Float = 1f,
    ): Drawable =
        createRoundedCompositeDrawable(
            context,
            radiusDp,
            strokeWidthDp,
            com.lolaspeak.lolaspeak.R.drawable.list_item_normal_border,
            com.lolaspeak.lolaspeak.R.drawable.list_item_normal_fill,
        )

    @JvmOverloads
    fun listItemGradientBorder(
        context: Context,
        radiusDp: Float = 24f,
        strokeWidthDp: Float = 1f,
    ): Drawable =
        createRoundedCompositeDrawable(
            context,
            radiusDp,
            strokeWidthDp,
            com.lolaspeak.lolaspeak.R.drawable.gradient_border_yellow_blue_pink,
            com.lolaspeak.lolaspeak.R.drawable.list_item_normal_fill,
        )

    @JvmOverloads
    fun listItemSelected(
        context: Context,
        radiusDp: Float = 24f,
        strokeWidthDp: Float = 1f,
    ): Drawable =
        createRoundedCompositeDrawable(
            context,
            radiusDp,
            strokeWidthDp,
            com.lolaspeak.lolaspeak.R.drawable.text_input_border_normal,
            com.lolaspeak.lolaspeak.R.drawable.text_input_fill,
        )

    @JvmOverloads
    fun listItemCorrect(
        context: Context,
        radiusDp: Float = 24f,
        strokeWidthDp: Float = 1f,
    ): Drawable =
        createRoundedCompositeDrawable(
            context,
            radiusDp,
            strokeWidthDp,
            com.lolaspeak.lolaspeak.R.drawable.list_item_correct_border,
            com.lolaspeak.lolaspeak.R.drawable.list_item_correct_fill,
        )

    @JvmOverloads
    fun listItemIncorrect(
        context: Context,
        radiusDp: Float = 24f,
        strokeWidthDp: Float = 1f,
    ): Drawable =
        createRoundedCompositeDrawable(
            context,
            radiusDp,
            strokeWidthDp,
            com.lolaspeak.lolaspeak.R.drawable.list_item_incorrect_border,
            com.lolaspeak.lolaspeak.R.drawable.list_item_incorrect_fill,
        )

    @JvmOverloads
    fun normalTextInput(
        context: Context,
        radiusDp: Float = 24f,
        strokeWidthDp: Float = 1f,
    ): Drawable =
        createRoundedCompositeDrawable(
            context,
            radiusDp,
            strokeWidthDp,
            com.lolaspeak.lolaspeak.R.drawable.text_input_border_normal,
            com.lolaspeak.lolaspeak.R.drawable.text_input_fill,
        )

    @JvmOverloads
    fun focusedTextInput(
        context: Context,
        radiusDp: Float = 24f,
        strokeWidthDp: Float = 1f,
    ): Drawable =
        createRoundedCompositeDrawable(
            context,
            radiusDp,
            strokeWidthDp,
            com.lolaspeak.lolaspeak.R.drawable.text_input_border_focused,
            com.lolaspeak.lolaspeak.R.drawable.text_input_fill,
        )

    @JvmOverloads
    fun cardViewNormal(
        context: Context,
        radiusDp: Float = 24f,
        strokeWidthDp: Float = 1f,
    ): Drawable =
        createRoundedCompositeDrawable(
            context,
            radiusDp,
            strokeWidthDp,
            com.lolaspeak.lolaspeak.R.drawable.secondary_button_border,
            com.lolaspeak.lolaspeak.R.drawable.estimated_result_item_bg,
        )

    @JvmOverloads
    fun cardViewGreen(
        context: Context,
        radiusDp: Float = 24f,
        strokeWidthDp: Float = 1f,
    ): Drawable =
        createRoundedCompositeDrawable(
            context,
            radiusDp,
            strokeWidthDp,
            com.lolaspeak.lolaspeak.R.drawable.secondary_button_border,
            com.lolaspeak.lolaspeak.R.drawable.list_item_green_fill,
        )

    @JvmOverloads
    fun paywallBadge(
        context: Context,
        radiusDp: Float = 30f,
        strokeWidthDp: Float = 1f,
    ): Drawable =
        createRoundedCompositeDrawable(
            context,
            radiusDp,
            strokeWidthDp,
            com.lolaspeak.lolaspeak.R.drawable.paywall_badge_border,
            com.lolaspeak.lolaspeak.R.drawable.paywall_badge_fill,
        )

    @JvmOverloads
    fun grammarSpeakingCurrentTaskCorrect(
        context: Context,
        radiusDp: Float = 24f,
        strokeWidthDp: Float = 1f,
    ): Drawable =
        createRoundedCompositeDrawable(
            context,
            radiusDp,
            strokeWidthDp,
            com.lolaspeak.lolaspeak.R.drawable.grammar_speaking_correct_border,
            null,
        )

    @JvmOverloads
    fun grammarSpeakingCurrentTaskIncorrect(
        context: Context,
        radiusDp: Float = 24f,
        strokeWidthDp: Float = 1f,
    ): Drawable =
        createRoundedCompositeDrawable(
            context,
            radiusDp,
            strokeWidthDp,
            com.lolaspeak.lolaspeak.R.drawable.grammar_speaking_incorrect_border,
            null,
        )

    @JvmOverloads
    fun grammarSpeakingChatTask(
        context: Context,
        radiusDp: Float = 16f,
        strokeWidthDp: Float = 1f,
    ): Drawable =
        createRoundedCompositeDrawable(
            context,
            radiusDp,
            strokeWidthDp,
            com.lolaspeak.lolaspeak.R.drawable.grammar_speaking_chat_border,
            com.lolaspeak.lolaspeak.R.drawable.grammar_speaking_chat_task_fill,
        )

    @JvmOverloads
    fun grammarSpeakingChatCorrect(
        context: Context,
        radiusDp: Float = 16f,
        strokeWidthDp: Float = 1f,
    ): Drawable =
        createRoundedCompositeDrawable(
            context,
            radiusDp,
            strokeWidthDp,
            com.lolaspeak.lolaspeak.R.drawable.grammar_speaking_chat_border,
            com.lolaspeak.lolaspeak.R.drawable.grammar_speaking_chat_correct_fill,
        )

    @JvmOverloads
    fun grammarSpeakingChatIncorrect(
        context: Context,
        radiusDp: Float = 16f,
        strokeWidthDp: Float = 1f,
    ): Drawable =
        createRoundedCompositeDrawable(
            context,
            radiusDp,
            strokeWidthDp,
            com.lolaspeak.lolaspeak.R.drawable.grammar_speaking_chat_border,
            com.lolaspeak.lolaspeak.R.drawable.grammar_speaking_chat_incorrect_fill,
        )

    fun chatBottomPanel(context: Context): Drawable =
        createRoundedCompositeDrawable(
            context,
            32f,
            32f,
            0f,
            0f,
            1f,
            com.lolaspeak.lolaspeak.R.drawable.chats_bottom_panel_border,
            com.lolaspeak.lolaspeak.R.drawable.chats_bottom_panel_fill,
        )

    fun chatPartnerMessage(context: Context): Drawable =
        createRoundedCompositeDrawable(
            context,
            16f,
            16f,
            16f,
            0f,
            1f,
            com.lolaspeak.lolaspeak.R.drawable.chat_partner_message_border,
            com.lolaspeak.lolaspeak.R.drawable.chat_partner_message_fill,
        )

    fun chatUserMessage(context: Context): Drawable =
        createRoundedCompositeDrawable(
            context,
            16f,
            16f,
            0f,
            16f,
            1f,
            com.lolaspeak.lolaspeak.R.drawable.chat_user_message_border,
            com.lolaspeak.lolaspeak.R.drawable.chat_user_message_fill,
        )

    fun chatInfoItem(context: Context): Drawable =
        createRoundedCompositeDrawable(
            context,
            16f,
            1f,
            com.lolaspeak.lolaspeak.R.drawable.bg_white,
            com.lolaspeak.lolaspeak.R.drawable.chats_info_item_background,
        )

    @JvmOverloads
    fun chatHintButton(
        context: Context,
        radiusDp: Float = 24f,
        strokeWidthDp: Float = 1f,
    ): Drawable {
        val normal = createRoundedCompositeDrawable(
            context,
            radiusDp,
            strokeWidthDp,
            com.lolaspeak.lolaspeak.R.drawable.green_button_border,
            com.lolaspeak.lolaspeak.R.drawable.chat_hint_button_fill,
        )
        val pressed = createRoundedCompositeDrawable(
            context,
            radiusDp,
            strokeWidthDp,
            com.lolaspeak.lolaspeak.R.drawable.green_button_border,
            com.lolaspeak.lolaspeak.R.drawable.chat_hint_button_fill,
        ).apply { alpha = 242 }
        return buildStateListDrawable(normal, pressed, null, null, null)
    }

    @JvmOverloads
    fun chatFreeSpeakingErrorAnswer(
        context: Context,
        radiusDp: Float = 16f,
        strokeWidthDp: Float = 1f,
    ): Drawable =
        createRoundedCompositeDrawable(
            context,
            radiusDp,
            strokeWidthDp,
            com.lolaspeak.lolaspeak.R.drawable.free_speaking_error_answer_border,
            null,
        )

    @JvmOverloads
    fun chatTaskContainerNormal(
        context: Context,
        radiusDp: Float = 16f,
        strokeWidthDp: Float = 1f,
    ): Drawable =
        createRoundedCompositeDrawable(
            context,
            radiusDp,
            strokeWidthDp,
            com.lolaspeak.lolaspeak.R.drawable.chats_task_container_normal_border,
            null,
        )
}
