package de.syntax_institut.theveggieapp.di

import de.syntax_institut.theveggieapp.model.VeggieMeal

/**
 * Eine Helferklasse, die ein zufälliges Gericht aus einer Liste auswählt.
 * Diese Klasse wird mit 'factory' in Koin deklariert, sodass bei jeder
 * Anforderung eine neue, zustandslose Instanz erstellt wird.
 */
class MealSelector {
    /**
     * Wählt ein zufälliges Gericht aus der übergebenen Liste aus.
     * @param meals Die Liste der Gerichte, aus der ausgewählt werden soll.
     * @return Ein zufälliges [VeggieMeal] oder null, wenn die Liste leer ist.
     */
    fun selectMealOfTheDay(meals: List<VeggieMeal>): VeggieMeal? {
        return meals.randomOrNull()
    }
}