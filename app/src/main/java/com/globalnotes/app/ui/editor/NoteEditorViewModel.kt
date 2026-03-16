package com.globalnotes.app.ui.editor

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.globalnotes.app.domain.model.Note
import com.globalnotes.app.domain.repository.AuthRepository
import com.globalnotes.app.domain.repository.NoteRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.util.UUID
import javax.inject.Inject

@HiltViewModel
class NoteEditorViewModel @Inject constructor(
    private val noteRepository: NoteRepository,
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _note = MutableStateFlow<Note?>(null)
    val note = _note.asStateFlow()

    fun loadNote(id: String?) {
        if (id == null) {
            viewModelScope.launch {
                val userId = authRepository.getCurrentUserId() ?: ""
                _note.value = Note(
                    id = UUID.randomUUID().toString(),
                    userId = userId,
                    title = "",
                    content = "",
                    createdAt = System.currentTimeMillis(),
                    updatedAt = System.currentTimeMillis()
                )
            }
        } else {
            viewModelScope.launch {
                _note.value = noteRepository.getNoteById(id)
            }
        }
    }

    fun saveNote(title: String, content: String) {
        val currentNote = _note.value ?: return
        if (currentNote.title == title && currentNote.content == content) return

        viewModelScope.launch {
            val updatedNote = currentNote.copy(
                title = title,
                content = content,
                updatedAt = System.currentTimeMillis(),
                pendingSync = true
            )
            noteRepository.saveNote(updatedNote)
            _note.value = updatedNote
        }
    }

    fun deleteNote() {
        val currentNote = _note.value ?: return
        viewModelScope.launch {
            noteRepository.deleteNote(currentNote.id)
        }
    }
}
