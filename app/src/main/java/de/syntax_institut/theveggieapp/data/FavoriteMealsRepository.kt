package de.syntax_institut.theveggieapp.data

import de.syntax_institut.theveggieapp.data.local.FavoritesDao
import de.syntax_institut.theveggieapp.model.FavoriteMeal
import kotlinx.coroutines.flow.Flow

/**
 * Repository, das die Datenoperationen für favorisierte Mahlzeiten verwaltet.
 * Es agiert als einzige Wahrheitsquelle (Single Source of Truth) für die Favoritendaten,
 * indem es die Interaktionen mit der Room-Datenbank (über FavoritesDao) kapselt.
 *
 * @param favoritesDao Das Data Access Object für die Favoriten-Tabelle.
 */
class FavoriteMealsRepository(private val favoritesDao: FavoritesDao) {

    /**
     * Ein Flow, der die Liste aller favorisierten Mahlzeiten aus der Datenbank bereitstellt.
     * Dieser Flow wird automatisch aktualisiert, sobald sich Daten in der Tabelle ändern.
     */
    val allFavoriteMeals: Flow<List<FavoriteMeal>> = favoritesDao.getAllVeggieMeals()

    /**
     * Fügt eine Mahlzeit zu den Favoriten hinzu.
     * Dies ist eine suspend-Funktion, da sie auf der Datenbank ausgeführt wird.
     *
     * @param meal Das [FavoriteMeal]-Objekt, das eingefügt werden soll.
     */
    suspend fun addFavorite(meal: FavoriteMeal) {
        favoritesDao.insertFavoriteMeal(meal)
    }

    /**
     * Entfernt eine Mahlzeit aus den Favoriten.
     * Dies ist eine suspend-Funktion für Datenbankoperationen.
     *
     * @param meal Das [FavoriteMeal]-Objekt, das gelöscht werden soll.
     */
    suspend fun removeFavorite(meal: FavoriteMeal) {
        favoritesDao.deleteMeal(meal)
    }
}