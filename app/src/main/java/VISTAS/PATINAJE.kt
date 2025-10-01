package VISTAS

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
fun PATINAJE(navController: NavController) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { TitleBar("PATINAJE") },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = Color.Black
                ),
                navigationIcon= {
                    MainIconButton(icon = Icons.Default.ArrowBack) {
                        navController.navigate("Deportes")
                    }
                }
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color(0xFF4facfe),
                            Color(0xFF00f2fe)
                        )
                    )
                )
                .padding(innerPadding)
        ) {
            ContenidoPATINAJE(navController)
        }
    }
}

@Composable
fun ContenidoPATINAJE(navController: NavController) {  //, id: Int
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
                painter = painterResource(R.drawable.patinaje),
                contentDescription = "AROS",
                modifier = Modifier
                    .width(500.dp)
                    .height(500.dp)
            )
            TextoDeportes("El patinaje artístico es el deporte más antiguo de los Juegos Olímpicos de Invierno. De hecho, hizo su debut olímpico en la edición de verano de los Juegos de Londres 1908 y de nuevo en Amberes 1920. Las disciplinas individuales masculina y femenina y por parejas han estado presentes en todas las ediciones, mientras que la danza sobre hielo se añadió en 1976. En Sochi 2014 se introdujo la competición por equipos.")
            Image(
                painter = painterResource(R.drawable.barra),
                contentDescription = "AROS",
                modifier = Modifier
                    .width(400.dp)
                    .height(50.dp)
            )
        }
        item {
            TextoCategoria("ESPADA INDIVIDUAL FEMENINA")
            LazyRow(horizontalArrangement = Arrangement.spacedBy(16.dp),
            ){
                item{
                    ImagenesDeporte1(painter = painterResource(R.drawable.p13), descripcion = "Atletismo")
                }
                item{
                    ImagenesDeporte1(painter = painterResource(R.drawable.p13), descripcion = "Atletismo")
                }
                item{
                    ImagenesDeporte1(painter = painterResource(R.drawable.p13), descripcion = "Atletismo")
                }
            }
        }
        item {
            TextoCategoria("ESPADA INDIVIDUAL MASCULINA")
            LazyRow(horizontalArrangement = Arrangement.spacedBy(16.dp),
            ){
                item{
                    ImagenesDeporte1(painter = painterResource(R.drawable.p13), descripcion = "Atletismo")
                }
                item{
                    ImagenesDeporte1(painter = painterResource(R.drawable.p13), descripcion = "Atletismo")
                }
                item{
                    ImagenesDeporte1(painter = painterResource(R.drawable.p13), descripcion = "Atletismo")
                }
            }
        }
        item {
            TextoCategoria("FLORETE INDIVIDUAL FEMENINO")
            LazyRow(horizontalArrangement = Arrangement.spacedBy(16.dp),
            ){
                item{
                    ImagenesDeporte1(painter = painterResource(R.drawable.p13), descripcion = "Atletismo")
                }
                item{
                    ImagenesDeporte1(painter = painterResource(R.drawable.p13), descripcion = "Atletismo")
                }
                item{
                    ImagenesDeporte1(painter = painterResource(R.drawable.p13), descripcion = "Atletismo")
                }
            }
        }
        item {
            TextoCategoria("FLORETE INDIVIDUAL MASCULINO")
            LazyRow(horizontalArrangement = Arrangement.spacedBy(16.dp),
            ){
                item{
                    ImagenesDeporte1(painter = painterResource(R.drawable.p13), descripcion = "Atletismo")
                }
                item{
                    ImagenesDeporte1(painter = painterResource(R.drawable.p13), descripcion = "Atletismo")
                }
                item{
                    ImagenesDeporte1(painter = painterResource(R.drawable.p13), descripcion = "Atletismo")
                }
            }
        }
        item {
            TextoCategoria("SABLE INDIVIDUAL FEMENINO")
            LazyRow(horizontalArrangement = Arrangement.spacedBy(16.dp),
            ){
                item{
                    ImagenesDeporte1(painter = painterResource(R.drawable.p13), descripcion = "Atletismo")
                }
                item{
                    ImagenesDeporte1(painter = painterResource(R.drawable.p13), descripcion = "Atletismo")
                }
                item{
                    ImagenesDeporte1(painter = painterResource(R.drawable.p13), descripcion = "Atletismo")
                }
            }
        }
        item {
            TextoCategoria("SABLE INDIVIDUAL MASCULINO")
            LazyRow(horizontalArrangement = Arrangement.spacedBy(16.dp),
            ){
                item{
                    ImagenesDeporte1(painter = painterResource(R.drawable.p13), descripcion = "Atletismo")
                }
                item{
                    ImagenesDeporte1(painter = painterResource(R.drawable.p13), descripcion = "Atletismo")
                }
                item{
                    ImagenesDeporte1(painter = painterResource(R.drawable.p13), descripcion = "Atletismo")
                }
            }
        }
    }
}