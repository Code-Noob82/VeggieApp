package de.syntax_institut.theveggieapp.data.repository

import de.syntax_institut.theveggieapp.model.VeggieMeal
import de.syntax_institut.theveggieapp.remote.APIService

/**
 * Repository, das sich um die Interaktion mit der Meal-API kümmert.
 *
 * @param apiService Der Dienst, der die tatsächlichen API-Aufrufe durchführt.
 */
class VeggieMealsRepository(private val apiService: APIService) {

    /**
     * Ruft die vegetarischen Gerichte von der API ab.
     * Führt den Netzwerkanruf aus und gibt die Liste der Mahlzeiten zurück.
     *
     * @return Eine Liste von [VeggieMeal] Objekten.
     * @throws Exception wenn der API-Aufruf fehlschlägt.
     */
    suspend fun getVeggieMeals(): List<VeggieMeal> {
        // Führt den API-Call aus und gibt die Liste der "meals" aus der Antwort zurück.
        // Wenn die Antwort oder die Liste null ist, wird eine leere Liste zurückgegeben.
        return apiService.getVeggieMeals().meals
    }
}