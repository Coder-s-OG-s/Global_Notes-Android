package com.globalnotes.app.ui.home

import android.os.Bundle
import androidx.navigation.NavDirections
import com.globalnotes.app.R
import kotlin.Int
import kotlin.String

public class HomeFragmentDirections private constructor() {
  private data class ActionHomeToNoteEditor(
    public val noteId: String? = null,
  ) : NavDirections {
    public override val actionId: Int = R.id.action_home_to_noteEditor

    public override val arguments: Bundle
      get() {
        val result = Bundle()
        result.putString("noteId", this.noteId)
        return result
      }
  }

  public companion object {
    public fun actionHomeToNoteEditor(noteId: String? = null): NavDirections =
        ActionHomeToNoteEditor(noteId)
  }
}
