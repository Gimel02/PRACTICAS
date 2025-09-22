package VISTAS

import COMPONENTES.ActionButton
import COMPONENTES.MainButton
import COMPONENTES.Space
import COMPONENTES.TextView
import COMPONENTES.TitleBar
import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun Principal(navController: NavController){
    Scaffold (
        topBar = {
            CenterAlignedTopAppBar(
                title = { TitleBar("") },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = Color.Black))
        },
        floatingActionButton = {
            ActionButton()
        }
    ){
        ContentHomeView(navController)
    }
}

@Composable
fun ContentHomeView(navController: NavController){
    val id=1
    Column (
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        TextView(texto = "JUEGOS OLIMPICOS")
        TextView(texto = "PARIS 2024")
        Space(espacio = 20)
       /* MainButton("Detail view", backColor = Color.Red, color = Color.White)
        {
            navController.navigate("Detail/${id}") //aqui el signo de pesos es como un cast del int al string del detail
        }
        MainButton("Vista3", backColor = Color.Magenta, color = Color.White)
        {
            navController.navigate("Detail/${id}")
        }*/
    }
}

