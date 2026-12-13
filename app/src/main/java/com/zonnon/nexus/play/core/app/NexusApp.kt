package com.zonnon.nexus.play.core.app

import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.zonnon.nexus.play.core.app.components.NexusBottomBar
import com.zonnon.nexus.play.core.designsystem.components.NexusBackground
import com.zonnon.nexus.play.core.designsystem.theme.NexusTheme
import com.zonnon.nexus.play.core.feature.settings.domain.model.AccentColor
import com.zonnon.nexus.play.core.feature.settings.domain.model.ThemeMode

@Composable
fun NexusApp() {
    NexusTheme(
        themeMode = ThemeMode.DARK,
        accentColor = AccentColor.MAGENTA
    ) {
        val navController = rememberNavController()
        val backStackEntry by navController.currentBackStackEntryAsState()
        val currentRoute = backStackEntry?.destination?.route
        val showBottomBar = TopLevelDestination.routes.contains(currentRoute)

        NexusBackground {
            Scaffold(
                modifier = Modifier.fillMaxSize(),
                containerColor = Color.Transparent,
                contentWindowInsets = WindowInsets(0, 0, 0, 0),
                bottomBar = {
                    if (showBottomBar)
                        NexusBottomBar(
                            currentRoute = currentRoute,
                            onNavigate = { destination ->
                                navController.navigate(destination.route) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            }
                        )
                }
            ) { innerPadding ->
                NavHost(
                    navController = navController,
                    startDestination = Routes.DISCOVER,
                    modifier = Modifier.padding(innerPadding)
                ) {
                    composable(Routes.DISCOVER) { }
                    composable(Routes.SEARCH) { }
                    composable(Routes.LIBRARY) { }
                    composable(Routes.RELEASES) { }
                    composable(Routes.PROFILE) { }
                }
            }
        }
    }
}