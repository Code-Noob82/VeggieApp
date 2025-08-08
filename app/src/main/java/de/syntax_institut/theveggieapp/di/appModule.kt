package de.syntax_institut.theveggieapp.di

import androidx.room.Room
import de.syntax_institut.theveggieapp.data.FavoriteMealsRepository
import de.syntax_institut.theveggieapp.data.FavoriteMealsRepositoryInterface
import de.syntax_institut.theveggieapp.data.local.FavoritesDatabase
import de.syntax_institut.theveggieapp.data.repository.VeggieMealsRepository
import de.syntax_institut.theveggieapp.data.repository.VeggieMealsRepositoryInterface
import de.syntax_institut.theveggieapp.remote.VeggieMealAPI
import de.syntax_institut.theveggieapp.ui.theme.favorites.FavoriteViewModel
import de.syntax_institut.theveggieapp.ui.theme.veggie.VeggieViewModel
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.dsl.viewModel
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

/**
 * Das Haupt-Koin-Modul der App.
 * Hier werden alle Abhängigkeiten deklariert, die Koin
 * verwalten und bei Bedarf bereitstellen soll.
 */
val appModule = module {

    // Singleton-Definitionen für Datenbank, DAO, API und Repositories
    single {
        Room.databaseBuilder(
            androidContext(),
            FavoritesDatabase::class.java,
            "favorite_meals" // Wichtig: Der Name muss mit der Definition in der DB-Klasse übereinstimmen
        ).build()
    }
    single { get<FavoritesDatabase>().dao() }
    single { VeggieMealAPI.retrofitService }

    // Repository-Definitionen
    // singleOf erstellt die Instanz, bind weist sie dem Interface zu.
    singleOf(::VeggieMealsRepository) bind VeggieMealsRepositoryInterface::class
    singleOf(::FavoriteMealsRepository) bind FavoriteMealsRepositoryInterface::class

    // NEU: Factory-Definition für den MealSelector
    // Erstellt bei jeder Anforderung eine neue Instanz.
    factory { MealSelector() }

    // ViewModel-Definitionen
    // Das VeggieViewModel erhält jetzt den MealSelector als zusätzliche Abhängigkeit.
    viewModel { VeggieViewModel(get(), get(), get()) }
    viewModel { FavoriteViewModel(get()) }
}


/**
 * Die Vorteile von Dependency Injection kurz und bündig:
 *
 * * **Bessere Testbarkeit:** Du kannst beim Testen ganz einfach "Fälschungen" (Mocks) an eine Klasse übergeben, anstatt echte Abhängigkeiten wie eine Datenbank oder eine API zu verwenden.
 *
 * * **Weniger Abhängigkeiten (Entkopplung):** Deine Klassen sind unabhängiger. Eine Klasse muss nicht wissen, *wie* ihre Werkzeuge (Abhängigkeiten) erstellt werden, sie bekommt sie einfach von außen. Das macht den Code flexibler.
 *
 * * **Einfachere Wartung:** Alle "Baupläne" für deine Objekte sind an einem zentralen Ort (z. B. im Koin-Modul). Das macht den Code übersichtlicher und leichter zu verwalten.
 *
 * * **Höhere Wiederverwendbarkeit:** Unabhängige Komponenten lassen sich leichter in anderen Teilen der App oder in anderen Projekten wiederverwenden.
 *
 */