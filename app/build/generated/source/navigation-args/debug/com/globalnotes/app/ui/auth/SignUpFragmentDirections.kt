package com.globalnotes.app.ui.auth

import androidx.navigation.ActionOnlyNavDirections
import androidx.navigation.NavDirections
import com.globalnotes.app.R

public class SignUpFragmentDirections private constructor() {
  public companion object {
    public fun actionSignUpToHome(): NavDirections =
        ActionOnlyNavDirections(R.id.action_signUp_to_home)
  }
}
