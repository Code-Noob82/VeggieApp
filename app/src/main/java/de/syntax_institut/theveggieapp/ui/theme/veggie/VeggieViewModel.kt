package de.syntax_institut.theveggieapp.ui.theme.veggie

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import de.syntax_institut.theveggieapp.data.FavoriteMealsRepositoryInterface
import de.syntax_institut.theveggieapp.data.repository.VeggieMealsRepositoryInterface
import de.syntax_institut.theveggieapp.di.MealSelector
import de.syntax_institut.theveggieapp.model.FavoriteMeal
import de.syntax_institut.theveggieapp.model.VeggieMeal
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class VeggieViewModel(
    private val veggieMealsRepository: VeggieMealsRepositoryInterface,
    private val favoriteMealsRepository: FavoriteMealsRepositoryInterface,
    private val mealSelector: MealSelector
) : ViewModel() {

    private val _veggieMealsState = MutableStateFlow<List<VeggieMeal>>(emptyList())
    val veggieMealsState: StateFlow<List<VeggieMeal>> = _veggieMealsState.asStateFlow()

    private val _mealOfTheDay = MutableStateFlow<VeggieMeal?>(null)
    val mealOfTheDay: StateFlow<VeggieMeal?> = _mealOfTheDay.asStateFlow()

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

    fun pickMealOfTheDay() {
        val meals = _veggieMealsState.value
        if (meals.isNotEmpty()) {
            _mealOfTheDay.value = mealSelector.selectMealOfTheDay(meals)
        }
    }

    fun clearMealOfTheDay() {
        _mealOfTheDay.value = null
    }

    private fun convertVeggieMealToFavoriteMeal(veggieMeal: VeggieMeal): FavoriteMeal {
        return FavoriteMeal(
            mealName = veggieMeal.strMeal,
            mealImageURL = veggieMeal.strMealThumb
        )
    }
}