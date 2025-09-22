package NAVEGACION

import VISTAS.Principal
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun NavManejador(){
    val navController: NavHostController = rememberNavController()

    NavHost(navController = navController, startDestination = "Home"){
        composable("Home"){
            Principal(navController)
        }

    }
}