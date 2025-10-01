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
fun HOCKEY(navController: NavController) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { TitleBar("HOCKEY") },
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
                            Color(0xFF0277BD),
                            Color(0xFF80DEEA)
                        )
                    )
                )
                .padding(innerPadding)
        ) {
            ContenidoHOCKEY(navController)
        }
    }
}

@Composable
fun ContenidoHOCKEY(navController: NavController) {  //, id: Int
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
                painter = painterResource(R.drawable.hockey),
                contentDescription = "AROS",
                modifier = Modifier
                    .width(500.dp)
                    .height(500.dp)
            )
            TextoDeportes("El hockey sobre hielo se originó en Canadá a principios del siglo XIX, aunque la palabra “hockey” deriva de una antigua palabra francesa, hocquet, que significa “palo”. Hacia 1860, la bola (utilizada inicialmente en este deporte) fue sustituida por un disco, y en 1879, dos estudiantes de la Universidad McGill establecieron las primeras reglas del nuevo juego.")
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
                    ImagenesDeporte1(painter = painterResource(R.drawable.o41), descripcion = "Atletismo")
                }
                item{
                    ImagenesDeporte1(painter = painterResource(R.drawable.p41), descripcion = "Atletismo")
                }
                item{
                    ImagenesDeporte1(painter = painterResource(R.drawable.b41), descripcion = "Atletismo")
                }
            }
        }
        item {
            TextoCategoria("EQUIPO MASCULINO")
            LazyRow(horizontalArrangement = Arrangement.spacedBy(16.dp),
            ){
                item{
                    ImagenesDeporte1(painter = painterResource(R.drawable.o42), descripcion = "Atletismo")
                }
                item{
                    ImagenesDeporte1(painter = painterResource(R.drawable.p42), descripcion = "Atletismo")
                }
                item{
                    ImagenesDeporte1(painter = painterResource(R.drawable.b42), descripcion = "Atletismo")
                }
            }
        }
    }
}