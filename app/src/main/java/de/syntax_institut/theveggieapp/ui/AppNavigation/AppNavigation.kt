package de.syntax_institut.theveggieapp.ui.AppNavigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CardGiftcard
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import de.syntax_institut.theveggieapp.navigation.BottomNavigationBar
import de.syntax_institut.theveggieapp.navigation.NavigationItem
import de.syntax_institut.theveggieapp.ui.theme.components.MealOfTheDayDialog
import de.syntax_institut.theveggieapp.ui.theme.favorites.FavoriteViewModel
import de.syntax_institut.theveggieapp.ui.theme.favorites.FavoritesScreen
import de.syntax_institut.theveggieapp.ui.theme.veggie.VeggieScreen
import de.syntax_institut.theveggieapp.ui.theme.veggie.VeggieViewModel
import org.koin.androidx.compose.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppNavigation() {
    val veggieViewModel: VeggieViewModel = koinViewModel()
    val favoriteViewModel: FavoriteViewModel = koinViewModel()

    val veggieMeals by veggieViewModel.veggieMealsState.collectAsState()
    val favoriteMeals by favoriteViewModel.allFavoriteMeals.collectAsState()
    val mealOfTheDay by veggieViewModel.mealOfTheDay.collectAsState()

    val navController = rememberNavController()

    // Zeigt den Dialog an, wenn ein "Gericht des Tages" ausgewählt wurde.
    mealOfTheDay?.let { meal ->
        MealOfTheDayDialog(
            meal = meal,
            onDismiss = { veggieViewModel.clearMealOfTheDay() }
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("The Veggie App") },
                actions = {
                    // NEU: Button für "Gericht des Tages"
                    IconButton(onClick = { veggieViewModel.pickMealOfTheDay() }) {
                        Icon(Icons.Default.CardGiftcard, contentDescription = "Gericht des Tages")
                    }
                    IconButton(onClick = { veggieViewModel.getVeggieMeals() },
                        modifier = Modifier.testTag("RefreshButton")
                    ) {
                        Icon(Icons.Default.Refresh, contentDescription = "Refresh Meals")
                    }
                }
            )
        },
        bottomBar = {
            val navBackStackEntry by navController.currentBackStackEntryAsState()
            val currentDestination = navBackStackEntry?.destination
            BottomNavigationBar(
                navItems = NavigationItem.entries,
                onNavItemClick = { route ->
                    navController.navigate(route) {
                        popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                        launchSingleTop = true
                        restoreState = true
                    }
                },
                isNavItemActive = { route ->
                    currentDestination?.hierarchy?.any { it.route == route } == true
                },
                favoritesCount = favoriteMeals.size
            )
        }
    ) { paddingValues ->
        NavHost(
            navController = navController,
            startDestination = NavigationItem.VeggieList.route,
            modifier = Modifier.padding(paddingValues)
        ) {
            composable(NavigationItem.VeggieList.route) {
                VeggieScreen(viewModel = veggieViewModel, navController = navController)
            }
            composable(NavigationItem.Favorites.route) {
                FavoritesScreen(viewModel = favoriteViewModel, navController = navController)
            }
        }
    }
}