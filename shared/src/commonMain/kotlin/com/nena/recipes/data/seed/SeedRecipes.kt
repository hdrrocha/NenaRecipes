package com.nena.recipes.data.seed

import com.nena.recipes.domain.model.Recipe
import com.nena.recipes.domain.model.SyncState

/**
 * Receitas-semente iniciais — espelham SEED_RECIPES de nena/data.js.
 * As imagens originais eram URLs remotas do Unsplash; aqui guardamos o caminho
 * em [Recipe.imagePath] (Coil/painel de imagem pode carregá-las quando online).
 */
object SeedRecipes {

    private fun img(id: String) =
        "https://images.unsplash.com/photo-$id?w=900&q=72&auto=format&fit=crop"

    val recipes: List<Recipe> = listOf(
        Recipe(
            id = "r1",
            title = "Bolo de Chocolate da Vó",
            category = "Bolos",
            time = "50 min",
            serves = "8 porções",
            imagePath = img("1578985545062-69928b1d9587"),
            description = "O bolo que a Nena fazia todo domingo, com aquela cobertura de brigadeiro mole que escorre pelas laterais. A massa fica fofinha porque a gente bate as claras em neve por último — esse é o segredo dela.\n\nPolvilhe um pouquinho de chocolate em pó por cima antes de servir e chame todo mundo pra mesa enquanto ainda está morno.",
            isFavorite = false,
            updatedAt = 6,
            syncState = SyncState.SYNCED,
        ),
        Recipe(
            id = "r2",
            title = "Torta de Morango",
            category = "Doces",
            time = "40 min",
            serves = "10 fatias",
            imagePath = img("1565958011703-44f9829ba187"),
            description = "Camadas de pão de ló leve, creme de baunilha e morangos fresquinhos da feira. É a sobremesa de aniversário aqui de casa há três gerações.\n\nDeixe gelar por pelo menos duas horas antes de cortar — fica muito mais firme e bonita na hora de servir.",
            isFavorite = true,
            updatedAt = 5,
            syncState = SyncState.SYNCED,
        ),
        Recipe(
            id = "r3",
            title = "Panqueca de Domingo",
            category = "Café da manhã",
            time = "20 min",
            serves = "4 porções",
            imagePath = img("1567620905732-2d1ec7ab7445"),
            description = "Panquecas altas e douradas, regadas com mel e banana caramelizada. A manhã de domingo não começa sem elas.\n\nDeixe a massa descansar cinco minutinhos antes de fritar — elas crescem mais e ficam macias por dentro.",
            isFavorite = false,
            updatedAt = 4,
            syncState = SyncState.SYNCED,
        ),
        Recipe(
            id = "r4",
            title = "Macarronada da Família",
            category = "Massas",
            time = "35 min",
            serves = "6 porções",
            imagePath = img("1551183053-bf91a1d81141"),
            description = "Molho de tomate cozido devagar com manjericão do quintal e bastante queijo ralado por cima. O cheiro toma conta da casa inteira.\n\nReserve um pouquinho da água do cozimento da massa pra acertar o molho no final — fica sedoso e gruda na medida certa.",
            isFavorite = false,
            updatedAt = 3,
            syncState = SyncState.SYNCED,
        ),
        Recipe(
            id = "r5",
            title = "Frango Caipira",
            category = "Salgados",
            time = "1h10",
            serves = "6 porções",
            imagePath = img("1565557623262-b51c2513a641"),
            description = "Frango cozido lentamente com açafrão da terra, alho e cheiro-verde, daquele jeito raiz. O caldo encorpado pede um arroz branco soltinho e farofa.\n\nNão tenha pressa: é o tempo no fogo baixo que deixa a carne se soltando do osso.",
            isFavorite = false,
            updatedAt = 2,
            syncState = SyncState.SYNCED,
        ),
        Recipe(
            id = "r6",
            title = "Café Colonial",
            category = "Café da manhã",
            time = "25 min",
            serves = "5 porções",
            imagePath = img("1493770348161-369560ae357d"),
            description = "Uma mesa farta de pães caseiros, geleias, frutas e bolos para reunir a família com calma na manhã de feriado.\n\nMonte tudo em pratinhos variados no centro da mesa — a graça é cada um se servir do que tem mais vontade.",
            isFavorite = false,
            updatedAt = 1,
            syncState = SyncState.SYNCED,
        ),
    )
}
