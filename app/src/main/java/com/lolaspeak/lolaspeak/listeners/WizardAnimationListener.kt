package com.lolaspeak.lolaspeak.listeners

import android.animation.Animator
import android.view.View

class WizardAnimationListener(private val textView: View) : Animator.AnimatorListener {
    override fun onAnimationStart(animation: Animator) {
        textView.visibility = View.VISIBLE
    }

    override fun onAnimationEnd(animation: Animator) {
        textView.visibility = View.GONE
    }

    override fun onAnimationCancel(animation: Animator) = Unit

    override fun onAnimationRepeat(animation: Animator) = Unit
}
