package de.syntax_institut.theveggieapp.utils

/**
 * Kürzt einen Text, wenn er eine maximale Länge überschreitet,
 * und fügt am Ende "..." hinzu.
 *
 * @param text Der zu kürzende Text.
 * @param maxLength Die maximale erlaubte Länge des Textes (ohne "...").
 * @return Der gekürzte oder originale Text.
 */
fun truncateText(text: String, maxLength: Int = 20): String {
    // Prüft, ob der Text länger als die erlaubte Maximallänge ist.
    return if (text.length > maxLength) {
        // Kürzt den Text und hängt "..." an. .trim() entfernt mögliche Leerzeichen am Ende.
        text.substring(0, maxLength).trim() + "..."
    } else {
        // Gibt den Originaltext zurück, wenn er kurz genug ist.
        text
    }
}