package de.syntax_institut.theveggieapp.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Fastfood
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.outlined.Fastfood
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector

/**
 * Definiert die Navigationsziele für die Bottom Navigation Bar.
 *
 * @param title Der angezeigte Name des Ziels.
 * @param route Die eindeutige Route für die Navigation.
 * @param selectedIcon Das Icon, das angezeigt wird, wenn das Element ausgewählt ist.
 * @param unselectedIcon Das Icon, das angezeigt wird, wenn das Element nicht ausgewählt ist.
 */
enum class NavigationItem(
    val title: String,
    val route: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
) {
    VeggieList(
        title = "Gerichte",
        route = "veggie_list",
        selectedIcon = Icons.Filled.Fastfood,
        unselectedIcon = Icons.Outlined.Fastfood
    ),
    Favorites(
        title = "Favoriten",
        route = "favorites",
        selectedIcon = Icons.Filled.Favorite,
        unselectedIcon = Icons.Outlined.FavoriteBorder
    )
}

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