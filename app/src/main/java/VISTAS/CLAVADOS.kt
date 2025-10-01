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
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.practicas.R
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun CLAVADOS(navController: NavController) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { TitleBar("CLAVADOS") },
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
                            Color(0xFF4FC3F7),
                            Color(0xFF26C6DA)
                        )
                    )
                )
                .padding(innerPadding)
        ) {
            ContenidoCLAVADOS(navController)
        }
    }
}

@Composable
fun ContenidoCLAVADOS(navController: NavController) {  //, id: Int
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
                painter = painterResource(R.drawable.salto),
                contentDescription = "AROS",
                modifier = Modifier
                    .width(500.dp)
                    .height(500.dp)
            )
            TextoDeportes("Los saltos son un deporte en el que los atletas saltan o caen al agua desde una plataforma o trampolín mientras realizan rutinas acrobáticas.")
            Image(
                painter = painterResource(R.drawable.barra),
                contentDescription = "AROS",
                modifier = Modifier
                    .width(400.dp)
                    .height(50.dp)
            )
        }
        item {
            TextoCategoria("TRAMPOLIN 3M MASCULINO")
            LazyRow(horizontalArrangement = Arrangement.spacedBy(16.dp),
            ){
                item{
                    ImagenesDeporte1(painter = painterResource(R.drawable.o34), descripcion = "Atletismo")
                }
                item{
                    ImagenesDeporte1(painter = painterResource(R.drawable.p34), descripcion = "Atletismo")
                }
                item{
                    ImagenesDeporte1(painter = painterResource(R.drawable.b34), descripcion = "Atletismo")
                }
            }
        }
        item {
            TextoCategoria("TRAMPOLIN SINCRONIZADO 3M MASCULINO")
            LazyRow(horizontalArrangement = Arrangement.spacedBy(16.dp),
            ){
                item{
                    ImagenesDeporte1(painter = painterResource(R.drawable.o35), descripcion = "Atletismo")
                }
                item{
                    ImagenesDeporte1(painter = painterResource(R.drawable.p35), descripcion = "Atletismo")
                }
                item{
                    ImagenesDeporte1(painter = painterResource(R.drawable.b35), descripcion = "Atletismo")
                }
            }
        }
        item {
            TextoCategoria("TRAMPOLIN SINCRONIZADO 3M FEMENINO")
            LazyRow(horizontalArrangement = Arrangement.spacedBy(16.dp),
            ){
                item{
                    ImagenesDeporte1(painter = painterResource(R.drawable.o36), descripcion = "Atletismo")
                }
                item{
                    ImagenesDeporte1(painter = painterResource(R.drawable.p36), descripcion = "Atletismo")
                }
                item{
                    ImagenesDeporte1(painter = painterResource(R.drawable.b36), descripcion = "Atletismo")
                }
            }
        }

    }
}