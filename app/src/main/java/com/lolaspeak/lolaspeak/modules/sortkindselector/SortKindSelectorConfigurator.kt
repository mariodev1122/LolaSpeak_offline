package com.lolaspeak.lolaspeak.modules.sortkindselector

import com.lolaspeak.lolaspeak.modules.sortkindselector.fragment.SortKindSelectorFragment
import com.lolaspeak.lolaspeak.modules.sortkindselector.interactor.SortKindSelectorInteractor
import com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKindItem
import com.lolaspeak.lolaspeak.modules.sortkindselector.presenter.SortKindSelectorPresenter
import com.lolaspeak.lolaspeak.modules.sortkindselector.router.SortKindSelectorRouter
import java.lang.ref.WeakReference

object SortKindSelectorConfigurator {
    fun configure(fragment: SortKindSelectorFragment) {
        fragment.configure(
            SortKindSelectorInteractor(
                SortKindSelectorPresenter(WeakReference(fragment)),
                getSortKindItems(fragment),
            ),
            SortKindSelectorRouter(WeakReference(fragment)),
        )
    }

    private fun getSortKindItems(fragment: SortKindSelectorFragment): List<SortKindItem> {
        return fragment.arguments?.getParcelableArrayList(SortKindSelectorFragment.SORT_KINDS_PARAM)
            ?: emptyList()
    }
}
