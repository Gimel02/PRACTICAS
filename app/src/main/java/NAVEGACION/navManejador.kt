package NAVEGACION

import VISTAS.ARQUERIA
import VISTAS.ATLETISMO
import VISTAS.BOXEO
import VISTAS.CICLISMO
import VISTAS.CLAVADOS
import VISTAS.Deportes
import VISTAS.ESGRIMA
import VISTAS.GIMNASIA
import VISTAS.HOCKEY
import VISTAS.Informacion
import VISTAS.JUDO
import VISTAS.KARATE
import VISTAS.Menu
import VISTAS.NATACION
import VISTAS.PATINAJE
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
        composable("GIMNASIA"){
            GIMNASIA(navController)
        }
        composable("HOCKEY"){
            HOCKEY(navController)
        }
        composable("KARATE"){
            KARATE(navController)
        }
        composable("JUDO"){
            JUDO(navController)
        }
        composable("PATINAJE"){
            PATINAJE(navController)
        }
        composable("CLAVADOS"){
            CLAVADOS(navController)
        }
        composable("BOXEO"){
            BOXEO(navController)
        }
        composable("ARQUERIA"){
            ARQUERIA(navController)
        }
    }
}