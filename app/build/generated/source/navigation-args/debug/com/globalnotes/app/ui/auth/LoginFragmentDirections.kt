package com.globalnotes.app.ui.auth

import androidx.navigation.ActionOnlyNavDirections
import androidx.navigation.NavDirections
import com.globalnotes.app.R

public class LoginFragmentDirections private constructor() {
  public companion object {
    public fun actionLoginToSignUp(): NavDirections =
        ActionOnlyNavDirections(R.id.action_login_to_signUp)

    public fun actionLoginToHome(): NavDirections =
        ActionOnlyNavDirections(R.id.action_login_to_home)
  }
}
