package com.dg.dragonball_kmp.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import kotlinx.serialization.Serializable

@Serializable
data class DetailScreen(val imgSrc: String)

@Serializable
object HomeScreen

@Composable
fun NavHostApp() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = HomeScreen) {
//        composable<HomeScreen> {
//            HomeScreen(navController)
//        }
    }

}
