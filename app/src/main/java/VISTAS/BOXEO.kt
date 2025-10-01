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
fun BOXEO(navController: NavController) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { TitleBar("BOXEO") },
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
                            Color(0xFFD32F2F),
                            Color(0xFF1565C0)
                        ) //(0xFFD32F2F), Color(0xFF1565C0)
                    )
                )
                .padding(innerPadding)
        ) {
            ContenidoBOXEO(navController)
        }
    }
}

@Composable
fun ContenidoBOXEO(navController: NavController) {  //, id: Int
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 0.dp, start = 5.dp, bottom = 10.dp, end = 10.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        item {
            LaunchedEffect(key1 = true) {
                delay(8000)
            }
            Image(
                painter = painterResource(R.drawable.boxeo),
                contentDescription = "AROS",
                modifier = Modifier
                    .width(500.dp)
                    .height(500.dp)
            )
            TextoDeportes("El boxeo es una forma de combate cuerpo a cuerpo sin armas en el que un deportista intenta conectar golpes en la cabeza o el cuerpo (por encima de la altura de la cintura) de su oponente para sumar puntos (según decidan los jueces) o conseguir que dicho oponente no pueda continuar.")
            Image(
                painter = painterResource(R.drawable.barra),
                contentDescription = "AROS",
                modifier = Modifier
                    .width(400.dp)
                    .height(50.dp)
            )
        }
        item {
            TextoCategoria("PESO MEDIO MASCULINO (71KG)")
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                item {
                    ImagenesDeporte1(
                        painter = painterResource(R.drawable.o30),
                        descripcion = "Atletismo"
                    )
                }
                item {
                    ImagenesDeporte1(
                        painter = painterResource(R.drawable.p30),
                        descripcion = "Atletismo"
                    )
                }
                item {
                    ImagenesDeporte1(
                        painter = painterResource(R.drawable.b30),
                        descripcion = "Atletismo"
                    )
                }
                item {
                    ImagenesDeporte1(
                        painter = painterResource(R.drawable.bb30),
                        descripcion = "Atletismo"
                    )
                }
            }
        }
        item {
            TextoCategoria("PESO MOSCA FEMENINO (50KG)")
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                item {
                    ImagenesDeporte1(
                        painter = painterResource(R.drawable.o31),
                        descripcion = "Atletismo"
                    )
                }
                item {
                    ImagenesDeporte1(
                        painter = painterResource(R.drawable.p31),
                        descripcion = "Atletismo"
                    )
                }
                item {
                    ImagenesDeporte1(
                        painter = painterResource(R.drawable.b31),
                        descripcion = "Atletismo"
                    )
                }
            }
        }
        item {
            TextoCategoria("PESO PESCADO MASCULINO (92KG)")
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                item {
                    ImagenesDeporte1(
                        painter = painterResource(R.drawable.o32),
                        descripcion = "Atletismo"
                    )
                }
                item {
                    ImagenesDeporte1(
                        painter = painterResource(R.drawable.p32),
                        descripcion = "Atletismo"
                    )
                }
                item {
                    ImagenesDeporte1(
                        painter = painterResource(R.drawable.b32),
                        descripcion = "Atletismo"
                    )
                }
            }
        }
        item {
            TextoCategoria("PESO SUPER PESADO MASCULINO (+92KG)")
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                item {
                    ImagenesDeporte1(
                        painter = painterResource(R.drawable.o33),
                        descripcion = "Atletismo"
                    )
                }
                item {
                    ImagenesDeporte1(
                        painter = painterResource(R.drawable.p33),
                        descripcion = "Atletismo"
                    )
                }
                item {
                    ImagenesDeporte1(
                        painter = painterResource(R.drawable.b33),
                        descripcion = "Atletismo"
                    )
                }
                item {
                    ImagenesDeporte1(
                        painter = painterResource(R.drawable.bb33),
                        descripcion = "Atletismo"
                    )
                }
            }
        }
    }
}