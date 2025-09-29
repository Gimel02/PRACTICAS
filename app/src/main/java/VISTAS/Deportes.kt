package VISTAS

import COMPONENTES.MainIconButton
import COMPONENTES.Space
import COMPONENTES.TextView
import COMPONENTES.TextoInformacion
import COMPONENTES.TitleBar
import android.annotation.SuppressLint
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowForward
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
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.practicas.R

@OptIn(ExperimentalMaterial3Api::class)
@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun Deportes(navController: NavController) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { TitleBar("CATEGORIAS") },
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
                            Color(0xFFBFA049),
                            Color(0xFFDEB33A)
                        )
                    )
                )
                .padding(innerPadding) // respeta el padding del Scaffold
        ) {
            ContenidoDeportes(navController)
        }
    }
}
@Composable
fun ContenidoDeportes(navController: NavController) {  //, id: Int
    val fuente1 = FontFamily(Font(R.font.fuente1, FontWeight.Normal))
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 10.dp, start = 10.dp, bottom = 10.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        item {
            Box(
                modifier = Modifier
                    .size(400.dp, 110.dp)
                    .background(
                        Brush.linearGradient(
                            colors = listOf(
                                Color(0xFFFF8A00),
                                Color(0xFFFF3B30)
                            )
                        )
                    )
            ) {
               Column(modifier = Modifier.padding(start = 15.dp, top=15.dp, end=10.dp).size(300.dp, 110.dp)){
                //   TextView("Atletismo");
                   Button(
                       onClick = { navController.navigate("ATLETISMO") },
                       elevation = ButtonDefaults.buttonElevation(
                           defaultElevation = 10.dp,
                           pressedElevation = 15.dp,
                           disabledElevation = 0.dp
                       ),
                       colors = ButtonDefaults.buttonColors(
                           containerColor = Color.Black,
                           contentColor = Color.White
                       ),
                       modifier = Modifier
                           .width(280.dp)
                           .height(80.dp)

                   ) {
                       Text("ATLETISMO", fontFamily = fuente1, fontSize = 35.sp)
                   }
               }
               Column(modifier = Modifier.padding(start = 300.dp, top=10.dp, end=10.dp).size(200.dp, 200.dp)){
                   Image(
                       painter = painterResource(R.drawable.atletismo),
                       contentDescription = "AROS",
                       modifier = Modifier
                           .width(200.dp)
                           .height(200.dp)
                   )
               }
           }
            Space(espacio = 20)
            Box(
                modifier = Modifier.size(400.dp, 110.dp).background(Brush.linearGradient(colors = listOf(Color(0xFF00C853), Color(0xFF64DD17))))
            ) {
                Column(modifier = Modifier.padding(start = 15.dp, top=15.dp, end=10.dp).size(300.dp, 110.dp)){
                    Button(
                        onClick = { navController.navigate("CICLISMO") },
                        elevation = ButtonDefaults.buttonElevation(
                            defaultElevation = 10.dp,
                            pressedElevation = 15.dp,
                            disabledElevation = 0.dp
                        ),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.Black,
                            contentColor = Color.White
                        ),
                        modifier = Modifier
                            .width(280.dp)
                            .height(80.dp)

                    ) {
                        Text("CICLISMO", fontFamily = fuente1, fontSize = 40.sp)
                    }
                }
                Column(modifier = Modifier.padding(start = 300.dp, top=10.dp, end=10.dp).size(200.dp, 200.dp)){
                    Image(
                        painter = painterResource(R.drawable.ciclismo),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(200.dp)
                            .height(200.dp)
                    )
                }

            }
            Space(espacio = 20)
            Box( modifier = Modifier.size(400.dp, 110.dp).background(Brush.linearGradient(colors = listOf(Color(0xFFBDBDBD), Color(0xFFEDEDED))))){
                Column(modifier = Modifier.padding(start = 15.dp, top=15.dp, end=10.dp).size(300.dp, 110.dp)){
                    Button(
                        onClick = { navController.navigate("ESGRIMA") },
                        elevation = ButtonDefaults.buttonElevation(
                            defaultElevation = 10.dp,
                            pressedElevation = 15.dp,
                            disabledElevation = 0.dp
                        ),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.Black,
                            contentColor = Color.White
                        ),
                        modifier = Modifier
                            .width(280.dp)
                            .height(80.dp)

                    ) {
                        Text("ESGRIMA", fontFamily = fuente1, fontSize = 40.sp)
                    }
                }
                Column(modifier = Modifier.padding(start = 300.dp, top=10.dp, end=10.dp).size(200.dp, 200.dp)){
                    Image(
                        painter = painterResource(R.drawable.esgrima),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(200.dp)
                            .height(230.dp)
                    )
                }
            }
            Space(espacio = 20)
            Box( modifier = Modifier.size(400.dp, 110.dp).background(Brush.linearGradient(colors = listOf(Color(0xFFBDBDBD), Color(0xFFEDEDED))))){
                Column(modifier = Modifier.padding(start = 15.dp, top=15.dp, end=10.dp).size(300.dp, 110.dp)){
                    Button(
                        onClick = {  },
                        elevation = ButtonDefaults.buttonElevation(
                            defaultElevation = 10.dp,
                            pressedElevation = 15.dp,
                            disabledElevation = 0.dp
                        ),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.Black,
                            contentColor = Color.White
                        ),
                        modifier = Modifier
                            .width(280.dp)
                            .height(80.dp)

                    ) {
                        Text("FUTBOL", fontFamily = fuente1, fontSize = 40.sp)
                    }
                }
                Column(modifier = Modifier.padding(start = 300.dp, top=10.dp, end=10.dp).size(200.dp, 200.dp)){
                    Image(
                        painter = painterResource(R.drawable.futbol),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(200.dp)
                            .height(200.dp)
                    )
                }
            }
            Space(espacio = 20)
            Box( modifier = Modifier.size(400.dp, 110.dp).background(Brush.linearGradient(colors = listOf(Color(0xFFFF77A9), Color(0xFF7C4DFF))))){
                Column(modifier = Modifier.padding(start = 15.dp, top=15.dp, end=10.dp).size(300.dp, 110.dp)){
                    Button(
                        onClick = {  },
                        elevation = ButtonDefaults.buttonElevation(
                            defaultElevation = 10.dp,
                            pressedElevation = 15.dp,
                            disabledElevation = 0.dp
                        ),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.Black,
                            contentColor = Color.White
                        ),
                        modifier = Modifier
                            .width(280.dp)
                            .height(80.dp)

                    ) {
                        Text("GIMNASIA", fontFamily = fuente1, fontSize = 40.sp)
                    }
                }
                Column(modifier = Modifier.padding(start = 300.dp, top=10.dp, end=10.dp).size(200.dp, 200.dp)){
                    Image(
                        painter = painterResource(R.drawable.gimnasia),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(200.dp)
                            .height(200.dp)
                    )
                }

            }
            Space(espacio = 20)
            Box( modifier = Modifier.size(400.dp, 110.dp).background(Brush.linearGradient(colors = listOf(Color(0xFF0277BD), Color(0xFF80DEEA))))){
                Column(modifier = Modifier.padding(start = 15.dp, top=15.dp, end=10.dp).size(300.dp, 110.dp)){
                    Button(
                        onClick = {  },
                        elevation = ButtonDefaults.buttonElevation(
                            defaultElevation = 10.dp,
                            pressedElevation = 15.dp,
                            disabledElevation = 0.dp
                        ),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.Black,
                            contentColor = Color.White
                        ),
                        modifier = Modifier
                            .width(280.dp)
                            .height(80.dp)

                    ) {
                        Text("HOCKEY", fontFamily = fuente1, fontSize = 40.sp)
                    }
                }
                Column(modifier = Modifier.padding(start = 300.dp, top=10.dp, end=10.dp).size(200.dp, 200.dp)){
                    Image(
                        painter = painterResource(R.drawable.hockey),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(200.dp)
                            .height(200.dp)
                    )
                }

            }
            Space(espacio = 20)
            Box( modifier = Modifier.size(400.dp, 110.dp).background(Brush.linearGradient(colors = listOf(Color(0xFFBDBDBD), Color(0xFFEDEDED))))){
                Column(modifier = Modifier.padding(start = 15.dp, top=15.dp, end=10.dp).size(300.dp, 110.dp)){
                    Button(
                        onClick = {  },
                        elevation = ButtonDefaults.buttonElevation(
                            defaultElevation = 10.dp,
                            pressedElevation = 15.dp,
                            disabledElevation = 0.dp
                        ),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.Black,
                            contentColor = Color.White
                        ),
                        modifier = Modifier
                            .width(280.dp)
                            .height(80.dp)

                    ) {
                        Text("JUDO", fontFamily = fuente1, fontSize = 40.sp)
                    }
                }
                Column(modifier = Modifier.padding(start = 300.dp, top=10.dp, end=10.dp).size(200.dp, 200.dp)){
                    Image(
                        painter = painterResource(R.drawable.judo),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(200.dp)
                            .height(200.dp)
                    )
                }

            }
            Space(espacio = 20)
            Box( modifier = Modifier.size(400.dp, 110.dp).background(Brush.linearGradient(colors = listOf(Color(0xFF141E30), Color(0xFF243B55))))){
                Column(modifier = Modifier.padding(start = 15.dp, top=15.dp, end=10.dp).size(300.dp, 110.dp)){
                    Button(
                        onClick = {  },
                        elevation = ButtonDefaults.buttonElevation(
                            defaultElevation = 10.dp,
                            pressedElevation = 15.dp,
                            disabledElevation = 0.dp
                        ),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.Black,
                            contentColor = Color.White
                        ),
                        modifier = Modifier
                            .width(280.dp)
                            .height(80.dp)

                    ) {
                        Text("KARATE", fontFamily = fuente1, fontSize = 40.sp)
                    }
                }
                Column(modifier = Modifier.padding(start = 300.dp, top=10.dp, end=10.dp).size(200.dp, 200.dp)){
                    Image(
                        painter = painterResource(R.drawable.karate),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(200.dp)
                            .height(200.dp)
                    )
                }

            }
            Space(espacio = 20)
            Box( modifier = Modifier.size(400.dp, 110.dp).background(Brush.linearGradient(colors = listOf(Color(0xFF2193b0), Color(0xFF6dd5ed))))){
                Column(modifier = Modifier.padding(start = 15.dp, top=15.dp, end=10.dp).size(300.dp, 110.dp)){
                    Button(
                        onClick = { navController.navigate("NATACION") },
                        elevation = ButtonDefaults.buttonElevation(
                            defaultElevation = 10.dp,
                            pressedElevation = 15.dp,
                            disabledElevation = 0.dp
                        ),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.Black,
                            contentColor = Color.White
                        ),
                        modifier = Modifier
                            .width(280.dp)
                            .height(80.dp)

                    ) {
                        Text("NATACION", fontFamily = fuente1, fontSize = 40.sp)
                    }
                }
                Column(modifier = Modifier.padding(start = 300.dp, top=10.dp, end=10.dp).size(200.dp, 200.dp)){
                    Image(
                        painter = painterResource(R.drawable.natacion),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(200.dp)
                            .height(200.dp)
                    )
                }
            }
            Space(espacio = 20)
            Box( modifier = Modifier.size(400.dp, 110.dp).background(Brush.linearGradient(colors = listOf(Color(0xFF4facfe), Color(0xFF00f2fe))))){
                Column(modifier = Modifier.padding(start = 15.dp, top=15.dp, end=10.dp).size(300.dp, 110.dp)){
                    Button(
                        onClick = {  },
                        elevation = ButtonDefaults.buttonElevation(
                            defaultElevation = 10.dp,
                            pressedElevation = 15.dp,
                            disabledElevation = 0.dp
                        ),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.Black,
                            contentColor = Color.White
                        ),
                        modifier = Modifier
                            .width(280.dp)
                            .height(80.dp)

                    ) {
                        Text("PATINAJE", fontFamily = fuente1, fontSize = 40.sp)
                    }
                }
                Column(modifier = Modifier.padding(start = 300.dp, top=10.dp, end=10.dp).size(200.dp, 200.dp)){
                    Image(
                        painter = painterResource(R.drawable.patinaje),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(200.dp)
                            .height(200.dp)
                    )
                }

            }
            Space(espacio = 20)
            Box( modifier = Modifier.size(400.dp, 110.dp).background(Brush.linearGradient(colors = listOf(Color(0xFF3CA55C), Color(0xFFB5AC49))))){
                Column(modifier = Modifier.padding(start = 15.dp, top=15.dp, end=10.dp).size(300.dp, 110.dp)){
                    Button(
                        onClick = { navController.navigate("REMO") },
                        elevation = ButtonDefaults.buttonElevation(
                            defaultElevation = 10.dp,
                            pressedElevation = 15.dp,
                            disabledElevation = 0.dp
                        ),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.Black,
                            contentColor = Color.White
                        ),
                        modifier = Modifier
                            .width(280.dp)
                            .height(80.dp)

                    ) {
                        Text("REMO", fontFamily = fuente1, fontSize = 40.sp)
                    }
                }
                Column(modifier = Modifier.padding(start = 300.dp, top=10.dp, end=10.dp).size(200.dp, 200.dp)){
                    Image(
                        painter = painterResource(R.drawable.remo),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(200.dp)
                            .height(200.dp)
                    )
                }
            }
            Space(espacio = 20)
            Box( modifier = Modifier.size(400.dp, 110.dp).background(Brush.linearGradient(colors = listOf(Color(0xFF4FC3F7), Color(0xFF26C6DA))))){
                Column(modifier = Modifier.padding(start = 15.dp, top=15.dp, end=10.dp).size(300.dp, 110.dp)){
                    Button(
                        onClick = {  },
                        elevation = ButtonDefaults.buttonElevation(
                            defaultElevation = 10.dp,
                            pressedElevation = 15.dp,
                            disabledElevation = 0.dp
                        ),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.Black,
                            contentColor = Color.White
                        ),
                        modifier = Modifier
                            .width(280.dp)
                            .height(80.dp)

                    ) {
                        Text("CLAVADOS", fontFamily = fuente1, fontSize = 40.sp)
                    }
                }
                Column(modifier = Modifier.padding(start = 300.dp, top=10.dp, end=10.dp).size(200.dp, 200.dp)){
                    Image(
                        painter = painterResource(R.drawable.salto),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(200.dp)
                            .height(200.dp)
                    )
                }
            }
            Space(espacio = 20)
            Box( modifier = Modifier.size(400.dp, 110.dp).background(Brush.linearGradient(colors = listOf(Color(0xFFD32F2F), Color(0xFF1565C0))))){
                Column(modifier = Modifier.padding(start = 15.dp, top=15.dp, end=10.dp).size(300.dp, 110.dp)){
                    Button(
                        onClick = {  },
                        elevation = ButtonDefaults.buttonElevation(
                            defaultElevation = 10.dp,
                            pressedElevation = 15.dp,
                            disabledElevation = 0.dp
                        ),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.Black,
                            contentColor = Color.White
                        ),
                        modifier = Modifier
                            .width(280.dp)
                            .height(80.dp)

                    ) {
                        Text("BOXEO", fontFamily = fuente1, fontSize = 40.sp)
                    }
                }
                Column(modifier = Modifier.padding(start = 300.dp, top=10.dp, end=10.dp).size(200.dp, 200.dp)){
                    Image(
                        painter = painterResource(R.drawable.tenis),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(200.dp)
                            .height(200.dp)
                    )
                }
            }
            Space(espacio = 20)
            Box( modifier = Modifier.size(400.dp, 110.dp).background(Brush.linearGradient(colors = listOf(Color(0xFFBDBDBD), Color(0xFFEDEDED))))){
                Column(modifier = Modifier.padding(start = 15.dp, top=15.dp, end=10.dp).size(300.dp, 110.dp)){
                    Button(
                        onClick = {  },
                        elevation = ButtonDefaults.buttonElevation(
                            defaultElevation = 10.dp,
                            pressedElevation = 15.dp,
                            disabledElevation = 0.dp
                        ),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.Black,
                            contentColor = Color.White
                        ),
                        modifier = Modifier
                            .width(280.dp)
                            .height(80.dp)

                    ) {
                        Text("VOLEIBOL", fontFamily = fuente1, fontSize = 40.sp)
                    }
                }
                Column(modifier = Modifier.padding(start = 300.dp, top=10.dp, end=10.dp).size(200.dp, 200.dp)){
                    Image(
                        painter = painterResource(R.drawable.voleibol),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(200.dp)
                            .height(200.dp)
                    )
                }
            }
            Space(espacio = 20)
            Box( modifier = Modifier.size(400.dp, 110.dp).background(Brush.linearGradient(colors = listOf(Color(0xFFFFD700), Color(0xFFFF3B30))))){
                Column(modifier = Modifier.padding(start = 15.dp, top=15.dp, end=10.dp).size(300.dp, 110.dp)){
                    Button(
                        onClick = {  },
                        elevation = ButtonDefaults.buttonElevation(
                            defaultElevation = 10.dp,
                            pressedElevation = 15.dp,
                            disabledElevation = 0.dp
                        ),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.Black,
                            contentColor = Color.White
                        ),
                        modifier = Modifier
                            .width(280.dp)
                            .height(80.dp)

                    ) {
                        Text("ARQUERIA", fontFamily = fuente1, fontSize = 33.sp)
                    }
                }
                Column(modifier = Modifier.padding(start = 300.dp, top=10.dp, end=10.dp).size(200.dp, 200.dp)){
                    Image(
                        painter = painterResource(R.drawable.waterpolo),
                        contentDescription = "AROS",
                        modifier = Modifier
                            .width(200.dp)
                            .height(200.dp)
                    )
                }
            }
        }

        item {



        }
    }
}