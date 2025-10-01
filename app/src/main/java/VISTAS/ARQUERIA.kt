package VISTAS

import COMPONENTES.ActionButton
import COMPONENTES.ImagenDeportes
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
fun ARQUERIA(navController: NavController) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { TitleBar("TIRO CON ARCO") },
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
                            Color(0xFFFFD700),
                            Color(0xFFFF3B30)
                        )
                    )
                )
                .padding(innerPadding)
        ) {
            ContenidoARQUERIA(navController)
        }
    }
}

@Composable
fun ContenidoARQUERIA(navController: NavController) {  //, id: Int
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
            ImagenDeportes(painter = painterResource(R.drawable.arqueria), descripcion = "Arqueria"
            )
            TextoDeportes("El tiro con arco es uno de los deportes más antiguos que aún se practican, y está estrechamente ligado al desarrollo de la civilización.")
            TextoDeportes("Este deporte, que utiliza arcos y flechas, tiene una historia que se remonta a miles de años. Como avance cultural, fue comparable al descubrimiento del fuego y a la invención de la rueda.")
            Image(
                painter = painterResource(R.drawable.barra),
                contentDescription = "AROS",
                modifier = Modifier
                    .width(400.dp)
                    .height(50.dp)
            )
        }
        item {
            TextoCategoria("EQUIPO FEMENINO")
            LazyRow(horizontalArrangement = Arrangement.spacedBy(16.dp),
            ){
                item{
                    ImagenesDeporte1(painter = painterResource(R.drawable.o25), descripcion = "Atletismo")
                }
                item{
                    ImagenesDeporte1(painter = painterResource(R.drawable.p25), descripcion = "Atletismo")
                }
                item{
                    ImagenesDeporte1(painter = painterResource(R.drawable.b25), descripcion = "Atletismo")
                }
            }
        }
        item {
            TextoCategoria("EQUIPO MASCULINO")
            LazyRow(horizontalArrangement = Arrangement.spacedBy(16.dp),
            ){
                item{
                    ImagenesDeporte1(painter = painterResource(R.drawable.o26), descripcion = "Atletismo")
                }
                item{
                    ImagenesDeporte1(painter = painterResource(R.drawable.p26), descripcion = "Atletismo")
                }
                item{
                    ImagenesDeporte1(painter = painterResource(R.drawable.b26), descripcion = "Atletismo")
                }
            }
        }
        item {
            TextoCategoria("INDIVIDUAL FEMENINO")
            LazyRow(horizontalArrangement = Arrangement.spacedBy(16.dp),
            ){
                item{
                    ImagenesDeporte1(painter = painterResource(R.drawable.o27), descripcion = "Atletismo")
                }
                item{
                    ImagenesDeporte1(painter = painterResource(R.drawable.p27), descripcion = "Atletismo")
                }
                item{
                    ImagenesDeporte1(painter = painterResource(R.drawable.b27), descripcion = "Atletismo")
                }
            }
        }
        item {
            TextoCategoria("INDIVIDUAL FEMENINO")
            LazyRow(horizontalArrangement = Arrangement.spacedBy(16.dp),
            ){
                item{
                    ImagenesDeporte1(painter = painterResource(R.drawable.o28), descripcion = "Atletismo")
                }
                item{
                    ImagenesDeporte1(painter = painterResource(R.drawable.p28), descripcion = "Atletismo")
                }
                item{
                    ImagenesDeporte1(painter = painterResource(R.drawable.b28), descripcion = "Atletismo")
                }
            }
        }
        item {
            TextoCategoria("EQUIPO MIXTO")
            LazyRow(horizontalArrangement = Arrangement.spacedBy(16.dp),
            ){
                item{
                    ImagenesDeporte1(painter = painterResource(R.drawable.o29), descripcion = "Atletismo")
                }
                item{
                    ImagenesDeporte1(painter = painterResource(R.drawable.p29), descripcion = "Atletismo")
                }
                item{
                    ImagenesDeporte1(painter = painterResource(R.drawable.b29), descripcion = "Atletismo")
                }
            }
        }
    }
}