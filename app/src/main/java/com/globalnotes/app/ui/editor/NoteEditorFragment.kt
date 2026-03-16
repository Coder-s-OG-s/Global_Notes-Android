package com.globalnotes.app.ui.editor

import android.graphics.Color
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.globalnotes.app.R
import com.globalnotes.app.databinding.FragmentNoteEditorBinding
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import java.util.Timer
import java.util.TimerTask

@AndroidEntryPoint
class NoteEditorFragment : Fragment(R.layout.fragment_note_editor) {
    private var _binding: FragmentNoteEditorBinding? = null
    private val binding get() = _binding!!
    private val viewModel: NoteEditorViewModel by viewModels()
    private val args: NoteEditorFragmentArgs by navArgs()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentNoteEditorBinding.bind(view)

        viewModel.loadNote(args.noteId)

        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.note.collect { note ->
                note?.let {
                    if (binding.etTitle.text!!.isEmpty()) binding.etTitle.setText(it.title)
                    if (binding.etContent.text!!.isEmpty()) binding.etContent.setText(it.content)
                    it.color?.let { color -> 
                        try {
                            binding.editorRoot.setBackgroundColor(Color.parseColor(color))
                        } catch (e: Exception) {
                            // Invalid color format
                        }
                    }
                }
            }
        }

        setupAutoSave()

        binding.btnDelete.setOnClickListener {
            viewModel.deleteNote()
            findNavController().popBackStack()
        }
    }

    private fun setupAutoSave() {
        val watcher = object : TextWatcher {
            private var timer = Timer()
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                timer.cancel()
                timer = Timer()
                timer.schedule(object : TimerTask() {
                    override fun run() {
                        lifecycleScope.launch {
                            viewModel.saveNote(
                                binding.etTitle.text.toString(),
                                binding.etContent.text.toString()
                            )
                        }
                    }
                }, 1500)
            }
            override fun afterTextChanged(s: Editable?) {}
        }
        binding.etTitle.addTextChangedListener(watcher)
        binding.etContent.addTextChangedListener(watcher)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
