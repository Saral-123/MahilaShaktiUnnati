package com.example.MahilaShaktiUnnati.screens
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.MahilaShaktiUnnati.screens.MemberListScreen
import com.example.MahilaShaktiUnnati.screens.LoanScreen
import com.example.MahilaShaktiUnnati.screens.LoanListScreen
import com.example.MahilaShaktiUnnati.screens.LoginScreen

@Composable
fun AppNavigation() {

    val navController: NavHostController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "login"
    ) {

        composable("login") {
            LoginScreen(navController)
        }

        composable("dashboard") {
            DashboardScreen(navController)
        }

        composable("add_member") {
            AddMemberScreen()
        }

        composable("savings") {
            SavingsScreen()
        }

        composable("loan") {
            LoanScreen()
        }
        composable("loan_list") {
            LoanListScreen()
        }
        composable("reports") {
            ReportsScreen()
        }
        composable("member_list") {
            MemberListScreen()
        }
    }
}