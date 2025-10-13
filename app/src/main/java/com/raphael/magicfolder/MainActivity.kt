package com.raphael.magicfolder

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import androidx.navigation.compose.rememberNavController
import com.raphael.magicfolder.ui.CardFormScreen
import com.raphael.magicfolder.ui.CardListScreen
import com.raphael.magicfolder.ui.WishlistScreen
import com.raphael.magicfolder.vm.CardViewModel
import androidx.compose.foundation.layout.padding


class MainActivity : ComponentActivity() {

    @Composable
    fun AppBottomBar(onList: () -> Unit, onWishlist: () -> Unit, onForm: () -> Unit) {
        NavigationBar {
            NavigationBarItem(selected = false, onClick = onList, label = { Text("Coleção") }, icon = {})
            NavigationBarItem(selected = false, onClick = onWishlist, label = { Text("Wishlist") }, icon = {})
            NavigationBarItem(selected = false, onClick = onForm, label = { Text("Nova") }, icon = {})
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                val vm = remember { CardViewModel() }
                val nav = rememberNavController()

                LaunchedEffect(Unit) { vm.load() }

                Scaffold(
                    bottomBar = {
                        AppBottomBar(
                            onList = { nav.navigate("list") },
                            onWishlist = { nav.navigate("wishlist") },
                            onForm = { nav.navigate("form") }
                        )
                    }
                ) { pad ->
                    NavHost(
                        navController = nav,
                        startDestination = "list",
                        modifier = Modifier.padding(pad)
                    ) {
                        composable("list") {
                            CardListScreen(vm,
                                onAdd = { nav.navigate("form") },
                                onEdit = { id -> nav.navigate("form?id=" + id) }
                            )
                        }
                        composable(
                            route = "form?id={id}",
                            arguments = listOf(navArgument("id") {
                                type = NavType.StringType; nullable = true; defaultValue = null
                            })
                        ) { backStackEntry ->
                            val id = backStackEntry.arguments?.getString("id")
                            CardFormScreen(vm, cardId = id) { nav.popBackStack() }
                        }
                        composable("form") {
                            CardFormScreen(vm, cardId = null) { nav.popBackStack() }
                        }
                        composable("wishlist") {
                            WishlistScreen(vm,
                                onBack = { nav.navigate("list") },
                                onEdit = { id -> nav.navigate("form?id=" + id) }
                            )
                        }
                    }
                }
            }
        }
    }
}
