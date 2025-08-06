package de.syntax_institut.theveggieapp.data.repository

import de.syntax_institut.theveggieapp.model.VeggieMeal
import de.syntax_institut.theveggieapp.remote.APIService

/**
 * Interface für das VeggieMealsRepository.
 * Definiert den öffentlichen Vertrag für den Abruf von vegetarischen Gerichten.
 */
interface VeggieMealsRepositoryInterface {
    suspend fun getVeggieMeals(): List<VeggieMeal>
}

/**
 * Konkrete Implementierung des Repository, das sich um die Interaktion
 * mit der Meal-API kümmert.
 *
 * @param apiService Der Dienst, der die tatsächlichen API-Aufrufe durchführt.
 */
class VeggieMealsRepository(
    private val apiService: APIService
) : VeggieMealsRepositoryInterface {

    /**
     * Ruft die vegetarischen Gerichte von der API ab.
     */
    override suspend fun getVeggieMeals(): List<VeggieMeal> {
        return apiService.getVeggieMeals().meals
    }
}