package com.josetoanto.myapplication.features.auth.navigation

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.josetoanto.myapplication.core.di.AppContainer
import com.josetoanto.myapplication.core.navigation.Screens
import com.josetoanto.myapplication.features.auth.presentation.screens.LoginScreen.LoginScreen
import com.josetoanto.myapplication.features.auth.presentation.screens.RegisterScreen.RegisterScreen

fun NavGraphBuilder.authNavGraph(navController: NavController, appContainer: AppContainer) {
    navigation(startDestination = Screens.Login.route, route = "auth_graph") {
        composable(Screens.Login.route) {
            LoginScreen(
                appContainer = appContainer,
                onLoginSuccess = {
                    navController.navigate("parfums_graph") {
                        popUpTo("auth_graph") { inclusive = true }
                    }
                },
                onNavigateToRegister = {
                    navController.navigate(Screens.Register.route)
                }
            )
        }
        composable(Screens.Register.route) {
            RegisterScreen(
                appContainer = appContainer,
                onRegisterSuccess = {
                    navController.navigate(Screens.Login.route) {
                        popUpTo(Screens.Register.route) { inclusive = true }
                    }
                },
                onNavigateToLogin = {
                    navController.popBackStack()
                }
            )
        }
    }
}
