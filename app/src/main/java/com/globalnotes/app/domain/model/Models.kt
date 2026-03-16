package com.globalnotes.app.domain.model

data class Note(
    val id: String,
    val userId: String,
    val title: String,
    val content: String,
    val folderId: String? = null,
    val tags: List<String> = emptyList(),
    val isPinned: Boolean = false,
    val color: String? = null,
    val createdAt: Long,
    val updatedAt: Long,
    val pendingSync: Boolean = false
)

data class Folder(
    val id: String,
    val userId: String,
    val name: String,
    val createdAt: Long
)
