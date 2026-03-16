package com.globalnotes.app.util

import com.globalnotes.app.data.local.dao.NoteDao
import com.globalnotes.app.data.mapper.toDto
import com.globalnotes.app.domain.repository.NoteRepository
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.postgrest.from
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SyncManager @Inject constructor(
    private val noteDao: NoteDao,
    private val noteRepository: NoteRepository,
    private val supabase: SupabaseClient,
    private val connectivityObserver: ConnectivityObserver
) {
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    fun startSyncing() {
        scope.launch {
            connectivityObserver.observe().collectLatest { status ->
                if (status == ConnectivityObserver.Status.Available) {
                    syncPendingNotes()
                }
            }
        }
    }

    suspend fun syncPendingNotes() {
        val pendingNotes = noteDao.getPendingSyncNotes()
        pendingNotes.forEach { entity ->
            try {
                if (entity.isDeleted) {
                    supabase.from("notes").delete {
                        filter { eq("id", entity.id) }
                    }
                    noteDao.deleteNote(entity.id)
                } else {
                    val dto = entity.toDto()
                    supabase.from("notes").upsert(dto)
                    noteDao.insertNote(entity.copy(pendingSync = false))
                }
            } catch (e: Exception) {
                // Ignore, will try again later
            }
        }
    }
}
