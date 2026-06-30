package com.lolaspeak.lolaspeak.modules.sortkindselector.fragment

import android.app.Dialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.os.bundleOf
import androidx.fragment.app.setFragmentResult
import androidx.recyclerview.widget.LinearLayoutManager
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.EdgeToEdgeBottomSheetDialogFragment
import com.lolaspeak.lolaspeak.databinding.FragmentSortKindSelectorBinding
import com.lolaspeak.lolaspeak.modules.sortkindselector.SortKindSelectorConfigurator
import com.lolaspeak.lolaspeak.modules.sortkindselector.adapters.SortKindItemAdapter
import com.lolaspeak.lolaspeak.modules.sortkindselector.interactor.SortKindSelectorInteractorInput
import com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKind
import com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKindItem
import com.lolaspeak.lolaspeak.modules.sortkindselector.router.SortKindSelectorRouterInput

class SortKindSelectorFragment : EdgeToEdgeBottomSheetDialogFragment(), SortKindSelectorFragmentInput {

    private lateinit var interactor: SortKindSelectorInteractorInput
    private lateinit var router: SortKindSelectorRouterInput
    private lateinit var sortKindItemAdapter: SortKindItemAdapter
    private var _binding: FragmentSortKindSelectorBinding? = null
    private val binding get() = _binding!!

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        return super.onCreateDialog(savedInstanceState).apply {
            context?.setTheme(R.style.BottomSheetDialogTheme)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        _binding = FragmentSortKindSelectorBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        SortKindSelectorConfigurator.configure(this)
        configureView()
        interactor.initialize()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    fun configure(interactor: SortKindSelectorInteractorInput, router: SortKindSelectorRouterInput) {
        this.interactor = interactor
        this.router = router
    }

    private fun configureView() {
        binding.sortKindRecyclerView.layoutManager = LinearLayoutManager(context)
        binding.sortKindRecyclerView.itemAnimator = null
        sortKindItemAdapter = SortKindItemAdapter { kind ->
            interactor.selectSortKind(kind)
        }
        binding.sortKindRecyclerView.adapter = sortKindItemAdapter
    }

    override fun close() {
        router.close()
    }

    override fun displaySortKinds(items: List<SortKindItem>) {
        sortKindItemAdapter.submitList(items)
    }

    override fun displaySortKindResult(kind: SortKind) {
        setFragmentResult(SORT_RESULT_KEY, bundleOf(SELECTED_SORT_KIND_PARAM to kind))
    }

    companion object {
        const val TAG = "SortKindSelectorFragment"
        const val SORT_KINDS_PARAM = "SORT_KINDS_PARAM"
        const val SELECTED_SORT_KIND_PARAM = "SELECTED_SORT_KIND_PARAM"
        const val SORT_RESULT_KEY = "SORT_RESULT_KEY"

        @JvmStatic
        fun newInstance(sortKinds: List<SortKindItem>): SortKindSelectorFragment {
            return SortKindSelectorFragment().apply {
                arguments = bundleOf(SORT_KINDS_PARAM to ArrayList(sortKinds))
            }
        }
    }
}
