package com.globalnotes.app.ui.folder

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import androidx.recyclerview.widget.StaggeredGridLayoutManager
import com.globalnotes.app.R
import com.globalnotes.app.databinding.FragmentFolderBinding
import com.globalnotes.app.ui.home.NoteAdapter
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class FolderFragment : Fragment(R.layout.fragment_folder) {

    private var _binding: FragmentFolderBinding? = null
    private val binding get() = _binding!!
    private val viewModel: FolderViewModel by viewModels()
    private val args: FolderFragmentArgs by navArgs()
    private lateinit var adapter: NoteAdapter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentFolderBinding.bind(view)

        viewModel.setFolderId(args.folderId)

        adapter = NoteAdapter { note ->
            val action = FolderFragmentDirections.actionFolderToNoteEditor(note.id)
            findNavController().navigate(action)
        }

        binding.rvFolderNotes.layoutManager = StaggeredGridLayoutManager(2, StaggeredGridLayoutManager.VERTICAL)
        binding.rvFolderNotes.adapter = adapter

        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.folderNotes.collect { notes ->
                adapter.submitList(notes)
            }
        }
        
        binding.toolbar.setNavigationOnClickListener {
            findNavController().popBackStack()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
