package com.globalnotes.app.ui.search

import android.os.Bundle
import androidx.navigation.NavDirections
import com.globalnotes.app.R
import kotlin.Int
import kotlin.String

public class SearchFragmentDirections private constructor() {
  private data class ActionSearchToNoteEditor(
    public val noteId: String? = null,
  ) : NavDirections {
    public override val actionId: Int = R.id.action_search_to_noteEditor

    public override val arguments: Bundle
      get() {
        val result = Bundle()
        result.putString("noteId", this.noteId)
        return result
      }
  }

  public companion object {
    public fun actionSearchToNoteEditor(noteId: String? = null): NavDirections =
        ActionSearchToNoteEditor(noteId)
  }
}
