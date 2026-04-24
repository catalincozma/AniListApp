package com.example.anilistapp.presentation.navigation

import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.anilistapp.presentation.R
import com.example.anilistapp.presentation.details.DetailsScreen
import com.example.anilistapp.presentation.home.HomeScreen

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Watchlist : Screen("watchlist")
    object Notifications : Screen("notifications")
    object Detail : Screen("detail/{mediaId}") {
        fun createRoute(mediaId: Int) = "detail/$mediaId"
    }
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val showBottomBar = currentRoute in listOf(
        Screen.Home.route,
        Screen.Watchlist.route,
        Screen.Notifications.route
    )

    Scaffold(
        contentWindowInsets = WindowInsets(0),
        bottomBar = {
            if (showBottomBar) {
                NavigationBar(
                    containerColor = Color.White,
                    tonalElevation = 0.dp
                ) {
                    NavigationBarItem(
                        selected = currentRoute == Screen.Home.route,
                        onClick = {
                            navController.navigate(Screen.Home.route) {
                                popUpTo(Screen.Home.route) { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = {
                            Image(
                                painter = painterResource(id = R.drawable.bookmark),
                                contentDescription = stringResource(R.string.cd_nav_home),
                            )
                        },

                    )
                    NavigationBarItem(
                        selected = currentRoute == Screen.Watchlist.route,
                        onClick = {
                        },
                        icon = {
                            Icon(
                                painter = painterResource(id = R.drawable.shape_2),
                                contentDescription = stringResource(R.string.cd_nav_watchlist),
                                modifier = Modifier.size(24.dp)
                            )
                        },

                    )
                    NavigationBarItem(
                        selected = currentRoute == Screen.Notifications.route,
                        onClick = {

                        },
                        icon = {
                            Icon(
                                painter = painterResource(id = R.drawable.ic_save),
                                contentDescription = stringResource(R.string.cd_notifications),
                                modifier = Modifier.size(24.dp)
                            )
                        },

                    )
                }
            }
        }
    ) { paddingValues ->
        NavHost(
            navController = navController,
            startDestination = Screen.Home.route,
            modifier = Modifier.padding(paddingValues)
        ) {
            composable(Screen.Home.route) {
                HomeScreen(
                    onMediaClick = { mediaId ->
                        navController.navigate(Screen.Detail.createRoute(mediaId))
                    }
                )
            }

            composable(
                route = Screen.Detail.route,
                arguments = listOf(
                    navArgument("mediaId") { type = NavType.IntType }
                ),
                enterTransition = { EnterTransition.None },
                exitTransition = { ExitTransition.None },
                popEnterTransition = { EnterTransition.None },
                popExitTransition = { ExitTransition.None }
            ) {
                DetailsScreen(
                    onBack = { navController.popBackStack() }
                )
            }
        }
    }
}