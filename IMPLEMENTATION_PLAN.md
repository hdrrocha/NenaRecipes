# NenaRecipes: Implementation Plan & Architecture Guide

> A recipe management app built with **Kotlin Multiplatform (KMP)** and **Compose Multiplatform**, showcasing modern cross-platform development practices with offline-first architecture.

---

## 🎯 Project Overview

**NenaRecipes** is a cross-platform recipe management application designed to:
- Share recipes across Android and iOS platforms using a single codebase
- Provide an offline-first experience with local data persistence
- Deliver a delightful UI with the Compose framework
- Demonstrate Clean Architecture principles in a real-world KMP project

**Tech Stack:**
- **Language:** Kotlin
- **Platforms:** Android (API 24+), iOS 13+
- **UI Framework:** Jetpack Compose Multiplatform
- **Architecture:** Clean Architecture (Domain/Data/Presentation)
- **State Management:** MVVM + MVI (StateFlow, CoroutineFlows)
- **Dependency Injection:** Koin
- **Persistence:** SQLDelight (offline-first database)
- **Build System:** Gradle with KMP plugin

---

## 📦 Project Structure

```
NenaRecipes/
├── shared/                      # Multiplatform shared module (KMP)
│   ├── src/commonMain/         # Common Kotlin code (both platforms)
│   │   ├── kotlin/com/nena/
│   │   │   ├── domain/         # Business logic & interfaces
│   │   │   ├── data/           # Data repositories & sources
│   │   │   ├── presentation/   # UI state & ViewModels
│   │   │   └── ui/             # Compose components (reusable)
│   │   └── sqldelight/         # Database schema & migrations
│   ├── src/androidMain/        # Android-specific code
│   ├── src/iosMain/            # iOS-specific code
│   └── src/commonTest/         # Shared unit tests (run on JVM host)
│
├── app/                         # Android application module
│   ├── src/main/
│   │   ├── kotlin/             # Android-specific entry point
│   │   ├── AndroidManifest.xml
│   │   └── res/
│   └── build.gradle.kts
│
├── iosApp/                      # iOS application module
│   ├── iosApp/                 # Xcode project wrapper
│   └── README.md               # iOS-specific setup instructions
│
├── build.gradle.kts            # Root build configuration
├── settings.gradle.kts         # Module definitions
└── gradle.properties           # Gradle settings (versions, flags)
```

---

## 🏗️ Architecture Pattern: Clean Architecture + MVVM + MVI

The app follows a layered architecture where each feature implements the same pattern:

### **Layer Breakdown**

#### **1. Domain Layer** (Business Logic)
- **Location:** `commonMain/kotlin/com/nena/domain/`
- **Responsibility:** Pure business logic, independent of frameworks
- **Contains:**
  - Use cases (application logic orchestration)
  - Domain models (entities, value objects)
  - Repository interfaces (abstract data contracts)

```kotlin
// Example: RecipeRepository interface
interface RecipeRepository {
    suspend fun getAllRecipes(): List<Recipe>
    suspend fun saveRecipe(recipe: Recipe): Unit
}
```

#### **2. Data Layer** (Data Management)
- **Location:** `commonMain/kotlin/com/nena/data/`
- **Responsibility:** Data access abstraction
- **Contains:**
  - Repository implementations
  - Data sources (SQLDelight, API, cache)
  - DTOs (Data Transfer Objects)

```kotlin
// Example: RecipeRepositoryImpl uses SQLDelight database
class RecipeRepositoryImpl(
    private val database: NenaDatabase
) : RecipeRepository {
    override suspend fun getAllRecipes(): List<Recipe> =
        database.recipeQueries.selectAll()
            .executeAsList()
            .map { it.toRecipe() }
}
```

#### **3. Presentation Layer** (UI Logic)
- **Location:** `commonMain/kotlin/com/nena/presentation/`
- **Responsibility:** UI state management and event handling
- **Pattern:**
  - **State:** Immutable data class holding current UI state
  - **Intent:** Sealed class defining possible user actions
  - **ViewModel:** Exposes `StateFlow<State>` + `onIntent(Intent)` function
  - **Effects:** One-shot navigation/side effects via `Channel`

```kotlin
// Feature: Recipes List
data class RecipesListState(
    val recipes: List<Recipe> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)

sealed class RecipesListIntent {
    object LoadRecipes : RecipesListIntent()
    data class SelectRecipe(val id: String) : RecipesListIntent()
}

class RecipesListViewModel(
    private val getRecipes: GetRecipesUseCase,
) : ViewModel() {
    private val _state = MutableStateFlow(RecipesListState())
    val state: StateFlow<RecipesListState> = _state.asStateFlow()

    fun onIntent(intent: RecipesListIntent) {
        when (intent) {
            is RecipesListIntent.LoadRecipes -> loadRecipes()
            is RecipesListIntent.SelectRecipe -> navigateToDetail(intent.id)
        }
    }
}
```

#### **4. UI Layer** (Compose Components)
- **Location:** `commonMain/kotlin/com/nena/ui/`
- **Responsibility:** Reusable Compose components
- **Pattern:**
  - Stateless composables that accept state as parameters
  - Event callbacks for user interactions
  - Shared design tokens (colors, typography, dimensions)

```kotlin
@Composable
fun RecipeListScreen(
    state: RecipesListState,
    onIntent: (RecipesListIntent) -> Unit
) {
    when {
        state.isLoading -> LoadingIndicator()
        state.recipes.isEmpty() -> EmptyState()
        else -> LazyColumn {
            items(state.recipes) { recipe ->
                RecipeCard(
                    recipe = recipe,
                    onClick = { onIntent(RecipesListIntent.SelectRecipe(recipe.id)) }
                )
            }
        }
    }
}
```

---

## 💾 Data Persistence: SQLDelight

**Why SQLDelight?**
- Type-safe SQL queries (compile-time checking)
- Automatic generated code (no manual mapping)
- Multiplatform support (shared database code)
- Reactive queries (Flow support)

**Database Schema Location:**
- `shared/src/commonMain/sqldelight/com/nena/recipes/db/`

**Example Schema (Recipe.sq):**
```sql
CREATE TABLE recipe (
    id TEXT PRIMARY KEY,
    title TEXT NOT NULL,
    description TEXT NOT NULL,
    ingredients TEXT NOT NULL,
    instructions TEXT NOT NULL,
    imagePath TEXT,
    createdAt INTEGER NOT NULL,
    updatedAt INTEGER NOT NULL
);

selectAll:
SELECT * FROM recipe;

insertRecipe:
INSERT INTO recipe(id, title, description, ingredients, instructions, imagePath, createdAt, updatedAt)
VALUES (?, ?, ?, ?, ?, ?, ?, ?);
```

**Setup in Gradle:**
```kotlin
plugins {
    id("app.cash.sqldelight")
}

sqldelight {
    databases {
        create("NenaDatabase") {
            packageName.set("com.nena.recipes.db")
            schemaOutputDirectory.set(file("src/commonMain/sqldelight"))
        }
    }
}
```

---

## 🔧 Dependency Injection: Koin

All services, repositories, and ViewModels are registered in Koin modules for testability and flexibility.

**Setup Location:** `commonMain/kotlin/com/nena/di/`

```kotlin
val appModule = module {
    // Database
    single {
        NenaDatabase(
            driver = getSqlDelightDriver() // Platform-specific
        )
    }

    // Repositories
    single<RecipeRepository> {
        RecipeRepositoryImpl(get())
    }

    // Use Cases
    single { GetRecipesUseCase(get()) }
    single { SaveRecipeUseCase(get()) }

    // ViewModels
    viewModel { RecipesListViewModel(get()) }
    viewModel { RecipeDetailViewModel(get()) }
}
```

---

## 🎨 Design Decisions & Trade-Offs

### **1. No Image Loader (Coil)**
**Decision:** Recipe images are shown as gradient placeholders instead of loading remote images.

**Why:**
- Keeps the app offline-first and functional without network
- Reduces dependencies and app size
- Aligns with educational/demo purpose

**How to Change:**
- Add Coil dependency to `shared/build.gradle.kts`
- Replace `RecipeImagePlaceholder()` with `AsyncImage()` in UI components
- Update `Recipe.imagePath` handling if using remote URLs

---

### **2. UI-Only Authentication**
**Decision:** Login/Signup screens validate fields locally but don't connect to a backend.

**Current Flow:**
- User sees Login/Signup screens
- Fields are validated (non-empty, password strength)
- Navigation proceeds with demo user `UserProfile.Demo` (Maria Oliveira)
- No actual authentication backend

**Why:**
- Keeps the project standalone and offline-first
- Avoids backend server setup for learning purposes
- Can be replaced with real auth backend (Firebase, custom API) without changing UI layer

---

### **3. Font Fallback to `FontFamily.Default`**
**Decision:** Custom fonts (Quicksand, Nunito) are not bundled; the app falls back to default system fonts.

**Current Setup:**
- `DisplayFamily` and `BodyFamily` in `Type.kt` use defaults
- Weights and sizes match the original design intent

**How to Add Custom Fonts:**
1. Place `.ttf` files in `shared/composeResources/font/`
2. Create font families in `Type.kt`:
   ```kotlin
   val QuicksandFamily = FontFamily(Font(Res.font.quicksand))
   val NunitoFamily = FontFamily(Font(Res.font.nunito))
   ```
3. Update `DisplayFamily` and `BodyFamily` in typography configuration

---

### **4. Mascot: SVG as Canvas Drawing**
**Decision:** The app's mascot (grandma character) is implemented as a Compose Canvas drawing instead of an image file.

**Location:** `commonMain/kotlin/com/nena/ui/mascot/NenaMascot.kt`

**Implementation:**
- Uses Canvas with Compose shapes (circles, paths)
- SVG paths parsed with `PathParser`
- ViewBox: 200×200
- Scalable and vectorized

---

## 🧪 Testing Strategy

### **Unit Tests (CommonTest)**

Tests run on the **JVM host** via the `:shared:testAndroidHostTest` Gradle task.

**Key Setup:**
```kotlin
// In build.gradle.kts
androidLibrary {
    withHostTestBuilder {} // Enables commonTest to run on JVM
}
```

**Testing ViewModels with StateFlow:**
⚠️ **Important:** When testing a `ViewModel` with `stateIn(WhileSubscribed)`, use `UnconfinedTestDispatcher` and keep a subscriber alive:

```kotlin
@Test
fun testRecipesListLoading() = runTest(UnconfinedTestDispatcher()) {
    val vm = RecipesListViewModel(mockGetRecipesUseCase)
    
    // Keep subscriber alive (NOT test scope—causes UncompletedCoroutinesError)
    backgroundScope.launch { vm.state.collect() }
    
    vm.onIntent(RecipesListIntent.LoadRecipes)
    
    assertEquals(true, vm.state.value.isLoading)
}
```

**Run Tests:**
```bash
export JAVA_HOME="/Applications/Android Studio.app/Contents/jbr/Contents/Home"
./gradlew :shared:testAndroidHostTest
```

---

## 🚀 Building & Running

### **Prerequisites**
- **Android:** Android SDK (API 24+), Android Studio
- **iOS:** Xcode, iOS 13+ deployment target
- **Kotlin:** Gradle handles the Kotlin compiler

### **Build APK (Android)**
```bash
export JAVA_HOME="/Applications/Android Studio.app/Contents/jbr/Contents/Home"
./gradlew :app:assembleDebug
# Output: app/build/outputs/apk/debug/app-debug.apk
```

### **Build iOS**
1. Open `iosApp/iosApp.xcworkspace` (not `.xcodeproj`)
2. Select target device or simulator
3. Build via Xcode (⌘B) or CLI:
   ```bash
   xcodebuild -workspace iosApp/iosApp.xcworkspace \
     -scheme iosApp \
     -configuration Debug \
     -derivedDataPath build
   ```

### **Gradle Wrapper Issues**
If `./gradlew` fails, ensure `JAVA_HOME` points to Android Studio's JBR:
```bash
export JAVA_HOME="/Applications/Android Studio.app/Contents/jbr/Contents/Home"
# Or add to ~/.zshrc or ~/.bash_profile for persistence
```

---

## 📋 Key Files Reference

| File | Purpose |
|------|---------|
| `shared/build.gradle.kts` | Multiplatform module config (KMP, Compose, SQLDelight, Koin) |
| `app/build.gradle.kts` | Android app config (manifestPlaceholders, signing) |
| `shared/src/commonMain/kotlin/com/nena/di/` | Koin dependency injection setup |
| `shared/src/commonMain/kotlin/com/nena/domain/` | Use cases and repository interfaces |
| `shared/src/commonMain/kotlin/com/nena/data/` | Repository implementations and data sources |
| `shared/src/commonMain/kotlin/com/nena/presentation/` | ViewModels and state management |
| `shared/src/commonMain/kotlin/com/nena/ui/` | Shared Compose components |
| `shared/src/commonMain/sqldelight/` | Database schema files (.sq) |
| `shared/src/commonTest/` | Unit tests (run via `:shared:testAndroidHostTest`) |
| `shared/src/androidMain/` | Android-specific implementations (SQLiteDriver) |
| `shared/src/iosMain/` | iOS-specific implementations (NativeSqliteDriver) |

---

## 🔄 How to Replicate This Project

### **Step 1: Set Up KMP Project**
```bash
# Create new KMP project using Kotlin template or Android Studio wizard
# Or clone this repo and study the structure
git clone <repo-url>
cd NenaRecipes
export JAVA_HOME="/Applications/Android Studio.app/Contents/jbr/Contents/Home"
./gradlew build
```

### **Step 2: Implement Layers**
1. **Domain:** Define entities, use cases, and repository interfaces
2. **Data:** Implement repositories using chosen persistence (SQLDelight, Room, etc.)
3. **Presentation:** Create ViewModels with State + Intent pattern
4. **UI:** Build Compose components with stateless design

### **Step 3: Add Database**
- Use SQLDelight for `build.gradle.kts` setup
- Define `.sq` schema files
- Generate code via Gradle build

### **Step 4: Set Up DI**
- Use Koin for lightweight DI
- Register all repositories, use cases, and ViewModels

### **Step 5: Platform-Specific Setup**
- **Android:** Create `MainActivity` and Compose entry point
- **iOS:** Create `ContentView` wrapper in SwiftUI
- Handle platform-specific drivers (SQLite, file I/O)

### **Step 6: Test & Validate**
```bash
./gradlew :shared:testAndroidHostTest
./gradlew :app:assembleDebug
xcodebuild -workspace iosApp/iosApp.xcworkspace -scheme iosApp build
```

---

## 📚 Learning Resources

- **Kotlin Multiplatform:** https://kotlinlang.org/docs/multiplatform.html
- **Compose Multiplatform:** https://www.jetbrains.com/help/kotlin-multiplatform-dev/compose-multiplatform-getting-started.html
- **SQLDelight:** https://github.com/cashapp/sqldelight
- **Koin Dependency Injection:** https://insert-koin.io/
- **Clean Architecture:** https://blog.cleancoder.com/uncle-bob/2012/08/13/the-clean-architecture.html

---

## 🤝 Contributing

If you'd like to extend or modify this project:

1. Follow the existing architecture pattern (Domain/Data/Presentation)
2. Add tests in `commonTest` for business logic
3. Use Koin for dependency injection—avoid singletons
4. Keep platform-specific code in `androidMain` / `iosMain`
5. Prefer composition over inheritance in Compose components

---

## 📝 License

This project is provided as an educational reference. Feel free to use, modify, and learn from it!

---

**Happy coding! 🚀**
