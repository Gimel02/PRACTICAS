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
fun CICLISMO(navController: NavController) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { TitleBar("CLICLISMO") },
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
                            Color(0xFF00C853),
                            Color(0xFF64DD17)
                        )
                    )
                )
                .padding(innerPadding)
        ) {
            ContenidoCICLISMO(navController)
        }
    }
}

@Composable
fun ContenidoCICLISMO(navController: NavController) {  //, id: Int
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
                painter = painterResource(R.drawable.ciclismo),
                contentDescription = "AROS",
                modifier = Modifier
                    .width(500.dp)
                    .height(500.dp)
            )
            TextoDeportes("El ciclismo en pista consiste en carreras sobre bicicletas en una pista ovalada, a menudo de madera y normalmente cubierta, aunque no siempre, en un velódromo.")
            Image(
                painter = painterResource(R.drawable.barra),
                contentDescription = "AROS",
                modifier = Modifier
                    .width(400.dp)
                    .height(50.dp)
            )
        }
        item {
            TextoCategoria("CROSS COUNTRY FEMENINO")
            LazyRow(horizontalArrangement = Arrangement.spacedBy(16.dp),
            ){
                item{
                    Image(
                        painter = painterResource(R.drawable.o7),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(340.dp)
                            .height(340.dp)
                    )
                }
                item{
                    Image(
                        painter = painterResource(R.drawable.p7),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(340.dp)
                            .height(340.dp)
                    )
                }

                item{
                    Image(
                        painter = painterResource(R.drawable.b7),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(340.dp)
                            .height(340.dp)
                    )
                }
            }
        }
        item {
            TextoCategoria("CROSS COUNTRY MASCULINO")
            LazyRow(horizontalArrangement = Arrangement.spacedBy(16.dp),
            ){
                item{
                    Image(
                        painter = painterResource(R.drawable.o8),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(340.dp)
                            .height(340.dp)
                    )
                }
                item{
                    Image(
                        painter = painterResource(R.drawable.p8),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(340.dp)
                            .height(340.dp)
                    )
                }

                item{
                    Image(
                        painter = painterResource(R.drawable.b8),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(340.dp)
                            .height(340.dp)
                    )
                }
            }
        }
        item {
            TextoCategoria("SPRINT FEMENINO")
            LazyRow(horizontalArrangement = Arrangement.spacedBy(16.dp),
            ){
                item{
                    Image(
                        painter = painterResource(R.drawable.o9),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(340.dp)
                            .height(340.dp)
                    )
                }
                item{
                    Image(
                        painter = painterResource(R.drawable.p9),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(340.dp)
                            .height(340.dp)
                    )
                }

                item{
                    Image(
                        painter = painterResource(R.drawable.b9),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(340.dp)
                            .height(340.dp)
                    )
                }
            }
        }
        item {
            TextoCategoria("SPRINT MASCULINO")
            LazyRow(horizontalArrangement = Arrangement.spacedBy(16.dp),
            ){
                item{
                    Image(
                        painter = painterResource(R.drawable.o10),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(340.dp)
                            .height(340.dp)
                    )
                }
                item{
                    Image(
                        painter = painterResource(R.drawable.p10),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(340.dp)
                            .height(340.dp)
                    )
                }

                item{
                    Image(
                        painter = painterResource(R.drawable.b10),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(340.dp)
                            .height(340.dp)
                    )
                }
            }
        }
        item {
            TextoCategoria("PARK FEMENINO")
            LazyRow(horizontalArrangement = Arrangement.spacedBy(16.dp),
            ){
                item{
                    Image(
                        painter = painterResource(R.drawable.o11),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(340.dp)
                            .height(340.dp)
                    )
                }
                item{
                    Image(
                        painter = painterResource(R.drawable.p11),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(340.dp)
                            .height(340.dp)
                    )
                }

                item{
                    Image(
                        painter = painterResource(R.drawable.b11),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(340.dp)
                            .height(340.dp)
                    )
                }
            }
        }
        item {
            TextoCategoria("PARK MASCULINO")
            LazyRow(horizontalArrangement = Arrangement.spacedBy(16.dp),
            ){
                item{
                    Image(
                        painter = painterResource(R.drawable.o12),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(340.dp)
                            .height(340.dp)
                    )
                }
                item{
                    Image(
                        painter = painterResource(R.drawable.p12),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(340.dp)
                            .height(340.dp)
                    )
                }

                item{
                    Image(
                        painter = painterResource(R.drawable.b12),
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