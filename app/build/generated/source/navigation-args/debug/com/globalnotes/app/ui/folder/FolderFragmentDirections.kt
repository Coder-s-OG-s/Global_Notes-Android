package com.globalnotes.app.ui.folder

import android.os.Bundle
import androidx.navigation.NavDirections
import com.globalnotes.app.R
import kotlin.Int
import kotlin.String

public class FolderFragmentDirections private constructor() {
  private data class ActionFolderToNoteEditor(
    public val noteId: String? = null,
  ) : NavDirections {
    public override val actionId: Int = R.id.action_folder_to_noteEditor

    public override val arguments: Bundle
      get() {
        val result = Bundle()
        result.putString("noteId", this.noteId)
        return result
      }
  }

  public companion object {
    public fun actionFolderToNoteEditor(noteId: String? = null): NavDirections =
        ActionFolderToNoteEditor(noteId)
  }
}
