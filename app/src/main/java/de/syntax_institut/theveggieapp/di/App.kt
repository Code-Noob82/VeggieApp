package de.syntax_institut.theveggieapp.di

import android.app.Application
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.GlobalContext.startKoin

/**
 * Die Haupt-Application-Klasse der App.
 * Sie ist verantwortlich für die Initialisierung von Koin beim Start der App.
 */
class App : Application() {

    override fun onCreate() {
        super.onCreate()

        // Initialisiert Koin
        startKoin {
            // Übergibt den Android-Kontext an Koin, damit dieser
            // für Abhängigkeiten wie Datenbanken oder SharedPreferences
            // verfügbar ist.
            androidContext(this@App)
            // Lädt die definierten Module. Hier werden alle Abhängigkeiten
            // der App deklariert.
            modules(appModule)
        }
    }
}