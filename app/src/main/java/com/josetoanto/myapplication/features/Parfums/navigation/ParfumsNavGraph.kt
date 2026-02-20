package com.josetoanto.myapplication.features.Parfums.navigation

import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.josetoanto.myapplication.core.di.AppContainer
import com.josetoanto.myapplication.core.navigation.Screens
import com.josetoanto.myapplication.features.Parfums.presentation.screens.ParfumsScreen
import kotlinx.coroutines.runBlocking

fun NavGraphBuilder.parfumsNavGraph(navController: NavController, appContainer: AppContainer) {
    navigation(startDestination = Screens.ParfumsList.route, route = "parfums_graph") {
        composable(Screens.ParfumsList.route) {
            var token by remember { mutableStateOf("") }

            LaunchedEffect(Unit) {
                token = appContainer.tokenDataStore.getToken() ?: ""
            }

            if (token.isNotEmpty()) {
                ParfumsScreen(
                    appContainer = appContainer,
                    token = token,
                    onLogout = {
                        navController.navigate("auth_graph") {
                            popUpTo("parfums_graph") { inclusive = true }
                        }
                    }
                )
            }
        }
    }
}
