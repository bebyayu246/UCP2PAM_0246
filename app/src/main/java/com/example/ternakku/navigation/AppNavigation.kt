
package com.example.ternakku.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.ternakku.data.local.TokenManager
import com.example.ternakku.ui.screen.dashboard.DashboardScreen
import com.example.ternakku.ui.screen.katalog.KatalogScreen
import com.example.ternakku.ui.screen.login.LoginScreen

object TernakKURoute {
    const val LOGIN = "login"
    const val DASHBOARD = "dashboard"
    const val KATALOG = "katalog"
}

@Composable
fun AppNavigation(
    tokenManager: TokenManager
) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = TernakKURoute.LOGIN
    ) {
        composable(TernakKURoute.LOGIN) {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate(TernakKURoute.DASHBOARD) {
                        popUpTo(TernakKURoute.LOGIN) {
                            inclusive = true
                        }
                        launchSingleTop = true
                    }
                }
            )
        }

        composable(TernakKURoute.DASHBOARD) {
            DashboardScreen(
                onOpenKatalog = {
                    navController.navigate(TernakKURoute.KATALOG)
                },
                onLogout = {
                    tokenManager.clearToken()

                    navController.navigate(TernakKURoute.LOGIN) {
                        popUpTo(TernakKURoute.DASHBOARD) {
                            inclusive = true
                        }
                        launchSingleTop = true
                    }
                }
            )
        }

        composable(TernakKURoute.KATALOG) {
            KatalogScreen(
                onBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}
