package com.nena.recipes.ui.auth

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

/** Estado dos formulários de login e cadastro (MVI). */
data class AuthState(
    val name: String = "",
    val email: String = "",
    val password: String = "",
) {
    val canLogin: Boolean get() = email.isNotBlank() && password.isNotBlank()
    val canSignup: Boolean get() = name.isNotBlank() && email.isNotBlank() && password.isNotBlank()
}

sealed interface AuthIntent {
    data class NameChanged(val value: String) : AuthIntent
    data class EmailChanged(val value: String) : AuthIntent
    data class PasswordChanged(val value: String) : AuthIntent
}

/**
 * ViewModel de autenticação. Sem backend real (offline-first/protótipo): apenas
 * valida os campos; a navegação para a área principal é decidida pela tela.
 */
class AuthViewModel : ViewModel() {

    private val _state = MutableStateFlow(AuthState())
    val state: StateFlow<AuthState> = _state.asStateFlow()

    fun onIntent(intent: AuthIntent) {
        when (intent) {
            is AuthIntent.NameChanged -> _state.update { it.copy(name = intent.value) }
            is AuthIntent.EmailChanged -> _state.update { it.copy(email = intent.value) }
            is AuthIntent.PasswordChanged -> _state.update { it.copy(password = intent.value) }
        }
    }
}
