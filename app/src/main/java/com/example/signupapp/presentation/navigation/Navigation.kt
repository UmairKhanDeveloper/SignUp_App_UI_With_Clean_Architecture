package com.example.signupapp.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.signupapp.presentation.ui.screens.login.Login
import com.example.signupapp.presentation.ui.screens.register.Register
import com.example.signupapp.presentation.ui.screens.signup.SignUp
import com.example.signupapp.presentation.ui.screens.verification.Verification
import com.example.signupapp.presentation.ui.screens.verified.Verified

@Composable
fun Navigation(navController: NavHostController) {
    NavHost(navController = navController, startDestination = Screens.SignUp.route) {
        composable(Screens.SignUp.route) {
            SignUp(navController)
        }

        composable(Screens.Login.route) {
            Login(navController)
        }

        composable(Screens.Register.route) {
            Register(navController)
        }
        composable(Screens.Verification.route) {
            Verification(navController)
        }

        composable(Screens.Verified.route) {
            Verified(navController)
        }
    }
}

sealed class Screens(val title: String, val route: String) {
    object SignUp : Screens("SignUp", "SignUp")
    object Login : Screens("Login", "Login")
    object Register : Screens("Register", "Register")
    object Verification : Screens("Verification", "Verification")
    object Verified : Screens("Verified", "Verified")

}