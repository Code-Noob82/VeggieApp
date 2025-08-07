package de.syntax_institut.theveggieapp.ui.theme.favorites

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController


/**
 * Der Screen, der die als Favorit markierten Gerichte anzeigt.
 * Erhält seine Abhängigkeiten (ViewModel, NavController) von der aufrufenden
 * Composable-Funktion (z.B. AppNavigation).
 *
 * @param viewModel Das ViewModel, das die Logik und die Daten für diesen Screen bereitstellt.
 * @param navController Der NavController, um z.B. zurück zum Haupt-Screen zu navigieren.
 */
@Composable
fun FavoritesScreen(
    viewModel: FavoriteViewModel,
    navController: NavController // Auch wenn er nicht aktiv genutzt wird, muss er hier sein, damit der Aufruf passt.
) {
    // Holt sich den State der Favoriten vom ViewModel.
    val favoriteMeals by viewModel.allFavoriteMeals.collectAsState()

    Box(modifier = Modifier.fillMaxSize()) {
        // Die FavoriteMealsList zeigt die Gerichte an.
        // Die Lambda-Funktion wird aufgerufen, wenn ein Gericht gelöscht wird.
        FavoriteMealsList(
            favoriteMeals = favoriteMeals,
            deleteFavoriteMeal = { favoriteMeal ->
                viewModel.removeFavoriteMeal(favoriteMeal)
            }
        )
    }
}