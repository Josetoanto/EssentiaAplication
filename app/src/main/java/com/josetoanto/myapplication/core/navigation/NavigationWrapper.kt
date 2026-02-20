package com.josetoanto.myapplication.core.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.josetoanto.myapplication.core.di.AppContainer
import com.josetoanto.myapplication.features.auth.navigation.authNavGraph
import com.josetoanto.myapplication.features.Parfums.navigation.parfumsNavGraph

@Composable
fun NavigationWrapper(appContainer: AppContainer) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "auth_graph"
    ) {
        authNavGraph(navController, appContainer)
        parfumsNavGraph(navController, appContainer)
    }
}
