package com.globalnotes.app.data.local.dao

import androidx.room.*
import com.globalnotes.app.data.local.entity.FolderEntity
import com.globalnotes.app.data.local.entity.NoteEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface NoteDao {
    @Query("SELECT * FROM notes WHERE is_deleted = 0 ORDER BY is_pinned DESC, updated_at DESC")
    fun getAllNotesFlow(): Flow<List<NoteEntity>>

    @Query("SELECT * FROM notes WHERE id = :id")
    suspend fun getNoteById(id: String): NoteEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertNote(note: NoteEntity)

    @Update
    suspend fun updateNote(note: NoteEntity)

    @Query("UPDATE notes SET is_deleted = 1, pending_sync = 1 WHERE id = :id")
    suspend fun softDeleteNote(id: String)

    @Query("SELECT * FROM notes WHERE pending_sync = 1")
    suspend fun getPendingSyncNotes(): List<NoteEntity>

    @Query("DELETE FROM notes WHERE id = :id")
    suspend fun deleteNote(id: String)
}

@Dao
interface FolderDao {
    @Query("SELECT * FROM folders WHERE user_id = :userId")
    fun getFoldersFlow(userId: String): Flow<List<FolderEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFolder(folder: FolderEntity)

    @Delete
    suspend fun deleteFolder(folder: FolderEntity)
}
