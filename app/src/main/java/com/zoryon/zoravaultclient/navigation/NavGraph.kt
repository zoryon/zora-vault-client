package com.zoryon.zoravaultclient.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.zoryon.auth.LoginScreen
import com.zoryon.home.HomeScreen
import com.zoryon.zoravaultclient.viewmodel.AppViewModel

@Composable
fun AppNavGraph(navController: NavHostController) {
    val viewModel: AppViewModel = hiltViewModel()
    val isLoggedIn = viewModel.isLoggedIn.collectAsState().value

    NavHost(
        navController = navController,
        startDestination = if (isLoggedIn) "home" else "login"
    ) {
        composable("login") {
            LoginScreen(
                onLoginSuccess = { navController.navigate("home") { popUpTo("login") { inclusive = true } } },
                onGoToRegister = { navController.navigate("register") }
            )
        }
        composable("register") {
            com.zoryon.auth.RegisterScreen(
                onRegisterSuccess = { navController.navigate("home") { popUpTo("register") { inclusive = true } } },
                onBackToLogin = { navController.popBackStack() }
            )
        }
        composable("home") {
            HomeScreen(
                onLogout = {
                    viewModel.logout()
                    navController.navigate("login") { popUpTo("home") { inclusive = true } }
                }
            )
        }
    }
}