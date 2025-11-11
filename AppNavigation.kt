package com.example.pinkc2.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.pinkc2.screens.AddPeriodScreen
import com.example.pinkc2.screens.DashboardScreen
import com.example.pinkc2.screens.DonationScreen
import com.example.pinkc2.screens.LoginScreen
import com.example.pinkc2.screens.PadsRecommendationScreen
import com.example.pinkc2.screens.PeriodChartScreen
import com.example.pinkc2.screens.RegisterScreen
import com.example.pinkc2.screens.TipsScreen
import com.example.pinkc2.screens.SplashScreen
import com.example.pinkc2.viewmodel.AuthViewModel
import com.example.pinkc2.viewmodel.PeriodViewModel

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Login : Screen("login")
    object Register : Screen("register")
    object Dashboard : Screen("dashboard")
    object AddPeriod : Screen("add_period")
    object PadsRecommendation : Screen("pads_recommendation")
    object Tips : Screen("tips")
    object Donation : Screen("donation")
    object PeriodCharts : Screen("period_charts") // ADD THIS NEW SCREEN
}

@Composable
fun AppNavigation(
    authViewModel: AuthViewModel,
    periodViewModel: PeriodViewModel
) {
    val navController = rememberNavController()
    val currentUser by authViewModel.currentUser.collectAsState()

    NavHost(
        navController = navController,
        startDestination = Screen.Splash.route
    ) {
        composable(Screen.Splash.route) {
            SplashScreen {
                if (currentUser != null) {
                    navController.navigate(Screen.Dashboard.route) {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                    }
                } else {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                    }
                }
            }
        }

        composable(Screen.Login.route) {
            LoginScreen(
                authViewModel = authViewModel,
                onLoginSuccess = {
                    navController.navigate(Screen.Dashboard.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                },
                onNavigateToRegister = {
                    navController.navigate(Screen.Register.route)
                }
            )
        }

        composable(Screen.Register.route) {
            RegisterScreen(
                authViewModel = authViewModel,
                onRegisterSuccess = {
                    // Handled in the screen itself
                },
                onNavigateToLogin = {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(Screen.Register.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.Dashboard.route) {
            LaunchedEffect(currentUser?.id) {
                // No need to load records manually - SimpleDataManager handles it automatically
            }

            DashboardScreen(
                currentUser = currentUser,
                periodViewModel = periodViewModel,
                onAddPeriod = {
                    navController.navigate(Screen.AddPeriod.route)
                },
                onNavigateToTips = {
                    navController.navigate(Screen.Tips.route)
                },
                onNavigateToPads = {
                    navController.navigate(Screen.PadsRecommendation.route)
                },
                onNavigateToDonation = {
                    navController.navigate(Screen.Donation.route)
                },
                onNavigateToCharts = { // ADD THIS PARAMETER
                    navController.navigate(Screen.PeriodCharts.route)
                },
                onLogout = {
                    authViewModel.logout()
                    navController.navigate(Screen.Login.route) {
                        popUpTo(Screen.Dashboard.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.AddPeriod.route) {
            AddPeriodScreen(
                currentUser = currentUser,
                periodViewModel = periodViewModel,
                onBack = {
                    navController.popBackStack()
                },
                onSuccess = {
                    navController.popBackStack()
                }
            )
        }

        composable(Screen.PadsRecommendation.route) {
            PadsRecommendationScreen(
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        composable(Screen.Tips.route) {
            TipsScreen(
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        composable(Screen.Donation.route) {
            DonationScreen(
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        // ADD THIS NEW COMPOSABLE FOR CHARTS SCREEN
        composable(Screen.PeriodCharts.route) {
            PeriodChartScreen(
                onBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}