package COMPONENTES


import android.media.Image
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.practicas.R


@Composable
fun TextView(texto:String){
    val fuente1 = FontFamily(Font(R.font.fuente1, FontWeight.Normal))
    Text(text = texto,
        fontSize = 60.sp,
        fontFamily = fuente1,
       // fontWeight = fon,
        color = Color.Black)
}

@Composable
fun TextoInformacion(texto: String){
    val fuente2 = FontFamily(Font(R.font.fuente2, FontWeight.Normal))
    Text(text = texto,
        fontSize = 30.sp,
        fontFamily = fuente2,
        // fontWeight = fon,
        color = Color.Black)
}

@Composable
fun TextoCategoria(texto: String){
    val fuente3 = FontFamily(Font(R.font.fuente3, FontWeight.Normal))
    Text(text = texto, fontSize = 50.sp, fontFamily = fuente3, color = Color.Black,
        lineHeight = 60.sp,
        textAlign = TextAlign.Center,
        modifier = Modifier.fillMaxWidth() )

}

@Composable
fun TextoDeportes(texto: String){
    val fuente4 = FontFamily(Font(R.font.fuente4, FontWeight.Normal))
    Text(text = texto, fontSize = 20.sp, fontFamily = fuente4, color = Color.Black,
        lineHeight = 20.sp,
        textAlign = TextAlign.Center,
        modifier = Modifier.fillMaxWidth() )
}

@Composable
fun Space(espacio:Int){
    Spacer(modifier = Modifier.height(height = espacio.dp))
}

@Composable
fun MainButton(name:String,backColor:Color, color: Color,onClick:() -> Unit){
    Button(onClick=onClick,
        colors = ButtonDefaults.buttonColors(
            contentColor = color,
            containerColor = backColor
        )){
        Text(text = name)
    }
}

@Composable
fun ImagenDeportes(painter: Painter, descripcion: String = "Deporte") {
    Image(
        painter = painter,
        contentDescription = descripcion,
        modifier = Modifier
            .width(500.dp)
            .height(500.dp)
    )
}

@Composable
fun ImagenesDeporte1(painter: Painter, descripcion: String = "Deporte") {
    Image(
        painter = painter,
        contentDescription = descripcion,
        modifier = Modifier
            .width(340.dp)
            .height(340.dp)
    )
}



