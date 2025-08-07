package de.syntax_institut.theveggieapp.navigation

import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

/**
 * Eine wiederverwendbare Composable für die Bottom Navigation Bar der App.
 *
 * @param navItems Die Liste der anzuzeigenden Navigationselemente.
 * @param onNavItemClick Eine Lambda-Funktion, die aufgerufen wird, wenn auf ein Element geklickt wird.
 * @param isNavItemActive Eine Lambda-Funktion, die prüft, ob ein Element aktiv ist.
 * @param favoritesCount Die Anzahl der Favoriten, die im Badge angezeigt werden soll.
 */
@Composable
fun BottomNavigationBar(
    navItems: List<NavigationItem>,
    onNavItemClick: (String) -> Unit,
    isNavItemActive: (String) -> Boolean,
    favoritesCount: Int
) {
    NavigationBar {
        navItems.forEach { item ->
            val isSelected = isNavItemActive(item.route)
            NavigationBarItem(
                selected = isSelected,
                onClick = { onNavItemClick(item.route) },
                label = { Text(item.title) },
                icon = {
                    BadgedBox(
                        badge = {
                            // Zeige das Badge nur für den Favoriten-Tab und nur, wenn es Favoriten gibt.
                            if (item == NavigationItem.Favorites && favoritesCount > 0) {
                                Badge { Text(text = favoritesCount.toString()) }
                            }
                        }
                    ) {
                        Icon(
                            imageVector = if (isSelected) item.selectedIcon else item.unselectedIcon,
                            contentDescription = item.title
                        )
                    }
                }
            )
        }
    }
}