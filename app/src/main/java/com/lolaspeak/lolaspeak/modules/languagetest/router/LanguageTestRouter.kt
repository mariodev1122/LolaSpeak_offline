package com.lolaspeak.lolaspeak.modules.languagetest.router

import com.lolaspeak.lolaspeak.modules.languagetest.activity.LanguageTestActivity
import java.lang.ref.WeakReference

class LanguageTestRouter(
    private val activity: WeakReference<LanguageTestActivity>,
) : LanguageTestRouterInput {

    override fun close() {
        activity.get()?.finish()
    }
}
