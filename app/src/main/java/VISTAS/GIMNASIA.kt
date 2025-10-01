package VISTAS

import COMPONENTES.ActionButton
import COMPONENTES.ImagenesDeporte1
import COMPONENTES.MainIconButton
import COMPONENTES.TextoCategoria
import COMPONENTES.TextoDeportes
import COMPONENTES.TitleBar
import android.annotation.SuppressLint
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.practicas.R
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun GIMNASIA(navController: NavController) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { TitleBar("GIMNASIA") },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = Color.Black
                ),
                navigationIcon= {
                    MainIconButton(icon = Icons.Default.ArrowBack) {
                        navController.navigate("Deportes")
                    }
                }
            )
        },
        floatingActionButton = {
            ActionButton {
                navController.navigate("Principal")
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color(0xFFFF77A9),
                            Color(0xFF7C4DFF)
                        )
                    )
                )
                .padding(innerPadding)
        ) {
            ContenidoGIMNASIA(navController)
        }
    }
}

@Composable
fun ContenidoGIMNASIA(navController: NavController) {  //, id: Int
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 0.dp, start = 5.dp, bottom = 10.dp, end = 10.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        item{
            LaunchedEffect(key1 = true) {
                delay(8000)
            }
            Image(
                painter = painterResource(R.drawable.gimnasia),
                contentDescription = "AROS",
                modifier = Modifier
                    .width(500.dp)
                    .height(500.dp)
            )
            TextoDeportes("Los gimnastas artísticos se enfrentan al reto de perfeccionar sus habilidades con diferentes equipamientos, como la viga y el suelo.")
            Image(
                painter = painterResource(R.drawable.barra),
                contentDescription = "AROS",
                modifier = Modifier
                    .width(400.dp)
                    .height(50.dp)
            )
        }
        item {
            TextoCategoria("SALTO DE POTRO FEMENINO")
            LazyRow(horizontalArrangement = Arrangement.spacedBy(16.dp),
            ){
                item{
                    ImagenesDeporte1(painter = painterResource(R.drawable.o37), descripcion = "Atletismo")
                }
                item{
                    ImagenesDeporte1(painter = painterResource(R.drawable.p37), descripcion = "Atletismo")
                }
                item{
                    ImagenesDeporte1(painter = painterResource(R.drawable.b37), descripcion = "Atletismo")
                }
            }
        }
        item {
            TextoCategoria("SALTO DE POTRO MASCULINO")
            LazyRow(horizontalArrangement = Arrangement.spacedBy(16.dp),
            ){
                item{
                    ImagenesDeporte1(painter = painterResource(R.drawable.o38), descripcion = "Atletismo")
                }
                item{
                    ImagenesDeporte1(painter = painterResource(R.drawable.p38), descripcion = "Atletismo")
                }
                item{
                    ImagenesDeporte1(painter = painterResource(R.drawable.b38), descripcion = "Atletismo")
                }
            }
        }
        item {
            TextoCategoria("SUELO FEMENINO")
            LazyRow(horizontalArrangement = Arrangement.spacedBy(16.dp),
            ){
                item{
                    ImagenesDeporte1(painter = painterResource(R.drawable.o39), descripcion = "Atletismo")
                }
                item{
                    ImagenesDeporte1(painter = painterResource(R.drawable.p39), descripcion = "Atletismo")
                }
                item{
                    ImagenesDeporte1(painter = painterResource(R.drawable.b39), descripcion = "Atletismo")
                }
            }
        }
        item {
            TextoCategoria("SUELO MASCULINO")
            LazyRow(horizontalArrangement = Arrangement.spacedBy(16.dp),
            ){
                item{
                    ImagenesDeporte1(painter = painterResource(R.drawable.o40), descripcion = "Atletismo")
                }
                item{
                    ImagenesDeporte1(painter = painterResource(R.drawable.p40), descripcion = "Atletismo")
                }
                item{
                    ImagenesDeporte1(painter = painterResource(R.drawable.b40), descripcion = "Atletismo")
                }
            }
        }

    }
}