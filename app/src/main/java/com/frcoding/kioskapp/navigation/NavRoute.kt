package com.frcoding.kioskapp.navigation

sealed class NavRoute(val route: String) {
    object Menu: NavRoute("menu")
}