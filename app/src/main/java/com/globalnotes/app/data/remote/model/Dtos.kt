package com.globalnotes.app.data.remote.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class NoteDto(
    @SerialName("id")
    val id: String? = null,
    @SerialName("user_id")
    val userId: String,
    @SerialName("title")
    val title: String,
    @SerialName("content")
    val content: String,
    @SerialName("folder_id")
    val folderId: String? = null,
    @SerialName("tags")
    val tags: List<String> = emptyList(),
    @SerialName("is_pinned")
    val isPinned: Boolean = false,
    @SerialName("color")
    val color: String? = null,
    @SerialName("created_at")
    val createdAt: String? = null,
    @SerialName("updated_at")
    val updatedAt: String? = null
)

@Serializable
data class FolderDto(
    @SerialName("id")
    val id: String? = null,
    @SerialName("user_id")
    val userId: String,
    @SerialName("name")
    val name: String,
    @SerialName("created_at")
    val createdAt: String? = null
)
