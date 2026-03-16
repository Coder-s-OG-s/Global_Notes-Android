package com.globalnotes.app.ui.splash

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.globalnotes.app.domain.repository.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SplashViewModel @Inject constructor(
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _destination = MutableSharedFlow<SplashDestination>()
    val destination = _destination.asSharedFlow()

    fun checkAuth() {
        viewModelScope.launch {
            // Simulate short splash delay
            kotlinx.coroutines.delay(1000)
            if (authRepository.isSessionActive()) {
                _destination.emit(SplashDestination.Home)
            } else {
                _destination.emit(SplashDestination.Login)
            }
        }
    }

    sealed class SplashDestination {
        object Home : SplashDestination()
        object Login : SplashDestination()
    }
}
