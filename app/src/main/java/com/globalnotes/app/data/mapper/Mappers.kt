package com.globalnotes.app.data.mapper

import com.globalnotes.app.data.local.entity.FolderEntity
import com.globalnotes.app.data.local.entity.NoteEntity
import com.globalnotes.app.data.remote.model.FolderDto
import com.globalnotes.app.data.remote.model.NoteDto
import com.globalnotes.app.domain.model.Folder
import com.globalnotes.app.domain.model.Note
import java.time.OffsetDateTime
import java.time.format.DateTimeFormatter

fun NoteEntity.toDomain() = Note(
    id = id,
    userId = userId,
    title = title,
    content = content,
    folderId = folderId,
    tags = tags,
    isPinned = isPinned,
    color = color,
    createdAt = createdAt,
    updatedAt = updatedAt,
    pendingSync = pendingSync
)

fun Note.toEntity(isDeleted: Boolean = false) = NoteEntity(
    id = id,
    userId = userId,
    title = title,
    content = content,
    folderId = folderId,
    tags = tags,
    isPinned = isPinned,
    color = color,
    createdAt = createdAt,
    updatedAt = updatedAt,
    pendingSync = pendingSync,
    isDeleted = isDeleted
)

fun NoteDto.toEntity(): NoteEntity {
    val formatter = DateTimeFormatter.ISO_OFFSET_DATE_TIME
    return NoteEntity(
        id = id ?: "",
        userId = userId,
        title = title,
        content = content,
        folderId = folderId,
        tags = tags,
        isPinned = isPinned,
        color = color,
        createdAt = createdAt?.let { OffsetDateTime.parse(it, formatter).toInstant().toEpochMilli() } ?: System.currentTimeMillis(),
        updatedAt = updatedAt?.let { OffsetDateTime.parse(it, formatter).toInstant().toEpochMilli() } ?: System.currentTimeMillis(),
        pendingSync = false,
        isDeleted = false
    )
}

fun NoteEntity.toDto() = NoteDto(
    id = id,
    userId = userId,
    title = title,
    content = content,
    folderId = folderId,
    tags = tags,
    isPinned = isPinned,
    color = color
    // Supabase handles timestamps on upsert if omitted or we can format them
)

fun FolderEntity.toDomain() = Folder(
    id = id,
    userId = userId,
    name = name,
    createdAt = createdAt
)

fun Folder.toEntity() = FolderEntity(
    id = id,
    userId = userId,
    name = name,
    createdAt = createdAt
)

fun FolderDto.toEntity(): FolderEntity {
    val formatter = DateTimeFormatter.ISO_OFFSET_DATE_TIME
    return FolderEntity(
        id = id ?: "",
        userId = userId,
        name = name,
        createdAt = createdAt?.let { OffsetDateTime.parse(it, formatter).toInstant().toEpochMilli() } ?: System.currentTimeMillis()
    )
}
