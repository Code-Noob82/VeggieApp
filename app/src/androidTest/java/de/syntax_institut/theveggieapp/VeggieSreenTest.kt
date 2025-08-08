//package de.syntax_institut.theveggieapp
//
//import androidx.compose.ui.test.assertIsDisplayed
//import androidx.compose.ui.test.assertTextEquals
//import androidx.compose.ui.test.junit4.createComposeRule
//import androidx.compose.ui.test.onNodeWithTag
//import androidx.compose.ui.test.performClick
//import de.syntax_institut.theveggieapp.data.FavoriteMealsRepositoryInterface
//import de.syntax_institut.theveggieapp.data.repository.VeggieMealsRepositoryInterface
//import de.syntax_institut.theveggieapp.di.MealSelector
//import de.syntax_institut.theveggieapp.model.FavoriteMeal
//import de.syntax_institut.theveggieapp.model.VeggieMeal
//import de.syntax_institut.theveggieapp.ui.AppNavigation.AppNavigation
//import de.syntax_institut.theveggieapp.ui.theme.TheVeggieAppTheme
//import de.syntax_institut.theveggieapp.ui.theme.favorites.FavoriteViewModel
//import de.syntax_institut.theveggieapp.ui.theme.veggie.VeggieViewModel
//import kotlinx.coroutines.flow.Flow
//import kotlinx.coroutines.flow.flowOf
//import org.junit.After
//import org.junit.Before
//import org.junit.Rule
//import org.junit.Test
//import org.koin.androidx.viewmodel.dsl.viewModel
//import org.koin.core.context.startKoin
//import org.koin.core.context.stopKoin
//import org.koin.dsl.module
//import org.koin.test.KoinTest
//import org.koin.test.inject
//
//// Eine gefälschte Implementierung des Repository für Testzwecke
//class FakeVeggieMealsRepository : VeggieMealsRepositoryInterface {
//    override suspend fun getVeggieMeals(): List<VeggieMeal> {
//        // Erstellt eine Liste mit 40 Dummy-Gerichten für einen vorhersagbaren Test
//        return List(40) { index -> VeggieMeal(mealName = "Meal $index", mealImageURL = "") }
//    }
//}
//
//// Eine gefälschte Implementierung des Favoriten-Repository
//class FakeFavoriteMealsRepository : FavoriteMealsRepositoryInterface {
//    override val allFavoriteMeals: Flow<List<FavoriteMeal>> = flowOf(emptyList())
//    override suspend fun addFavorite(meal: FavoriteMeal) {}
//    override suspend fun removeFavorite(meal: FavoriteMeal) {}
//}
//
//class VeggieScreenTest : KoinTest {
//
//    @get:Rule
//    val composeTestRule = createComposeRule()
//
//    // Die zu testenden ViewModels werden über Koin injiziert
//    private val veggieViewModel: VeggieViewModel by inject()
//    private val favoriteViewModel: FavoriteViewModel by inject()
//
//    @Before
//    fun setup() {
//        // Startet Koin manuell mit den Test-Modulen.
//        // Das sorgt für einen sauberen Zustand vor jedem Test.
//        startKoin {
//            modules(
//                module {
//                    single<VeggieMealsRepositoryInterface> { FakeVeggieMealsRepository() }
//                    single<FavoriteMealsRepositoryInterface> { FakeFavoriteMealsRepository() }
//                    factory { MealSelector() }
//                    viewModel { VeggieViewModel(get(), get(), get()) }
//                    viewModel { FavoriteViewModel(get()) }
//                }
//            )
//        }
//    }
//
//    @After
//    fun tearDown() {
//        // Stoppt Koin nach jedem Test, um den Zustand zurückzusetzen.
//        stopKoin()
//    }
//
//    @Test
//    fun clickRefreshButton_displaysCorrectText() {
//        // Setzt die UI für den Test
//        composeTestRule.setContent {
//            TheVeggieAppTheme {
//                AppNavigation()
//            }
//        }
//
//        // Findet die UI-Elemente über ihre Test-Tags
//        val refreshButton = composeTestRule.onNodeWithTag("RefreshButton")
//        val dishCountText = composeTestRule.onNodeWithTag("DishCountText")
//
//        // Stellt sicher, dass die Elemente sichtbar sind
//        refreshButton.assertIsDisplayed()
//        dishCountText.assertIsDisplayed()
//
//        // Führt einen Klick auf den Button aus
//        refreshButton.performClick()
//
//        // Wartet, bis die UI aktualisiert wurde
//        composeTestRule.waitForIdle()
//
//        // Prüft, ob der Text der Gerichteanzahl korrekt ist
//        dishCountText.assertTextEquals("(40 Gerichte)")
//    }
//}
