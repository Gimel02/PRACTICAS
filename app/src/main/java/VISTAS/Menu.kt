package VISTAS

import COMPONENTES.ActionButton
import COMPONENTES.MainIconButton
import COMPONENTES.Space
import COMPONENTES.TitleBar
import android.annotation.SuppressLint
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.practicas.R

@OptIn(ExperimentalMaterial3Api::class)
@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")

@Composable
fun Menu(navController: NavController) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { TitleBar("MENU") },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = Color.Black
                ),
                navigationIcon= {
                    MainIconButton(icon = Icons.Default.ArrowBack) {
                        navController.navigate("Principal")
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
                .fillMaxSize()
                .background(
                    // Brush.linearGradient(
                    //  Brush.horizontalGradient(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color(0xFFC79A30),
                            Color(0xFFE8AF2E)

                        )
                    )
                )
                .padding(innerPadding)
        ) {
            ContenidoMenu(navController)
        }
    }
}
@Composable
fun ContenidoMenu(navController: NavController) {  //, id: Int
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(start = 40.dp, top = 70.dp, end = 40.dp, bottom = 40.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(40.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Row {
                Image(
                    painter = painterResource(id = R.drawable.pregunta),
                    contentDescription = "Imagen interactiva",
                    modifier = Modifier
                        .size(150.dp)
                        .clickable {
                            navController.navigate("Informacion")
                        })
            }

            Row {
                Text(text = "¿QUÉ SON?", fontSize = 40.sp
                )
            }
            Space(espacio = 30)
            Row {
                Image(
                    painter = painterResource(id = R.drawable.deportes),
                    contentDescription = "Imagen interactiva",
                    modifier = Modifier
                        .size(200.dp)
                        .clickable {
                            navController.navigate("Deportes")
                        }
                )
            }
            Row {
                Text(
                    text = "CATEGORIAS",
                    fontSize = 40.sp
                )
            }
        }
    }

}



