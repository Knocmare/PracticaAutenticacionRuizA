package ruiz.angel.practicaautenticacionruiza

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import ruiz.angel.practicaautenticacionruiza.presentation.initial.InitialScreen
import ruiz.angel.practicaautenticacionruiza.presentation.login.LoginScreen
import ruiz.angel.practicaautenticacionruiza.presentation.signup.SignUpScreen
import com.google.firebase.auth.FirebaseAuth
import ruiz.angel.practicaautenticacionruiza.presentation.home.HomeScreen

@Composable
fun NavigationWrapper(navHostController: NavHostController, auth: FirebaseAuth) {

    NavHost(navController = navHostController, startDestination = "home") {
        composable("initial") {
            InitialScreen(navigateToLogin = { navHostController.navigate("logIn") },
                navigateToSignUp = { navHostController.navigate("signUp") })
        }
        composable("logIn") {
            LoginScreen(auth){ navHostController.navigate("home") }
        }
        composable("signUp") {
            SignUpScreen(auth)
        }
        composable("home"){
            HomeScreen()
        }
    }
}