package VISTAS

import COMPONENTES.ActionButton
import COMPONENTES.TitleBar
import android.annotation.SuppressLint
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.practicas.R
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun Principal(navController: NavController){
    Scaffold (
       containerColor =  Color.Black,
        topBar = {
            CenterAlignedTopAppBar(
                title = { TitleBar("") },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = Color.Black))
        },
       // floatingActionButton = {
       //     ActionButton("Principal")
     //  }
    ){
        ContenidoPrincipal(navController)
    }
}

@Composable
fun ContenidoPrincipal(navController: NavController){
    val id=3

    LaunchedEffect(key1 = true) {
        delay(3000)
        navController.navigate("Menu") {
            popUpTo("Menu") {
            }
        }
    }
    Box(
        modifier = Modifier.padding(0.dp, 115.dp, 0.dp, 10.dp)
    ) {
        Image(
            painter = painterResource(R.drawable.paris2024),
            contentDescription = null,
            modifier = Modifier
                .width(445.dp)
                .height(920.dp),
            contentScale = ContentScale.Crop
        )
    }
}

