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
                    color = MaterialTheme.colorScheme.background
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
    Column(
        modifier = Modifier.size(30.dp, 50.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Row(){
            Button(
                onClick = {
                    //codigo
                },
                border = BorderStroke(1.dp, Color(0xFFED6D2F)),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.Gray),

                modifier = Modifier.size(60.dp,60.dp)
            ) {
                Text(text = "1", color = Color.White)
            }
        }
        Row(Modifier.padding(16.dp)){
            OutlinedTextField(
                value=ValorB,
                label={Text("Valor B")},
                onValueChange ={ValorB=it}
            )
        }
        Row(
            Modifier.align(Alignment.CenterHorizontally)
        ){
            OutlinedButton(onClick = { /*TODO*/
                val a = ValorA.toInt()
                val b = ValorB.toInt()
                val c = a+b
                Resultado = c.toString()
            }) {
                Text(text = "Enviar")
            }
        }
        Row(
            Modifier.align(Alignment.CenterHorizontally)
        ){
            OutlinedTextField(
                value=Resultado,
                label={Text("Resultado")},
                onValueChange ={Resultado=it}
            )
        }
    }
    Column(modifier = Modifier.size(50.dp, 30.dp)){
        Row(
            Modifier.align(Alignment.CenterHorizontally)
        ){
            OutlinedTextField(
                value=Resultado,
                label={Text("Resultado")},
                onValueChange ={Resultado=it}
            )
        }
    }
}









