package NAVEGACION

import VISTAS.ATLETISMO
import VISTAS.CICLISMO
import VISTAS.Deportes
import VISTAS.ESGRIMA
import VISTAS.Informacion
import VISTAS.Menu
import VISTAS.NATACION
import VISTAS.Principal
import VISTAS.REMO
import android.icu.text.IDNA
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

@Composable
fun NavManejador(){
    val navController: NavHostController = rememberNavController()

    NavHost(navController = navController, startDestination = "Principal"){
        composable("Principal"){
            Principal(navController)
        }
        composable ("Menu") {
            Menu(navController)
        }
        composable  ("Deportes"){
            Deportes(navController)
        }
        composable ("Informacion"){
            Informacion(navController)
        }
        composable ("ATLETISMO"){
            ATLETISMO(navController)
        }
        composable("CICLISMO"){
            CICLISMO(navController)
        }
        composable("ESGRIMA"){
            ESGRIMA(navController)
        }
        composable("NATACION"){
            NATACION(navController)
        }
        composable ("REMO"){
            REMO(navController)
        }

    }
}