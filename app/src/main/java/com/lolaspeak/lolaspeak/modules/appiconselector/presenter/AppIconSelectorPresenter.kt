package com.lolaspeak.lolaspeak.modules.appiconselector.presenter

import java.lang.ref.WeakReference
import com.lolaspeak.lolaspeak.modules.appiconselector.fragment.AppIconSelectorFragmentInput
import com.lolaspeak.lolaspeak.modules.appiconselector.model.AppIconItem

class AppIconSelectorPresenter(
    private val fragment: WeakReference<AppIconSelectorFragmentInput>,
) : AppIconSelectorPresenterInput {

    override fun close() {
        fragment.get()?.close()
    }

    override fun presentIconChange(selectedIconId: Int) {
        fragment.get()?.displayIconChange(selectedIconId)
    }

    override fun presentIcons(models: List<AppIconItem>) {
        fragment.get()?.displayIcons(models)
    }
}
