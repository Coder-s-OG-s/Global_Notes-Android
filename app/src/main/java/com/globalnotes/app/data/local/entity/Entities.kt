package com.globalnotes.app.data.local.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.UUID

@Entity(tableName = "notes")
data class NoteEntity(
    @PrimaryKey
    val id: String = UUID.randomUUID().toString(),
    @ColumnInfo(name = "user_id")
    val userId: String,
    val title: String,
    val content: String,
    @ColumnInfo(name = "folder_id")
    val folderId: String? = null,
    val tags: List<String> = emptyList(),
    @ColumnInfo(name = "is_pinned")
    val isPinned: Boolean = false,
    val color: String? = null,
    @ColumnInfo(name = "created_at")
    val createdAt: Long = System.currentTimeMillis(),
    @ColumnInfo(name = "updated_at")
    val updatedAt: Long = System.currentTimeMillis(),
    
    // Sync flags
    @ColumnInfo(name = "pending_sync")
    val pendingSync: Boolean = false,
    @ColumnInfo(name = "is_deleted")
    val isDeleted: Boolean = false
)

@Entity(tableName = "folders")
data class FolderEntity(
    @PrimaryKey
    val id: String = UUID.randomUUID().toString(),
    @ColumnInfo(name = "user_id")
    val userId: String,
    val name: String,
    @ColumnInfo(name = "created_at")
    val createdAt: Long = System.currentTimeMillis()
)
