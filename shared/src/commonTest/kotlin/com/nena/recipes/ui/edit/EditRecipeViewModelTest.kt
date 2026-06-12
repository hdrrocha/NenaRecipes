package com.nena.recipes.ui.edit

import androidx.lifecycle.SavedStateHandle
import com.nena.recipes.domain.usecase.ObserveRecipeUseCase
import com.nena.recipes.domain.usecase.SaveRecipeUseCase
import com.nena.recipes.ui.nav.RecipesDestinations
import com.nena.recipes.util.FakeRecipeRepository
import com.nena.recipes.util.recipe
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

@OptIn(ExperimentalCoroutinesApi::class)
class EditRecipeViewModelTest {

    @BeforeTest fun setup() = Dispatchers.setMain(UnconfinedTestDispatcher())
    @AfterTest fun teardown() = Dispatchers.resetMain()

    private fun viewModel(repo: FakeRecipeRepository, id: String? = null): EditRecipeViewModel {
        val handle = SavedStateHandle(if (id != null) mapOf(RecipesDestinations.ARG_RECIPE_ID to id) else emptyMap())
        return EditRecipeViewModel(handle, ObserveRecipeUseCase(repo), SaveRecipeUseCase(repo))
    }

    @Test
    fun new_recipe_starts_blank_not_editing() = runTest {
        val vm = viewModel(FakeRecipeRepository())
        assertEquals("", vm.state.value.title)
        assertEquals(false, vm.state.value.isEditing)
    }

    @Test
    fun save_uses_default_title_when_blank() = runTest {
        val repo = FakeRecipeRepository()
        val vm = viewModel(repo)

        val saved = vm.effects.let { effects ->
            vm.onIntent(EditRecipeIntent.Save)
            (effects.first() as EditRecipeEffect.Saved).recipeId
        }

        val stored = repo.snapshot().first { it.id == saved }
        assertEquals("Receita sem título", stored.title)
        assertEquals("—", stored.time)
        assertEquals("—", stored.serves)
    }

    @Test
    fun editing_prefills_and_preserves_favorite() = runTest {
        val repo = FakeRecipeRepository(listOf(recipe("a", title = "Bolo", isFavorite = true)))
        val vm = viewModel(repo, id = "a")

        assertEquals("Bolo", vm.state.value.title)
        assertTrue(vm.state.value.isEditing)

        vm.onIntent(EditRecipeIntent.TitleChanged("Bolo editado"))
        vm.onIntent(EditRecipeIntent.Save)
        vm.effects.first()

        val stored = repo.snapshot().first { it.id == "a" }
        assertEquals("Bolo editado", stored.title)
        assertTrue(stored.isFavorite, "favorito deve ser preservado ao editar")
    }
}
