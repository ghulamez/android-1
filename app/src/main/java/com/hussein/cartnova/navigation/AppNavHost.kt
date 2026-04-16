package com.hussein.cartnova.navigation


import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.hussein.cartnova.ui.screens.about.AboutScreen
import com.hussein.cartnova.ui.screens.auth.LoginScreen
import com.hussein.cartnova.ui.screens.auth.Registrationscreen
import com.hussein.cartnova.ui.screens.contacts.Contactscreen
import com.hussein.cartnova.ui.screens.home.Homescreen
import com.hussein.cartnova.ui.screens.intent.intentscreen
import com.hussein.cartnova.ui.screens.onboarding.Onboardingscree1
import com.hussein.cartnova.ui.screens.payment.PaymentScreen

@Composable
fun AppNavHost(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
    startDestination: String = Route_ONBOARDINGSCREE1
) {

    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier
    ) {
        composable(Route_HOMESCREEN) {
            Homescreen(navController)
        }


        composable(Route_ABOUT) {
            AboutScreen(navController)
        }

        composable(Route_REGISTRATION) {
            Registrationscreen(navController)
        }

        composable(Route_LOGIN) {
            LoginScreen(navController)
        }

        composable(Route_CONTACT) {
            Contactscreen(navController)
        }

        composable(Route_ONBOARDINGSCREE1) {
            Onboardingscree1(navController)
        }

        composable(Route_PAYMENTSCREEn) {
            PaymentScreen(navController)
        }

        composable(Route_INTENTSCREEN) {
            intentscreen(navController)
        }




    }
}