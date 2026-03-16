package com.globalnotes.app.domain.repository

import com.globalnotes.app.domain.model.Folder
import com.globalnotes.app.domain.model.Note
import kotlinx.coroutines.flow.Flow

interface NoteRepository {
    fun getNotesFlow(): Flow<List<Note>>
    suspend fun getNoteById(id: String): Note?
    suspend fun saveNote(note: Note)
    suspend fun deleteNote(id: String)
    suspend fun syncNotes()
    fun getFoldersFlow(userId: String): Flow<List<Folder>>
    suspend fun saveFolder(folder: Folder)
}

interface AuthRepository {
    suspend fun login(email: String, password: String): Result<Unit>
    suspend fun signUp(email: String, password: String): Result<Unit>
    suspend fun logout(): Result<Unit>
    suspend fun getCurrentUserId(): String?
    fun isSessionActive(): Boolean
}
