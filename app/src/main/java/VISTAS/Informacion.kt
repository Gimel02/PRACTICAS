package VISTAS

import COMPONENTES.MainButton
import COMPONENTES.MainIconButton
import COMPONENTES.Space
import COMPONENTES.TextView
import COMPONENTES.TextoInformacion
import COMPONENTES.TitleBar
import android.R.attr.id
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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowForward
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
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.practicas.R
import java.nio.file.WatchEvent

@OptIn(ExperimentalMaterial3Api::class)
@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun Informacion(navController: NavController) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { TitleBar("¿QUÉ SON?") },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = Color.Black
                ),
                navigationIcon= {
                    MainIconButton(icon = Icons.Default.ArrowBack) {
                        navController.navigate("Principal")
                    }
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
                            Color(0xFFD13434),
                            Color(0xFF2A5298),
                            Color(0xFF51D134),
                            Color(0xFFD4D927),
                            Color(0xFF000000)

                        )
                    )
                )
                .padding(innerPadding) // respeta el padding del Scaffold
        ) {
            ContenidoInformacion(navController)
        }
    }
}

@Composable
fun ContenidoInformacion(navController: NavController) {  //, id: Int
    val fuente1 = FontFamily(Font(R.font.fuente1, FontWeight.Normal))
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 0.dp, start = 10.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        item {
            Row(horizontalArrangement = Arrangement.Center){
                TextView("LOS JUEGOS")
            }
            Row(horizontalArrangement = Arrangement.Center){
                TextView("OLIMPICOS")
            }

            Row(horizontalArrangement = Arrangement.Center){
                Image(
                    painter = painterResource(R.drawable.olimpico),
                    contentDescription = "AROS",
                    modifier = Modifier
                        .width(500.dp)
                        .height(300.dp)
                )
            }
        }

        item {
            Column(modifier = Modifier.padding(start = 10.dp, bottom = 10.dp, end = 10.dp)) {
                TextoInformacion("Los juegos olimpicos son un evento deportivo internacional que reune a atletas de todo el mundo para competir en diferentes disciplinas.")
                Space(espacio = 10)
                TextoInformacion("Su origen se inspiro en competiciones deportivas de la antigua Grecia, celebradas en Olimpia en honor a Zeus")
                Space(espacio = 10)
                TextoInformacion("Los juegos olimpicos fueron fundados en 1896 en Atenas.")
                Space(espacio = 10)
                TextoInformacion("Se celebran cada 4 años, y hay dos tipos, lo de verano que son deportes como el atletismo, natacion, futbol, gimnacia) y los de invierno con deportes de nieve y hielo")
                Space(espacio = 10)
                TextoInformacion("Son coordinados por el comite olimpico internacional y cada pais tiene un comite olimpico nacional en el que seleccionan sus atletas")
                Space(espacio = 10)
                TextoInformacion("Son 5 aros entrelazados que representan la union de los cinco continentes")
                Space(espacio = 10)
                TextoInformacion("Se les denomina el evento deportivo mas importante del mundo, no solo por la competencia, sino tambien porque promueven paz, union y el espiritu deportivo")
               // Space(espacio = 10)
                Row(horizontalArrangement = Arrangement.Center){
                    Image(
                        painter = painterResource(R.drawable.medallas),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(500.dp)
                            .height(300.dp)
                    )
                }
                Row(horizontalArrangement = Arrangement.Center){
                    TextoInformacion("      \"Citius, Altius, Fortius\"")
                }
                Row(horizontalArrangement = Arrangement.Center){
                    TextoInformacion( "    \"Más rápido, más alto,\"")
                }
                Row(horizontalArrangement = Arrangement.Center){
                    TextoInformacion( "            \"más fuerte\"")
                }
                Space(espacio = 70)
            }
        }
    }
}
