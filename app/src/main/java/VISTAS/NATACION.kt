package VISTAS

import COMPONENTES.ActionButton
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
fun NATACION(navController: NavController) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { TitleBar("NATACION") },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = Color.Black
                ),
                navigationIcon= {
                    MainIconButton(icon = Icons.Default.ArrowBack) {
                        navController.navigate("Deportes")
                    }
                    //     MainIconButton(icon = Icons.Default.ArrowForward) {
                    //       // ir para adelante
                    // }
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
                //.fillMaxSize()
                .background(
                    // Brush.linearGradient(
                    //  Brush.horizontalGradient(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color(0xFF466FCF),
                            Color(0xFF4AC9E0)


                        )
                    )
                )
                .padding(innerPadding)
        ) {
            ContenidoNATACION(navController)
        }
    }
}

@Composable
fun ContenidoNATACION(navController: NavController) {  //, id: Int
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
                painter = painterResource(R.drawable.natacion),
                contentDescription = "AROS",
                modifier = Modifier
                    .width(500.dp)
                    .height(500.dp)
            )
            TextoDeportes("La natación en los Juegos Olímpicos es un deporte tanto individual como colectivo en el que los nadadores impulsan su cuerpo a través del agua en una piscina al aire libre o cubierta utilizando uno de los siguientes estilos: estilo libre, espalda, braza o mariposa.\n")
            Image(
                painter = painterResource(R.drawable.barra),
                contentDescription = "AROS",
                modifier = Modifier
                    .width(400.dp)
                    .height(50.dp)
            )
        }
        item {
            TextoCategoria("1.500 m ESTILO LIBRE FEMINO")
            LazyRow(horizontalArrangement = Arrangement.spacedBy(16.dp),
            ){
                item{
                    Image(
                        painter = painterResource(R.drawable.o19),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(340.dp)
                            .height(340.dp)
                    )
                }
                item{
                    Image(
                        painter = painterResource(R.drawable.p19),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(340.dp)
                            .height(340.dp)
                    )
                }

                item{
                    Image(
                        painter = painterResource(R.drawable.b19),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(340.dp)
                            .height(340.dp)
                    )
                }
            }
        }
        item {
            TextoCategoria("1.500 m ESTILO LIBRE MASCULINO")
            LazyRow(horizontalArrangement = Arrangement.spacedBy(16.dp),
            ){
                item{
                    Image(
                        painter = painterResource(R.drawable.o20),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(340.dp)
                            .height(340.dp)
                    )
                }
                item{
                    Image(
                        painter = painterResource(R.drawable.p20),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(340.dp)
                            .height(340.dp)
                    )
                }

                item{
                    Image(
                        painter = painterResource(R.drawable.b20),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(340.dp)
                            .height(340.dp)
                    )
                }
            }
        }
        item {
            TextoCategoria("100 m BRAZA FEMENINO")
            LazyRow(horizontalArrangement = Arrangement.spacedBy(16.dp),
            ){
                item{
                    Image(
                        painter = painterResource(R.drawable.o21),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(340.dp)
                            .height(340.dp)
                    )
                }
                item{
                    Image(
                        painter = painterResource(R.drawable.p21),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(340.dp)
                            .height(340.dp)
                    )
                }

                item{
                    Image(
                        painter = painterResource(R.drawable.b21),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(340.dp)
                            .height(340.dp)
                    )
                }
            }
        }
        item {
            TextoCategoria("100m BRAZA MASCULINO")
            LazyRow(horizontalArrangement = Arrangement.spacedBy(16.dp),
            ){
                item{
                    Image(
                        painter = painterResource(R.drawable.o22),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(340.dp)
                            .height(340.dp)
                    )
                }
                item{
                    Image(
                        painter = painterResource(R.drawable.p22),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(340.dp)
                            .height(340.dp)
                    )
                }

                item{
                    Image(
                        painter = painterResource(R.drawable.b22),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(340.dp)
                            .height(340.dp)
                    )
                }
            }
        }
        item {
            TextoCategoria("100m ESPALDA FEMENINO")
            LazyRow(horizontalArrangement = Arrangement.spacedBy(16.dp),
            ){
                item{
                    Image(
                        painter = painterResource(R.drawable.o23),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(340.dp)
                            .height(340.dp)
                    )
                }
                item{
                    Image(
                        painter = painterResource(R.drawable.p23),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(340.dp)
                            .height(340.dp)
                    )
                }

                item{
                    Image(
                        painter = painterResource(R.drawable.b23),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(340.dp)
                            .height(340.dp)
                    )
                }
            }
        }
        item {
            TextoCategoria("100m ESPALDA MASCULINO")
            LazyRow(horizontalArrangement = Arrangement.spacedBy(16.dp),
            ){
                item{
                    Image(
                        painter = painterResource(R.drawable.o24),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(340.dp)
                            .height(340.dp)
                    )
                }
                item{
                    Image(
                        painter = painterResource(R.drawable.p24),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(340.dp)
                            .height(340.dp)
                    )
                }

                item{
                    Image(
                        painter = painterResource(R.drawable.b24),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(340.dp)
                            .height(340.dp)
                    )
                }
            }
        }

    }
}