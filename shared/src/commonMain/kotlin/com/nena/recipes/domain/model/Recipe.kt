package com.nena.recipes.domain.model

/**
 * Uma receita de família do app Nena.
 *
 * Espelha os dados-semente do protótipo (data.js) e acrescenta os campos de
 * offline-first ([updatedAt], [syncState]) recomendados no handoff.
 */
data class Recipe(
    val id: String,
    val title: String,
    val category: String,
    val time: String,
    val serves: String,
    val imagePath: String?,
    val description: String,
    val isFavorite: Boolean = false,
    val updatedAt: Long = 0L,
    val syncState: SyncState = SyncState.PENDING,
)

/** Estado de sincronização com a nuvem. O app é completo mesmo só com PENDING (offline-first). */
enum class SyncState {
    PENDING,
    SYNCED;

    companion object {
        fun fromDb(raw: String): SyncState =
            entries.firstOrNull { it.name == raw } ?: PENDING
    }
}
