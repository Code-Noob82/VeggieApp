package de.syntax_institut.theveggieapp.ui.theme.veggie

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import de.syntax_institut.theveggieapp.data.FavoriteMealsRepository
import de.syntax_institut.theveggieapp.data.FavoriteMealsRepositoryInterface
import de.syntax_institut.theveggieapp.model.FavoriteMeal
import de.syntax_institut.theveggieapp.data.local.FavoritesDatabase
import de.syntax_institut.theveggieapp.data.repository.VeggieMealsRepository
import de.syntax_institut.theveggieapp.data.repository.VeggieMealsRepositoryInterface
import de.syntax_institut.theveggieapp.model.VeggieMeal
import de.syntax_institut.theveggieapp.remote.VeggieMealAPI
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class VeggieViewModel(application: Application) : AndroidViewModel(application) {

    // Beide Repositories werden als Interface-Typ deklariert.
    // Die konkreten Implementierungen werden instanziiert.
    private val veggieMealsRepository: VeggieMealsRepositoryInterface = VeggieMealsRepository(VeggieMealAPI.retrofitService)
    private val favoriteMealsRepository: FavoriteMealsRepositoryInterface =
        FavoriteMealsRepository(FavoritesDatabase.getDatabase(application).dao())

    private val _veggieMealsState = MutableStateFlow<List<VeggieMeal>>(emptyList())
    val veggieMealsState: StateFlow<List<VeggieMeal>> = _veggieMealsState.asStateFlow()

    init {

        getVeggieMeals()
    }

    fun getVeggieMeals() {
        viewModelScope.launch {
            try {
                _veggieMealsState.value = veggieMealsRepository.getVeggieMeals().shuffled()
            } catch (e: Exception) {
                Log.e("VEGGIE_VIEW_MODEL", "Error getting veggie meals", e)
            }
        }
    }

    fun markVeggieMealAsFavorite(veggieMeal: VeggieMeal) {
        viewModelScope.launch {
            try {
                val favoriteMeal = convertVeggieMealToFavoriteMeal(veggieMeal)
                favoriteMealsRepository.addFavorite(favoriteMeal)
            } catch (e: Exception) {
                Log.e("VEGGIE_VIEW_MODEL", "Error inserting favorite meal", e)
            }
        }
    }

    private fun convertVeggieMealToFavoriteMeal(veggieMeal: VeggieMeal): FavoriteMeal {
        return FavoriteMeal(
            mealName = veggieMeal.strMeal,
            mealImageURL = veggieMeal.strMealThumb
        )
    }
}