package com.globalnotes.app.ui.folder

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.globalnotes.app.domain.model.Note
import com.globalnotes.app.domain.repository.NoteRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import javax.inject.Inject

@HiltViewModel
class FolderViewModel @Inject constructor(
    private val noteRepository: NoteRepository
) : ViewModel() {

    private val _folderId = MutableStateFlow<String?>(null)
    val folderId = _folderId.asStateFlow()

    val folderNotes: StateFlow<List<Note>> = _folderId
        .flatMapLatest { id ->
            noteRepository.getNotesFlow().map { notes ->
                notes.filter { it.folderId == id }
            }
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun setFolderId(id: String?) {
        _folderId.value = id
    }
}
