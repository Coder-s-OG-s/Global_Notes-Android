package com.globalnotes.app.ui.folder

import android.os.Bundle
import androidx.lifecycle.SavedStateHandle
import androidx.navigation.NavArgs
import java.lang.IllegalArgumentException
import kotlin.String
import kotlin.jvm.JvmStatic

public data class FolderFragmentArgs(
  public val folderId: String,
) : NavArgs {
  public fun toBundle(): Bundle {
    val result = Bundle()
    result.putString("folderId", this.folderId)
    return result
  }

  public fun toSavedStateHandle(): SavedStateHandle {
    val result = SavedStateHandle()
    result.set("folderId", this.folderId)
    return result
  }

  public companion object {
    @JvmStatic
    public fun fromBundle(bundle: Bundle): FolderFragmentArgs {
      bundle.setClassLoader(FolderFragmentArgs::class.java.classLoader)
      val __folderId : String?
      if (bundle.containsKey("folderId")) {
        __folderId = bundle.getString("folderId")
        if (__folderId == null) {
          throw IllegalArgumentException("Argument \"folderId\" is marked as non-null but was passed a null value.")
        }
      } else {
        throw IllegalArgumentException("Required argument \"folderId\" is missing and does not have an android:defaultValue")
      }
      return FolderFragmentArgs(__folderId)
    }

    @JvmStatic
    public fun fromSavedStateHandle(savedStateHandle: SavedStateHandle): FolderFragmentArgs {
      val __folderId : String?
      if (savedStateHandle.contains("folderId")) {
        __folderId = savedStateHandle["folderId"]
        if (__folderId == null) {
          throw IllegalArgumentException("Argument \"folderId\" is marked as non-null but was passed a null value")
        }
      } else {
        throw IllegalArgumentException("Required argument \"folderId\" is missing and does not have an android:defaultValue")
      }
      return FolderFragmentArgs(__folderId)
    }
  }
}
