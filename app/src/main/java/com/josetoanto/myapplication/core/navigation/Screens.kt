package com.josetoanto.myapplication.core.navigation

sealed class Screens(val route: String) {
    // Auth
    object Login : Screens("login")
    object Register : Screens("register")

    // Parfums
    object ParfumsList : Screens("parfums_list")
    object ParfumDetail : Screens("parfum_detail/{parfumId}") {
        fun createRoute(parfumId: Int) = "parfum_detail/$parfumId"
    }
    object ParfumCreate : Screens("parfum_create")
    object ParfumEdit : Screens("parfum_edit/{parfumId}") {
        fun createRoute(parfumId: Int) = "parfum_edit/$parfumId"
    }
}
