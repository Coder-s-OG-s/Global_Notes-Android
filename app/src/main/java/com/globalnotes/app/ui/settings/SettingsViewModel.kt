package com.globalnotes.app.ui.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.globalnotes.app.domain.repository.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _events = MutableSharedFlow<SettingsEvent>()
    val events = _events.asSharedFlow()

    fun logout() {
        viewModelScope.launch {
            val result = authRepository.logout()
            if (result.isSuccess) {
                _events.emit(SettingsEvent.LogoutSuccess)
            }
        }
    }

    sealed class SettingsEvent {
        object LogoutSuccess : SettingsEvent()
    }
}
