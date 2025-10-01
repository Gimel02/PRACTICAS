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
fun REMO(navController: NavController) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { TitleBar("REMO") },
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
                            Color(0xFF466FCF),
                            Color(0xFF4AC9E0)


                        )
                    )
                )
                .padding(innerPadding) // respeta el padding del Scaffold
        ) {
            ContenidoREMO(navController)
        }
    }
}

@Composable
fun ContenidoREMO(navController: NavController) {  //, id: Int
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
                painter = painterResource(R.drawable.remo),
                contentDescription = "AROS",
                modifier = Modifier
                    .width(500.dp)
                    .height(500.dp)
            )
            TextoDeportes("El remo consiste en propulsar una embarcación utilizando remos fijados a la misma. Se diferencia de otras disciplinas en que los remeros se sientan de espaldas a la dirección del movimiento, por lo que cruzan la línea de meta de espaldas.")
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