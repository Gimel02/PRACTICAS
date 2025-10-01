package VISTAS

import COMPONENTES.ActionButton
import COMPONENTES.ImagenDeportes
import COMPONENTES.MainButton
import COMPONENTES.MainIconButton
import COMPONENTES.Space
import COMPONENTES.TextView
import COMPONENTES.TextoCategoria
import COMPONENTES.TextoDeportes
import COMPONENTES.TextoInformacion
import COMPONENTES.TitleBar
import android.annotation.SuppressLint
import android.media.Image
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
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
import java.nio.file.WatchEvent

@OptIn(ExperimentalMaterial3Api::class)
@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun ATLETISMO(navController: NavController) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { TitleBar("ATLETISMO") },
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
                //.fillMaxSize()
                .background(
                    // Brush.linearGradient(
                    //  Brush.horizontalGradient(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color(0xFFFF8A00),
                            Color(0xFFFF3B30)


                        )
                    )
                )
                .padding(innerPadding) // respeta el padding del Scaffold
        ) {
            ContenidoATLETISMO(navController)
        }
    }
}

@Composable
fun ContenidoATLETISMO(navController: NavController) {  //, id: Int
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
            ImagenDeportes(painter = painterResource(R.drawable.atletismo), descripcion = "Atletismo"
            )
            TextoDeportes("El atletismo es un deporte que incluye una serie de pruebas que implican correr, saltar, lanzar o caminar. A veces tambien lo llaman pista y campo.")
            TextoDeportes("Este deporte incluye pruebas individuales, como los 100 metros, la maraton o el salto de longitud, pruebas combinadas o pruebas por equipos")
            Image(
                painter = painterResource(R.drawable.barra),
                contentDescription = "AROS",
                modifier = Modifier
                    .width(400.dp)
                    .height(50.dp)
            )
        }
        item {
            TextoCategoria("10.000 FEMENINO")
            LazyRow(horizontalArrangement = Arrangement.spacedBy(16.dp),
                ){
                item{
                    Image(
                        painter = painterResource(R.drawable.o1),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(340.dp)
                            .height(340.dp)
                    )
                }
                item{
                    Image(
                        painter = painterResource(R.drawable.p1),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(340.dp)
                            .height(340.dp)
                    )
                }

                item{
                    Image(
                        painter = painterResource(R.drawable.b1),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(340.dp)
                            .height(340.dp)
                    )
                }
            }
        }
        item {
            TextoCategoria("10.000 MASCULINO")
            LazyRow(horizontalArrangement = Arrangement.spacedBy(16.dp),
            ){
                item{
                    Image(
                        painter = painterResource(R.drawable.o2),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(340.dp)
                            .height(340.dp)
                    )
                }
                item{
                    Image(
                        painter = painterResource(R.drawable.p2),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(340.dp)
                            .height(340.dp)
                    )
                }

                item{
                    Image(
                        painter = painterResource(R.drawable.b2),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(340.dp)
                            .height(340.dp)
                    )
                }
            }
        }
        item {
            TextoCategoria("100 M VALLAS FEMENINO")
            LazyRow(horizontalArrangement = Arrangement.spacedBy(16.dp),
            ){
                item{
                    Image(
                        painter = painterResource(R.drawable.o3),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(340.dp)
                            .height(340.dp)
                    )
                }
                item{
                    Image(
                        painter = painterResource(R.drawable.p3),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(340.dp)
                            .height(340.dp)
                    )
                }

                item{
                    Image(
                        painter = painterResource(R.drawable.b3),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(340.dp)
                            .height(340.dp)
                    )
                }
            }
        }
        item {
            TextoCategoria("100 M VALLAS MASCULINO")
            LazyRow(horizontalArrangement = Arrangement.spacedBy(16.dp),
            ){
                item{
                    Image(
                        painter = painterResource(R.drawable.o4),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(340.dp)
                            .height(340.dp)
                    )
                }
                item{
                    Image(
                        painter = painterResource(R.drawable.p4),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(340.dp)
                            .height(340.dp)
                    )
                }
                item{
                    Image(
                        painter = painterResource(R.drawable.b4),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(340.dp)
                            .height(340.dp)
                    )
                }
            }
        }
        item {
            TextoCategoria("LANZAMIENTO JABALINA FEMENINO")
            LazyRow(horizontalArrangement = Arrangement.spacedBy(16.dp),
            ){
                item{
                    Image(
                        painter = painterResource(R.drawable.o5),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(340.dp)
                            .height(340.dp)
                    )
                }
                item{
                    Image(
                        painter = painterResource(R.drawable.p5),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(340.dp)
                            .height(340.dp)
                    )
                }
                item{
                    Image(
                        painter = painterResource(R.drawable.b5),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(340.dp)
                            .height(340.dp)
                    )
                }
            }
        }
        item {
            TextoCategoria("LANZAMIENTO JABALINA MASCULINO")
            LazyRow(horizontalArrangement = Arrangement.spacedBy(16.dp),
            ){
                item{
                    Image(
                        painter = painterResource(R.drawable.o6),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(340.dp)
                            .height(340.dp)
                    )
                }
                item{
                    Image(
                        painter = painterResource(R.drawable.p6),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(340.dp)
                            .height(340.dp)
                    )
                }
                item{
                    Image(
                        painter = painterResource(R.drawable.b6),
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