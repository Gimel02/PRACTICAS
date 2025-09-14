package com.example.practicas

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.practicas.ui.theme.PRACTICASTheme
import org.w3c.dom.Text

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PRACTICASTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Color.Black
                ) {
                    Inicio()

                }

            }
        }
    }
}

@Composable
fun Inicio() {
    val context= LocalContext.current
    var ValorA by remember { mutableStateOf("") }
    var ValorB by remember { mutableStateOf("") }
    var Resultado by remember { mutableStateOf("") }
    Row(modifier = Modifier.padding(30.dp, 270.dp, 0.dp, 0.dp),){
        Text("cero", fontSize = 60.sp, color = Color.White)
    }
    Column(
        modifier = Modifier.padding(30.dp, 350.dp, 0.dp, 0.dp),
       // verticalArrangement = Arrangement.Center,
      //  horizontalAlignment = Alignment.CenterHorizontally
    ){
        Row(modifier = Modifier.padding(0.dp, 0.dp, 0.dp, 0.dp)){
            Button(
                onClick = {
                    //codigo
                },
                border = BorderStroke(1.dp, Color(0xFF7D7974)),
                // colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.Gray),
                // shape = RoundedCornerShape(20.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF7D7974), contentColor = Color.White),
                modifier = Modifier.size(260.dp,80.dp)
            ) {
                Text(text = "ac", color = Color.White, fontSize = 35.sp)
            }
        }
        Row(modifier = Modifier.padding(0.dp, 15.dp, 0.dp, 0.dp)){
            Button(
                onClick = {
                    //codigo
                },
                border = BorderStroke(1.dp, Color(0xFF7D7974)),
               // colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.Gray),
               // shape = RoundedCornerShape(20.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF7D7974), contentColor = Color.White),
                modifier = Modifier.size(80.dp,80.dp)
            ) {
                Text(text = "7", color = Color.White, fontSize = 35.sp)
            }
        }
        Row(modifier = Modifier.padding(0.dp, 15.dp, 0.dp, 0.dp)){
            Button(
                onClick = {
                    //codigo
                },
                border = BorderStroke(1.dp, Color(0xFF7D7974)),
                // colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.Gray),
                // shape = RoundedCornerShape(20.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF7D7974), contentColor = Color.White),
                modifier = Modifier.size(80.dp,80.dp)
            ) {
                Text(text = "4", color = Color.White, fontSize = 35.sp)
            }
        }
        Row(modifier = Modifier.padding(0.dp, 15.dp, 0.dp, 0.dp)){
            Button(
                onClick = {
                    //codigo
                },
                border = BorderStroke(1.dp, Color(0xFF7D7974)),
                // colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.Gray),
                // shape = RoundedCornerShape(20.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF7D7974), contentColor = Color.White),
                modifier = Modifier.size(80.dp,80.dp)
            ) {
                Text(text = "1", color = Color.White, fontSize = 35.sp)
            }
        }
        Row(modifier = Modifier.padding(0.dp, 15.dp, 0.dp, 0.dp)){
            Button(
                onClick = {
                    //codigo
                },
                border = BorderStroke(1.dp, Color(0xFF7D7974)),
                // colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.Gray),
                // shape = RoundedCornerShape(20.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF7D7974), contentColor = Color.White),
                modifier = Modifier.size(160.dp,80.dp)
            ) {
                Text(text = "0", color = Color.White, fontSize = 35.sp)
            }
        }

    }

    Column(modifier = Modifier.padding(130.dp, 350.dp, 0.dp, 0.dp)) {
        Row(modifier = Modifier.padding(0.dp, 95.dp, 0.dp, 0.dp)){
            Button(
                onClick = {
                    //codigo
                },
                border = BorderStroke(1.dp, Color(0xFF7D7974)),
                // colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.Gray),
                // shape = RoundedCornerShape(20.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF7D7974), contentColor = Color.White),
                modifier = Modifier.size(80.dp,80.dp)
            ) {
                Text(text = "8", color = Color.White, fontSize = 35.sp)
            }
        }

        Row(modifier = Modifier.padding(0.dp, 15.dp, 0.dp, 0.dp)) {
            Button(
                onClick = {
                    //codigo
                },
                border = BorderStroke(1.dp, Color(0xFF7D7974)),
                // colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.Gray),
                // shape = RoundedCornerShape(20.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF7D7974),
                    contentColor = Color.White
                ),
                modifier = Modifier.size(80.dp, 80.dp)
            ) {
                Text(text = "5", color = Color.White, fontSize = 35.sp)
            }
        }
        Row(modifier = Modifier.padding(0.dp, 15.dp, 0.dp, 0.dp)) {
            Button(
                onClick = {
                    //codigo
                },
                border = BorderStroke(1.dp, Color(0xFF7D7974)),
                // colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.Gray),
                // shape = RoundedCornerShape(20.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF7D7974),
                    contentColor = Color.White
                ),
                modifier = Modifier.size(80.dp, 80.dp)
            ) {
                Text(text = "2", color = Color.White, fontSize = 35.sp)
            }
        }

    }

    Column(modifier = Modifier.padding(230.dp, 350.dp, 0.dp, 0.dp)) {
        Row(modifier = Modifier.padding(0.dp, 95.dp, 0.dp, 0.dp)){
            Button(
                onClick = {
                    //codigo
                },
                border = BorderStroke(1.dp, Color(0xFF7D7974)),
                // colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.Gray),
                // shape = RoundedCornerShape(20.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF7D7974), contentColor = Color.White),
                modifier = Modifier.size(80.dp,80.dp)
            ) {
                Text(text = "9", color = Color.White, fontSize = 35.sp)
            }
        }

        Row(modifier = Modifier.padding(0.dp, 15.dp, 0.dp, 0.dp)) {
            Button(
                onClick = {
                    //codigo
                },
                border = BorderStroke(1.dp, Color(0xFF7D7974)),
                // colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.Gray),
                // shape = RoundedCornerShape(20.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF7D7974),
                    contentColor = Color.White
                ),
                modifier = Modifier.size(80.dp, 80.dp)
            ) {
                Text(text = "6", color = Color.White, fontSize = 35.sp)
            }
        }
        Row(modifier = Modifier.padding(0.dp, 15.dp, 0.dp, 0.dp)) {
            Button(
                onClick = {
                    //codigo
                },
                border = BorderStroke(1.dp, Color(0xFF7D7974)),
                // colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.Gray),
                // shape = RoundedCornerShape(20.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF7D7974),
                    contentColor = Color.White
                ),
                modifier = Modifier.size(80.dp, 80.dp)
            ) {
                Text(text = "3", color = Color.White, fontSize = 35.sp)
            }
        }
        Row(modifier = Modifier.padding(0.dp, 15.dp, 0.dp, 0.dp)) {
            Button(
                onClick = {
                    //codigo
                },
                border = BorderStroke(1.dp, Color(0xFF7D7974)),
                // colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.Gray),
                // shape = RoundedCornerShape(20.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF7D7974),
                    contentColor = Color.White
                ),
                modifier = Modifier.size(80.dp, 80.dp)
            ) {
                Text(text = ".", color = Color.White, fontSize = 35.sp)
            }
        }
    }

    Column(modifier = Modifier.padding(330.dp, 350.dp, 0.dp, 0.dp)) {
        Row(modifier = Modifier.padding(0.dp, 0.dp, 0.dp, 0.dp)){
            Button(
                onClick = {
                    //codigo
                },
                border = BorderStroke(1.dp, Color(0xFF7D7974)),
                // colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.Gray),
                // shape = RoundedCornerShape(20.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF6514), contentColor = Color.White),
                modifier = Modifier.size(80.dp,80.dp)
            ) {
                Text(text = "/", color = Color.White, fontSize = 35.sp)
            }
        }

        Row(modifier = Modifier.padding(0.dp, 15.dp, 0.dp, 0.dp)) {
            Button(
                onClick = {
                    //codigo
                },
                border = BorderStroke(1.dp, Color(0xFF7D7974)),
                // colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.Gray),
                // shape = RoundedCornerShape(20.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFFF6514),
                    contentColor = Color.White
                ),
                modifier = Modifier.size(80.dp, 80.dp)
            ) {
                Text(text = "x", color = Color.White, fontSize = 35.sp)
            }
        }
        Row(modifier = Modifier.padding(0.dp, 15.dp, 0.dp, 0.dp)) {
            Button(
                onClick = {
                    //codigo
                },
                border = BorderStroke(1.dp, Color(0xFF7D7974)),
                // colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.Gray),
                // shape = RoundedCornerShape(20.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFFF6514),
                    contentColor = Color.White
                ),
                modifier = Modifier.size(80.dp, 80.dp)
            ) {
                Text(text = "+", color = Color.White, fontSize = 35.sp)
            }
        }
        Row(modifier = Modifier.padding(0.dp, 15.dp, 0.dp, 0.dp)) {
            Button(
                onClick = {
                    //codigo
                },
                border = BorderStroke(1.dp, Color(0xFF7D7974)),
                // colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.Gray),
                // shape = RoundedCornerShape(20.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFFF6514),
                    contentColor = Color.White
                ),
                modifier = Modifier.size(80.dp, 80.dp)
            ) {
                Text(text = "-", color = Color.White, fontSize = 35.sp)
            }
        }
        Row(modifier = Modifier.padding(0.dp, 15.dp, 0.dp, 0.dp)) {
            Button(
                onClick = {
                    //codigo
                },
                border = BorderStroke(1.dp, Color(0xFF7D7974)),
                // colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.Gray),
                // shape = RoundedCornerShape(20.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFFF6514),
                    contentColor = Color.White
                ),
                modifier = Modifier.size(80.dp, 80.dp)
            ) {
                Text(text = "=", color = Color.White, fontSize = 35.sp)
            }
        }
    }

}









