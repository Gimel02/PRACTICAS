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
                            Color(0xFFA1A6A1),
                            Color(0xFF5E4E49)


                        )
                    )
                )
                .padding(innerPadding) // respeta el padding del Scaffold
        ) {
            ContenidoGIMNASIA(navController)
        }
    }
}

@Composable
fun ContenidoGIMNASIA(navController: NavController) {  //, id: Int
    val fuente1 = FontFamily(Font(R.font.fuente1, FontWeight.Normal))
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 0.dp, start = 10.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        item {
            TextoCategoria("ESPADA INDIVIDUAL FEMENINA")
            LazyRow(horizontalArrangement = Arrangement.spacedBy(16.dp),
            ){
                item{
                    Image(
                        painter = painterResource(R.drawable.o13),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(240.dp)
                            .height(240.dp)
                    )
                }
                item{
                    Image(
                        painter = painterResource(R.drawable.p13),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(240.dp)
                            .height(240.dp)
                    )
                }

                item{
                    Image(
                        painter = painterResource(R.drawable.b13),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(240.dp)
                            .height(240.dp)
                    )
                }
            }
        }
        item {
            TextoCategoria("ESPADA INDIVIDUAL MASCULINA")
            LazyRow(horizontalArrangement = Arrangement.spacedBy(16.dp),
            ){
                item{
                    Image(
                        painter = painterResource(R.drawable.o14),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(240.dp)
                            .height(240.dp)
                    )
                }
                item{
                    Image(
                        painter = painterResource(R.drawable.p14),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(240.dp)
                            .height(240.dp)
                    )
                }

                item{
                    Image(
                        painter = painterResource(R.drawable.b14),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(240.dp)
                            .height(240.dp)
                    )
                }
            }
        }
        item {
            TextoCategoria("FLORETE INDIVIDUAL FEMENINO")
            LazyRow(horizontalArrangement = Arrangement.spacedBy(16.dp),
            ){
                item{
                    Image(
                        painter = painterResource(R.drawable.o15),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(240.dp)
                            .height(240.dp)
                    )
                }
                item{
                    Image(
                        painter = painterResource(R.drawable.p15),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(240.dp)
                            .height(240.dp)
                    )
                }

                item{
                    Image(
                        painter = painterResource(R.drawable.b15),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(240.dp)
                            .height(240.dp)
                    )
                }
            }
        }
        item {
            TextoCategoria("FLORETE INDIVIDUAL MASCULINO")
            LazyRow(horizontalArrangement = Arrangement.spacedBy(16.dp),
            ){
                item{
                    Image(
                        painter = painterResource(R.drawable.o16),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(240.dp)
                            .height(240.dp)
                    )
                }
                item{
                    Image(
                        painter = painterResource(R.drawable.p16),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(240.dp)
                            .height(240.dp)
                    )
                }

                item{
                    Image(
                        painter = painterResource(R.drawable.b16),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(240.dp)
                            .height(240.dp)
                    )
                }
            }
        }
        item {
            TextoCategoria("SABLE INDIVIDUAL FEMENINO")
            LazyRow(horizontalArrangement = Arrangement.spacedBy(16.dp),
            ){
                item{
                    Image(
                        painter = painterResource(R.drawable.o17),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(240.dp)
                            .height(240.dp)
                    )
                }
                item{
                    Image(
                        painter = painterResource(R.drawable.p17),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(240.dp)
                            .height(240.dp)
                    )
                }

                item{
                    Image(
                        painter = painterResource(R.drawable.b17),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(240.dp)
                            .height(240.dp)
                    )
                }
            }
        }
        item {
            TextoCategoria("SABLE INDIVIDUAL MASCULINO")
            LazyRow(horizontalArrangement = Arrangement.spacedBy(16.dp),
            ){
                item{
                    Image(
                        painter = painterResource(R.drawable.o18),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(240.dp)
                            .height(240.dp)
                    )
                }
                item{
                    Image(
                        painter = painterResource(R.drawable.p18),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(240.dp)
                            .height(240.dp)
                    )
                }

                item{
                    Image(
                        painter = painterResource(R.drawable.b18),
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