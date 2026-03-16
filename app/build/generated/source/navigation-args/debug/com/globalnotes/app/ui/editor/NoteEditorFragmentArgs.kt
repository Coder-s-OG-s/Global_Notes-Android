package com.globalnotes.app.ui.editor

import android.os.Bundle
import androidx.lifecycle.SavedStateHandle
import androidx.navigation.NavArgs
import kotlin.String
import kotlin.jvm.JvmStatic

public data class NoteEditorFragmentArgs(
  public val noteId: String? = null,
) : NavArgs {
  public fun toBundle(): Bundle {
    val result = Bundle()
    result.putString("noteId", this.noteId)
    return result
  }

  public fun toSavedStateHandle(): SavedStateHandle {
    val result = SavedStateHandle()
    result.set("noteId", this.noteId)
    return result
  }

  public companion object {
    @JvmStatic
    public fun fromBundle(bundle: Bundle): NoteEditorFragmentArgs {
      bundle.setClassLoader(NoteEditorFragmentArgs::class.java.classLoader)
      val __noteId : String?
      if (bundle.containsKey("noteId")) {
        __noteId = bundle.getString("noteId")
      } else {
        __noteId = null
      }
      return NoteEditorFragmentArgs(__noteId)
    }

    @JvmStatic
    public fun fromSavedStateHandle(savedStateHandle: SavedStateHandle): NoteEditorFragmentArgs {
      val __noteId : String?
      if (savedStateHandle.contains("noteId")) {
        __noteId = savedStateHandle["noteId"]
      } else {
        __noteId = null
      }
      return NoteEditorFragmentArgs(__noteId)
    }
  }
}
