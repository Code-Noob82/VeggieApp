package de.syntax_institut.theveggieapp.ui.AppNavigation

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.sp
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import de.syntax_institut.theveggieapp.navigation.BottomNavigationBar
import de.syntax_institut.theveggieapp.navigation.NavigationItem
import de.syntax_institut.theveggieapp.ui.theme.favorites.FavoriteViewModel
import de.syntax_institut.theveggieapp.ui.theme.favorites.FavoritesScreen
import de.syntax_institut.theveggieapp.ui.theme.veggie.VeggieScreen
import de.syntax_institut.theveggieapp.ui.theme.veggie.VeggieViewModel
import org.koin.androidx.compose.koinViewModel

// Definiert die Routen für die Navigation
enum class Screen {
    Veggie,
    Favorites
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppNavigation() {
    // Holt die ViewModels direkt von Koin.
    val veggieViewModel: VeggieViewModel = koinViewModel()
    val favoriteViewModel: FavoriteViewModel = koinViewModel()

    // Sammelt die States ein, damit die Top- und Bottom-Bar die Zähler anzeigen können.
    val veggieMeals by veggieViewModel.veggieMealsState.collectAsState()
    val favoriteMeals by favoriteViewModel.allFavoriteMeals.collectAsState()

    val navController = rememberNavController()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("The Veggie App")
                        Spacer(Modifier.weight(1f))
                        Text("(${veggieMeals.size} Gerichte)", fontSize = 10.sp)
                    }
                },
                actions = {
                    IconButton(onClick = { veggieViewModel.getVeggieMeals() }) {
                        Icon(Icons.Default.Refresh, contentDescription = "Refresh Meals")
                    }
                }
            )
        },
        bottomBar = {
            // Ermittelt die aktuelle Route, um den richtigen Button hervorzuheben.
            val navBackStackEntry by navController.currentBackStackEntryAsState()
            val currentDestination = navBackStackEntry?.destination

            BottomNavigationBar(
                navItems = NavigationItem.entries,
                // Navigiert zur ausgewählten Route.
                onNavItemClick = { route ->
                    navController.navigate(route) {
                        // Verhindert, dass der Back-Stack wächst, wenn man zwischen den Haupt-Screens wechselt.
                        popUpTo(navController.graph.findStartDestination().id) {
                            saveState = true
                        }
                        launchSingleTop = true
                        restoreState = true
                    }
                },
                // Prüft, welcher Navigationspunkt gerade aktiv ist.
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
            composable(NavigationItem.VeggieList.route.toString()) {
                VeggieScreen(
                    viewModel = veggieViewModel,
                    navController = navController
                )
            }
            composable(NavigationItem.Favorites.route.toString()) {
                FavoritesScreen(
                    viewModel = favoriteViewModel,
                    navController = navController
                )
            }
        }
    }
}