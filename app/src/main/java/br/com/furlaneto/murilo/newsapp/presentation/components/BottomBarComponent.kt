package br.com.furlaneto.murilo.newsapp.presentation.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import br.com.furlaneto.murilo.newsapp.routes.AppPages

sealed class BottomBarItem(
    val route: String,
    val title: String,
    val icon: ImageVector
) {
    object ForYou : BottomBarItem(AppPages.HomeScreen.route, "For You", Icons.Default.Home)
    object Explore : BottomBarItem(AppPages.ExploreScreen.route, "Explore", Icons.Default.Explore)
    object Saved : BottomBarItem(AppPages.SavedScreen.route, "Saved", Icons.Default.Favorite)
    object Settings : BottomBarItem(AppPages.SettingsScreen.route, "Settings", Icons.Default.Settings)
}

@Composable
fun BottomBarComponent(navController: NavHostController) {
    val screens = listOf(
        BottomBarItem.ForYou,
        BottomBarItem.Explore,
        BottomBarItem.Saved,
        BottomBarItem.Settings
    )
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination

    NavigationBar {
        screens.forEach { screen ->
            val isSelected = currentDestination?.hierarchy?.any { it.route == screen.route } == true
            
            NavigationBarItem(
                label = { Text(text = screen.title) },
                icon = { Icon(imageVector = screen.icon, contentDescription = null) },
                selected = isSelected,
                onClick = {
                    navController.navigate(screen.route) {
                        popUpTo(navController.graph.findStartDestination().id) {
                            saveState = true
                        }
                        launchSingleTop = true
                        restoreState = true
                    }
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = MaterialTheme.colorScheme.primary,
                    selectedTextColor = MaterialTheme.colorScheme.primary,
                    unselectedIconColor = MaterialTheme.colorScheme.outline,
                    unselectedTextColor = MaterialTheme.colorScheme.outline,
                    indicatorColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.1f)
                )
            )
        }
    }
}