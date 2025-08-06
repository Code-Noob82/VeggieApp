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
/**
 * Interface für das FavoriteMealsRepository.
 * Definiert den öffentlichen Vertrag, den das Repository erfüllen muss.
 */
interface FavoriteMealsRepositoryInterface {
    val allFavoriteMeals: Flow<List<FavoriteMeal>>
    suspend fun addFavorite(meal: FavoriteMeal)
    suspend fun removeFavorite(meal: FavoriteMeal)
}

/**
 * Konkrete Implementierung des Repository, das die Datenoperationen für
 * favorisierte Mahlzeiten verwaltet.
 *
 * @param favoritesDao Das Data Access Object für die Favoriten-Tabelle.
 */
class FavoriteMealsRepository(
    private val favoritesDao: FavoritesDao
) : FavoriteMealsRepositoryInterface {

    /**
     * Ein Flow, der die Liste aller favorisierten Mahlzeiten aus der Datenbank bereitstellt.
     */
    override val allFavoriteMeals: Flow<List<FavoriteMeal>> = favoritesDao.getAllVeggieMeals()

    /**
     * Fügt eine Mahlzeit zu den Favoriten hinzu.
     */
    override suspend fun addFavorite(meal: FavoriteMeal) {
        favoritesDao.insertFavoriteMeal(meal)
    }

    /**
     * Entfernt eine Mahlzeit aus den Favoriten.
     */
    override suspend fun removeFavorite(meal: FavoriteMeal) {
        favoritesDao.deleteMeal(meal)
    }
}