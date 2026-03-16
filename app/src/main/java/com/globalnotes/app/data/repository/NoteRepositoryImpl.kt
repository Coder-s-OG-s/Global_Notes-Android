package com.globalnotes.app.data.repository

import com.globalnotes.app.data.local.dao.FolderDao
import com.globalnotes.app.data.local.dao.NoteDao
import com.globalnotes.app.data.mapper.*
import com.globalnotes.app.data.remote.model.NoteDto
import com.globalnotes.app.domain.model.Folder
import com.globalnotes.app.domain.model.Note
import com.globalnotes.app.domain.repository.NoteRepository
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.postgrest
import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.realtime.PostgresAction
import io.github.jan.supabase.realtime.realtime
import kotlinx.coroutines.flow.*
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class NoteRepositoryImpl @Inject constructor(
    private val noteDao: NoteDao,
    private val folderDao: FolderDao,
    private val supabase: SupabaseClient
) : NoteRepository {

    override fun getNotesFlow(): Flow<List<Note>> = 
        noteDao.getAllNotesFlow().map { entities -> entities.map { it.toDomain() } }

    override suspend fun getNoteById(id: String): Note? = 
        noteDao.getNoteById(id)?.toDomain()

    override suspend fun saveNote(note: Note) {
        val entity = note.toEntity()
        noteDao.insertNote(entity)
        // Try background sync immediately
        trySyncNote(note)
    }

    override suspend fun deleteNote(id: String) {
        noteDao.softDeleteNote(id)
        // Sync delete to remote
    }

    private suspend fun trySyncNote(note: Note) {
        try {
            val dto = note.toEntity().toDto()
            supabase.from("notes").upsert(dto)
            noteDao.insertNote(note.toEntity().copy(pendingSync = false))
        } catch (e: Exception) {
            // Leave pendingSync as true
        }
    }

    override suspend fun syncNotes() {
        val userId = supabase.auth.currentUserOrNull()?.id ?: return
        try {
            val remoteNotes = supabase.from("notes").select {
                filter { eq("user_id", userId) }
            }.decodeList<NoteDto>()
            
            remoteNotes.forEach { dto ->
                noteDao.insertNote(dto.toEntity())
            }
        } catch (e: Exception) {
            // Handle error
        }
    }

    override fun getFoldersFlow(userId: String): Flow<List<Folder>> =
        folderDao.getFoldersFlow(userId).map { entities -> entities.map { it.toDomain() } }

    override suspend fun saveFolder(folder: Folder) {
        folderDao.insertFolder(folder.toEntity())
        // Sync folder
    }
}
