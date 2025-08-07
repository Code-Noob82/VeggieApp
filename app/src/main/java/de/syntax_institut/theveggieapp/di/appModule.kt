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
import org.koin.dsl.module

/**
 * Das Haupt-Koin-Modul der App.
 * Hier werden alle Abhängigkeiten deklariert, die Koin
 * verwalten und bei Bedarf bereitstellen soll.
 */
val appModule = module {

    // Stellt die Room-Datenbank als Singleton zur Verfügung.
    // `androidContext()` liefert den benötigten Kontext.
    single {
        Room.databaseBuilder(
            androidContext(),
            FavoritesDatabase::class.java,
            "favorite_meals" // Wichtig: Der Name muss mit der Definition in der DB-Klasse übereinstimmen
        ).build()
    }

    // Stellt das DAO als Singleton zur Verfügung.
    // `get()` holt sich automatisch die bereits definierte Datenbank-Instanz.
    single {
        get<FavoritesDatabase>().dao()
    }

    // Stellt den Retrofit-Service als Singleton zur Verfügung.
    single {
        VeggieMealAPI.retrofitService
    }

    // Stellt das VeggieMealsRepository zur Verfügung.
    // Koin weiß, dass es den API-Service (get()) hier einfügen muss.
    single<VeggieMealsRepositoryInterface> {
        VeggieMealsRepository(get())
    }

    // Stellt das FavoriteMealsRepository zur Verfügung.
    // Koin fügt hier automatisch das DAO (get()) ein.
    single<FavoriteMealsRepositoryInterface> {
        FavoriteMealsRepository(get())
    }

    // Stellt das VeggieViewModel zur Verfügung.
    // Koin fügt hier beide benötigten Repositories ein.
    viewModel {
        VeggieViewModel(get(), get())
    }

    // Stellt das FavoriteViewModel zur Verfügung.
    // Koin fügt hier das FavoriteMealsRepository ein.
    viewModel {
        FavoriteViewModel(get())
    }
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