package com.nena.recipes.domain.model

/**
 * Perfil do usuário. O protótipo não tem backend de autenticação real, então
 * usamos um perfil de demonstração fixo (espelha USER em App.jsx).
 */
data class UserProfile(
    val name: String,
    val last: String,
    val email: String,
) {
    val fullName: String get() = "$name $last"

    companion object {
        val Demo = UserProfile(name = "Maria", last = "Oliveira", email = "maria.oliveira@email.com")
    }
}
