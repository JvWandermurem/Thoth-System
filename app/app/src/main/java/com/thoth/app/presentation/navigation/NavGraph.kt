package com.thoth.app.presentation.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.Message
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.*
import com.thoth.app.presentation.auth.AuthViewModel
import com.thoth.app.presentation.auth.CadastroScreen
import com.thoth.app.presentation.auth.LoginScreen
import com.thoth.app.presentation.chat.ChatScreen
import com.thoth.app.presentation.graficos.GraficosScreen
import com.thoth.app.presentation.perfil.PerfilScreen

sealed class Screen(val route: String) {
    object Splash   : Screen("splash")
    object Login    : Screen("login")
    object Cadastro : Screen("cadastro")
    object Main     : Screen("main")
}

sealed class Tab(val route: String, val label: String, val icon: ImageVector) {
    object Chat     : Tab("chat",     "Chat",      Icons.Default.Message)
    object Graficos : Tab("graficos", "Gráficos",  Icons.Default.BarChart)
    object Perfil   : Tab("perfil",   "Perfil",    Icons.Default.Person)
}

private val tabs = listOf(Tab.Chat, Tab.Graficos, Tab.Perfil)

@Composable
fun ThothNavGraph() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = Screen.Splash.route) {

        composable(Screen.Splash.route) {
            SplashScreen(navController)
        }

        composable(Screen.Login.route) {
            LoginScreen(
                onLoginSuccess  = {
                    navController.navigate(Screen.Main.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                },
                onNavigateToCadastro = { navController.navigate(Screen.Cadastro.route) }
            )
        }

        composable(Screen.Cadastro.route) {
            CadastroScreen(
                onCadastroSuccess = {
                    navController.navigate(Screen.Main.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                },
                onNavigateToLogin = { navController.popBackStack() }
            )
        }

        composable(Screen.Main.route) {
            MainScreen(
                onLogout = {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(Screen.Main.route) { inclusive = true }
                    }
                }
            )
        }
    }
}

@Composable
private fun SplashScreen(navController: androidx.navigation.NavController) {
    val viewModel: AuthViewModel = hiltViewModel()
    val token by viewModel.tokenFlow.collectAsState(initial = null)

    LaunchedEffect(token) {
        when {
            token == null -> { /* aguardando DataStore */ }
            token!!.isEmpty() -> navController.navigate(Screen.Login.route) {
                popUpTo(Screen.Splash.route) { inclusive = true }
            }
            else -> navController.navigate(Screen.Main.route) {
                popUpTo(Screen.Splash.route) { inclusive = true }
            }
        }
    }

    androidx.compose.foundation.layout.Box(
        modifier = androidx.compose.ui.Modifier.fillMaxSize(),
        contentAlignment = androidx.compose.ui.Alignment.Center
    ) {
        Text("Thoth", style = MaterialTheme.typography.displayLarge)
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun MainScreen(onLogout: () -> Unit) {
    val tabNavController = rememberNavController()
    val navBackStackEntry by tabNavController.currentBackStackEntryAsState()
    val currentDest = navBackStackEntry?.destination

    Scaffold(
        bottomBar = {
            NavigationBar {
                tabs.forEach { tab ->
                    NavigationBarItem(
                        selected = currentDest?.hierarchy?.any { it.route == tab.route } == true,
                        onClick  = {
                            tabNavController.navigate(tab.route) {
                                popUpTo(tabNavController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState    = true
                            }
                        },
                        icon  = { Icon(tab.icon, contentDescription = tab.label) },
                        label = { Text(tab.label) }
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController  = tabNavController,
            startDestination = Tab.Chat.route,
            modifier       = Modifier.padding(innerPadding)
        ) {
            composable(Tab.Chat.route)     { ChatScreen() }
            composable(Tab.Graficos.route) { GraficosScreen() }
            composable(Tab.Perfil.route)   { PerfilScreen(onLogout = onLogout) }
        }
    }
}
