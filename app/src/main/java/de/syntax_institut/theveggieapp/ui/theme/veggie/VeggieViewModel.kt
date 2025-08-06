package de.syntax_institut.theveggieapp.ui.theme.veggie

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import de.syntax_institut.theveggieapp.data.FavoriteMealsRepository
import de.syntax_institut.theveggieapp.model.FavoriteMeal
import de.syntax_institut.theveggieapp.data.local.FavoritesDatabase
import de.syntax_institut.theveggieapp.data.repository.VeggieMealsRepository
import de.syntax_institut.theveggieapp.model.VeggieMeal
import de.syntax_institut.theveggieapp.remote.VeggieMealAPI
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class VeggieViewModel(application: Application) : AndroidViewModel(application) {

    // Repository für den Zugriff auf die Netzwerk-API-Daten.
    private val veggieMealsRepository: VeggieMealsRepository

    // Repository für den Zugriff auf die lokale Favoriten-Datenbank.
    private val favoriteMealsRepository: FavoriteMealsRepository

    // StateFlow, um die Liste der vegetarischen Gerichte für die UI bereitzustellen.
    private val _veggieMealsState = MutableStateFlow<List<VeggieMeal>>(emptyList())
    val veggieMealsState: StateFlow<List<VeggieMeal>> = _veggieMealsState.asStateFlow()

    init {
        // Initialisierung beider Repositories.
        // Das ViewModel dient als zentrale Stelle, die die Datenquellen verwaltet.
        val apiService = VeggieMealAPI.retrofitService
        veggieMealsRepository = VeggieMealsRepository(apiService)

        val dao = FavoritesDatabase.getDatabase(application).dao()
        favoriteMealsRepository = FavoriteMealsRepository(dao)

        // Lädt die Gerichte direkt beim Start des ViewModels.
        getVeggieMeals()
    }

    /**
     * Ruft die vegetarischen Gerichte über das VeggieMealsRepository ab
     * und aktualisiert den StateFlow.
     */
    fun getVeggieMeals() {
        viewModelScope.launch {
            try {
                // Delegiert den API-Aufruf an das Repository.
                val meals = veggieMealsRepository.getVeggieMeals()
                _veggieMealsState.value = meals.shuffled()
            } catch (e: Exception) {
                Log.e("VEGGIE_VIEW_MODEL", "Error getting veggie meals", e)
            }
        }
    }

    /**
     * Markiert ein Gericht als Favorit. Das VeggieMeal wird in ein
     * FavoriteMeal umgewandelt und über das FavoriteMealsRepository gespeichert.
     *
     * @param veggieMeal Das Gericht, das als Favorit markiert werden soll.
     */
    fun markVeggieMealAsFavorite(veggieMeal: VeggieMeal) {
        viewModelScope.launch {
            try {
                val favoriteMeal = convertVeggieMealToFavoriteMeal(veggieMeal)
                // Delegiert das Speichern an das Repository.
                favoriteMealsRepository.addFavorite(favoriteMeal)
            } catch (e: Exception) {
                Log.e("VEGGIE_VIEW_MODEL", "Error inserting favorite meal", e)
            }
        }
    }

    /**
     * Eine private Hilfsfunktion, um ein VeggieMeal-Objekt von der API
     * in ein FavoriteMeal-Objekt für die Datenbank umzuwandeln.
     */
    private fun convertVeggieMealToFavoriteMeal(veggieMeal: VeggieMeal): FavoriteMeal {
        return FavoriteMeal(
            mealName = veggieMeal.strMeal,
            mealImageURL = veggieMeal.strMealThumb
        )
    }
}