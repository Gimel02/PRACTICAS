package VISTAS

import COMPONENTES.MainIconButton
import COMPONENTES.TextoCategoria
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
                        navController.navigate("Home")
                    }
                    //     MainIconButton(icon = Icons.Default.ArrowForward) {
                    //       // ir para adelante
                    // }
                }
            )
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
                            Color(0xFF197817),
                            Color(0xFF5CDB99)


                        )
                    )
                )
                .padding(innerPadding) // respeta el padding del Scaffold
        ) {
            ContenidoCICLISMO(navController)
        }
    }
}

@Composable
fun ContenidoCICLISMO(navController: NavController) {  //, id: Int
    val fuente1 = FontFamily(Font(R.font.fuente1, FontWeight.Normal))
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 0.dp, start = 10.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        item {
            TextoCategoria("CROSS COUNTRY FEMENINO")
            LazyRow(horizontalArrangement = Arrangement.spacedBy(16.dp),
            ){
                item{
                    Image(
                        painter = painterResource(R.drawable.o7),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(240.dp)
                            .height(240.dp)
                    )
                }
                item{
                    Image(
                        painter = painterResource(R.drawable.p7),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(240.dp)
                            .height(240.dp)
                    )
                }

                item{
                    Image(
                        painter = painterResource(R.drawable.b7),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(240.dp)
                            .height(240.dp)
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
                            .width(240.dp)
                            .height(240.dp)
                    )
                }
                item{
                    Image(
                        painter = painterResource(R.drawable.p8),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(240.dp)
                            .height(240.dp)
                    )
                }

                item{
                    Image(
                        painter = painterResource(R.drawable.b8),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(240.dp)
                            .height(240.dp)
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
                            .width(240.dp)
                            .height(240.dp)
                    )
                }
                item{
                    Image(
                        painter = painterResource(R.drawable.p9),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(240.dp)
                            .height(240.dp)
                    )
                }

                item{
                    Image(
                        painter = painterResource(R.drawable.b9),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(240.dp)
                            .height(240.dp)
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
                            .width(240.dp)
                            .height(240.dp)
                    )
                }
                item{
                    Image(
                        painter = painterResource(R.drawable.p10),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(240.dp)
                            .height(240.dp)
                    )
                }

                item{
                    Image(
                        painter = painterResource(R.drawable.b10),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(240.dp)
                            .height(240.dp)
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
                            .width(240.dp)
                            .height(240.dp)
                    )
                }
                item{
                    Image(
                        painter = painterResource(R.drawable.p11),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(240.dp)
                            .height(240.dp)
                    )
                }

                item{
                    Image(
                        painter = painterResource(R.drawable.b11),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(240.dp)
                            .height(240.dp)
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
                            .width(240.dp)
                            .height(240.dp)
                    )
                }
                item{
                    Image(
                        painter = painterResource(R.drawable.p12),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(240.dp)
                            .height(240.dp)
                    )
                }

                item{
                    Image(
                        painter = painterResource(R.drawable.b12),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(240.dp)
                            .height(240.dp)
                    )
                }
            }
        }

    }
}