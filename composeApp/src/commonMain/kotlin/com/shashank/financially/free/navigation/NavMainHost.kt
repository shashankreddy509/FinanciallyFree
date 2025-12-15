package com.shashank.financially.free.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import com.shashank.financially.free.screens.Dashboard
import com.shashank.financially.free.screens.HomeScreen
import com.shashank.financially.free.screens.ProfileScreen
import com.shashank.financially.free.screens.SettingScreen
import kotlinx.serialization.Serializable

@Serializable
object Home

@Serializable
object Profile

@Serializable
object Setting

@Composable
fun NavHostMain(
    navController: NavHostController,
) {
    NavHost(
        navController,startDestination = Home
    ) {
        composable<Home> {
            HomeScreen()
        }
        composable<Profile> {
            ProfileScreen()
        }
        composable<Setting> {
            SettingScreen()
        }
    }
}

enum class Destination(
    val route: String,
    val label: String,
    val contentDescription: String
) {
    Home("Home", "Dashboard", "Dashboard"),
    Profile("Profile", "Investment", "Investment"),
    Setting("Setting", "Setting", "Setting")
}