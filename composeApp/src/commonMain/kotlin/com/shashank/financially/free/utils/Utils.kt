package com.shashank.financially.free.utils

import androidx.compose.ui.graphics.vector.ImageVector
import com.shashank.financially.free.navigation.Screen

object Utils {


}

data class NavigationItem(
    val title: String,
    val icon: ImageVector,
    val route: String
)

//val navigationItems = listOf(
//    NavigationItem(
//        title = "Home",
//        icon = Icons.Default.Home,
//        route = Screen.Home.rout
//    ),
//    NavigationItem(
//        title = "Profile",
//        icon = Icons.Default.Person,
//        route = Screen.Profile.rout
//    ),
//    NavigationItem(
//        title = "Cart",
//        icon = Icons.Default.ShoppingCart,
//        route = Screen.Cart.rout
//    ),
//    NavigationItem(
//        title = "Setting",
//        icon = Icons.Default.Settings,
//        route = Screen.Setting.rout
//    )
//)