package com.biarapha.magicfolder

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController

class ComposeActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MagicFolderComposeApp() }
    }
}

private sealed class Screen(val route: String, val label: String, val iconRes: Int) {
    data object Collection : Screen("collection", "Coleção", R.mipmap.ic_launcher)
    data object Decks      : Screen("decks",      "Decks",   R.mipmap.ic_launcher)
    data object Editor     : Screen("editor",     "Editor",  R.mipmap.ic_launcher)
    data object Settings   : Screen("settings",   "Config",  R.mipmap.ic_launcher_round)
}

@Composable
private fun MagicFolderComposeApp() {
    val navController = rememberNavController()
    val items = listOf(Screen.Collection, Screen.Decks, Screen.Editor, Screen.Settings)

    Scaffold(
        bottomBar = {
            NavigationBar {
                val backStack by navController.currentBackStackEntryAsState()
                val currentRoute = backStack?.destination?.route
                items.forEach { screen ->
                    NavigationBarItem(
                        selected = currentRoute == screen.route,
                        onClick = {
                            navController.navigate(screen.route) {
                                popUpTo(navController.graph.startDestinationId) { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = {
                            Icon(
                                painter = painterResource(id = screen.iconRes),
                                contentDescription = screen.label
                            )
                        },
                        label = { Text(screen.label) }
                    )
                }
            }
        }
    ) { inner ->
        NavHost(
            navController = navController,
            startDestination = Screen.Collection.route,
            modifier = Modifier.then(Modifier) // espaço reservado; inner já cuida do padding
        ) {
            composable(Screen.Collection.route) { CenterText("Tela (Compose): Coleção") }
            composable(Screen.Decks.route)      { CenterText("Tela (Compose): Decks") }
            composable(Screen.Editor.route)     { CenterText("Tela (Compose): Editor") }
            composable(Screen.Settings.route)   { CenterText("Tela (Compose): Config") }
        }
    }
}

@Composable
private fun CenterText(text: String) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(text = text, style = MaterialTheme.typography.headlineSmall)
    }
}
