package de.syntax_institut.theveggieapp.ui.theme.favorites

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import de.syntax_institut.theveggieapp.data.FavoriteMealsRepository
import de.syntax_institut.theveggieapp.data.FavoriteMealsRepositoryInterface
import de.syntax_institut.theveggieapp.model.FavoriteMeal
import de.syntax_institut.theveggieapp.data.local.FavoritesDatabase
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class FavoriteViewModel(application: Application) : AndroidViewModel(application) {

    // Die Variable ist vom Typ des Interfaces, die Instanz ist die konkrete Klasse.
    private val repository: FavoriteMealsRepositoryInterface

    init {
        val dao = FavoritesDatabase.getDatabase(application).dao()
        // Hier wird das konkrete Objekt zugewiesen.
        repository = FavoriteMealsRepository(dao)
    }

    val allFavoriteMeals: StateFlow<List<FavoriteMeal>> = repository.allFavoriteMeals.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000L),
        initialValue = emptyList()
    )

    fun removeFavoriteMeal(favoriteMeal: FavoriteMeal) {
        viewModelScope.launch {
            try {
                repository.removeFavorite(favoriteMeal)
            } catch (e: Exception) {
                Log.e("FAVORITE_VIEW_MODEL", "Error while deleting favorite meal", e)
            }
        }
    }
}