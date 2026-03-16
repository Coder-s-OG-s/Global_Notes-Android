package com.globalnotes.app.data.local

import androidx.room.*
import com.globalnotes.app.data.local.dao.FolderDao
import com.globalnotes.app.data.local.dao.NoteDao
import com.globalnotes.app.data.local.entity.FolderEntity
import com.globalnotes.app.data.local.entity.NoteEntity
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

@Database(entities = [NoteEntity::class, FolderEntity::class], version = 1, exportSchema = false)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun noteDao(): NoteDao
    abstract fun folderDao(): FolderDao
}

class Converters {
    @TypeConverter
    fun fromList(list: List<String>): String = Json.encodeToString(list)

    @TypeConverter
    fun toList(value: String): List<String> = try {
        Json.decodeFromString(value)
    } catch (e: Exception) {
        emptyList()
    }
}
