package com.globalnotes.app.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.globalnotes.app.domain.model.Note
import com.globalnotes.app.domain.repository.NoteRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val noteRepository: NoteRepository
) : ViewModel() {

    val notes: StateFlow<List<Note>> = noteRepository.getNotesFlow()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun togglePin(note: Note) {
        viewModelScope.launch {
            noteRepository.saveNote(note.copy(isPinned = !note.isPinned, updatedAt = System.currentTimeMillis(), pendingSync = true))
        }
    }

    fun syncNotes() {
        viewModelScope.launch {
            noteRepository.syncNotes()
        }
    }
}
