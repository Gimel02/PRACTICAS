package com.example.practicas

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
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
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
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
                    color = MaterialTheme.colorScheme.background
                ) {
                    Inicio()//mandar llamar la funcion

                }

            }
        }
    }
}

@Composable
fun Inicio() {
    var texto1 by remember { mutableStateOf("") }
    var texto2 by remember { mutableStateOf("") }
    var salBruto by remember { mutableStateOf("") }
    var resultado by remember { mutableStateOf("") }
    /*   val context= LocalContext.current
    var ValorA by remember { mutableStateOf("") }
    var ValorB by remember { mutableStateOf("") }
    var Resultado by remember { mutableStateOf("") }
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Row(Modifier.padding(16.dp)){
            OutlinedTextField(
                value=ValorA,
                label={Text("Valor A")},
                onValueChange ={ValorA=it}
            )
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

     */


    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.padding(70.dp))
        Row() {
            Image(
                painter = painterResource(id = R.drawable.impuesto),
                contentDescription = null
            )
        }
        Column(
            modifier = Modifier.padding(10.dp, 40.dp, 0.dp, 30.dp)

        ) {
            Text(
                text = "Si desea saber su ingreso neto..",
                fontSize = 25.sp,

                )
            Text(
                text = "Favor de ingresar su salario",
                fontSize = 20.sp,

                )
            Text(
                text = " bruto quincenal",
                fontSize = 20.sp,
            )
        }


        Row(modifier = Modifier.padding(0.dp, 10.dp, 0.dp, 30.dp)) {
            TextField(
                //con label y placeholder
                value = salBruto, onValueChange = { salBruto = it },
                placeholder = { Text(text = "Escribe tu ingreso quincenal") }
            )
        }
     /*  Row(Modifier.padding(16.dp)){
            OutlinedTextField(
                value=salBruto,
                label={Text("Escribe tu ingreso quincenal")},
                onValueChange ={salBruto=it}
            )
        }*/



        Row(modifier = Modifier.padding(20.dp, 5.dp, 20.dp, 20.dp))
        {
            Button(onClick = {}, shape = RoundedCornerShape(20.dp)) {
                Text(text = "CALCULAR")
            }
        }
        Row(modifier = Modifier.padding(0.dp, 10.dp, 0.dp, 30.dp)) {
            //textfield sencillo
            Text(
                text = " ISR",
                fontSize = 25.sp,
            )
            TextField(
                value = texto1, onValueChange = { nuevoTexto ->
                    texto1 = nuevoTexto
                }
            )
        }
        Row(
            modifier = Modifier
                .padding(16.dp)
                .align(
                    Alignment.CenterHorizontally
                )
        ) {
            OutlinedTextField(
                value = resultado,
                label = { Text("Resultado") },
                onValueChange = { resultado = it }
            )
        }


    }

}









