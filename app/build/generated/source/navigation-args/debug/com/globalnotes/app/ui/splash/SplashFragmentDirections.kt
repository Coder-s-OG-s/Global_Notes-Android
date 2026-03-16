package com.globalnotes.app.ui.splash

import androidx.navigation.ActionOnlyNavDirections
import androidx.navigation.NavDirections
import com.globalnotes.app.R

public class SplashFragmentDirections private constructor() {
  public companion object {
    public fun actionSplashToHome(): NavDirections =
        ActionOnlyNavDirections(R.id.action_splash_to_home)

    public fun actionSplashToLogin(): NavDirections =
        ActionOnlyNavDirections(R.id.action_splash_to_login)
  }
}
