package com.nena.recipes.data.mapper

import com.nena.recipes.domain.model.Recipe
import com.nena.recipes.domain.model.SyncState
import com.nena.recipes.db.Recipe as DbRecipe

/** Converte a linha gerada pelo SQLDelight no modelo de domínio (isFavorite Long → Boolean). */
fun DbRecipe.toDomain(): Recipe = Recipe(
    id = id,
    title = title,
    category = category,
    time = time,
    serves = serves,
    imagePath = imagePath,
    description = description,
    isFavorite = isFavorite == 1L,
    updatedAt = updatedAt,
    syncState = SyncState.fromDb(syncState),
)
