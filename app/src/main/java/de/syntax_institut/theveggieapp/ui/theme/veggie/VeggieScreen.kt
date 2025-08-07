package de.syntax_institut.theveggieapp.ui.theme.veggie

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController

/**
 * Der Haupt-Screen, der die Liste der vegetarischen Gerichte anzeigt.
 * Erhält seine Abhängigkeiten (ViewModel, NavController) von der aufrufenden
 * Composable-Funktion (z.B. AppNavigation).
 *
 * @param viewModel Das ViewModel, das die Logik und die Daten für diesen Screen bereitstellt.
 * @param navController Der NavController, der für die Navigation zu anderen Screens verwendet wird.
 */
@Composable
fun VeggieScreen(
    viewModel: VeggieViewModel,
    navController: NavController // Auch wenn er nicht aktiv genutzt wird, muss er hier sein, damit der Aufruf passt.
) {
    // Holt sich den State der Gerichte vom ViewModel.
    // collectAsState sorgt dafür, dass die UI bei Änderungen neu gezeichnet wird.
    val veggieMeals by viewModel.veggieMealsState.collectAsState()

    Box(modifier = Modifier.fillMaxSize()) {
        // Die VeggieMealsList zeigt die Gerichte an.
        // Die Lambda-Funktion wird aufgerufen, wenn ein Gericht favorisiert wird.
        VeggieMealsList(veggieMeals) { meal ->
            viewModel.markVeggieMealAsFavorite(meal)
        }
    }
}