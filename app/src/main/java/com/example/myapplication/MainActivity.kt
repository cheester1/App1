package com.example.myapplication

import android.R
import androidx.compose.ui.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.myapplication.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Mi Primera App",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Column (modifier = modifier.padding(20.dp)) {
        Text(
            text = "$name",
            textAlign = TextAlign.Center,
            color = Color.Blue,
            fontWeight = FontWeight.Bold
        )
    }




    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement= Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally

    )
    {
        val pulgadas: Double = 2.54
        var calculo_pulgadas by remember { mutableStateOf(value = "") }
        var resultado_centimetros by remember { mutableStateOf(value = "") }

        OutlinedTextField(
            value = calculo_pulgadas,
            onValueChange = {calculo_pulgadas= it},
            label = {
                Text(text = "Medidas en pulgadas")
            },
            modifier= modifier
                .fillMaxWidth()
                .padding(10.dp),
            singleLine = true
        )
        Button(
            onClick = {
                resultado_centimetros =  calculo_pulgadas + pulgadas
                      },
            modifier = modifier.padding(10.dp)
        ) {
            Text(text = "calcular")
        }
        Text(
            text = "de pulgadas:$calculo_pulgadas"+ "a centrimetros $resultado_centimetros",
            color = Color.Green
        )
        Text(
            text = "Segundo ejercicio"
        )

        val radio: Double = 23.0
        var longitud: Double = 0.0
        var area: Double = 0.0
        longitud = kotlin.math.PI * radio * 2
        area = longitud* kotlin.math.PI

        Text(
            text = "mostrnado resultado $longitud y el area es $area",
            color= Color.Blue
        )

        //realizar un proyecto que me permita ingresar  3 numero y nos devuelva el promedio
        var nota1 by remember { mutableStateOf("") }
        var nota2 by remember { mutableStateOf("") }
        var nota3 by remember { mutableStateOf("") }
        var promedio by remember { mutableStateOf("") }

        Column(modifier = Modifier.padding(16.dp)) {
            OutlinedTextField(
                value = nota1,
                onValueChange = { nota1 = it },
                label = { Text("Nota 1") },
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value =nota2,
                onValueChange = { nota2 = it },
                label = { Text("Nota 2") },
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = nota3,
                onValueChange = { nota3 = it },
                label = { Text("Nota 3") },
                modifier = Modifier.fillMaxWidth()
            )
            Button(
                onClick = {
                    val nota1 = nota1.toFloat()
                    val nota2 = nota2.toFloat()
                    val nota3 = nota3.toFloat()
                    val resultado = (nota1 + nota2 + nota3) / 3
                    promedio = resultado.toString()
                },
                modifier = Modifier.padding(top = 12.dp)
            ) {
                Text("Calcular promedio")
            }
            Text(
                text = "Su promedio es $promedio",
                color = Color.Green,
                modifier = Modifier.padding(top = 16.dp)
            )
        }


    }


















    Column (modifier = modifier.padding(20.dp)) {
        var MaximoByte : Byte = Byte.MAX_VALUE
        var MinimoByte : Byte = Byte.MIN_VALUE

        var MaximoShort : Short = Short.MAX_VALUE
        var MinimoShort : Short = Short.MIN_VALUE

        var MaximoInt : Int = Int.MAX_VALUE
        var MinimoInt : Int = Int.MIN_VALUE

        var MaximoLong : Long = Long.MAX_VALUE
        var MinimoLong : Long = Long.MIN_VALUE

        Text(text = "$MaximoByte - $MinimoByte")
        Text(text = "$MaximoShort - $MinimoShort")
        Text(text = "$MaximoInt - $MinimoInt")
        Text(text = "$MaximoLong - $MinimoLong")

        var valor:Byte = 1
        var SizeBite  = Byte.SIZE_BITS
        var SizeByte  = Byte.SIZE_BYTES

        Text(text = "$valor")
        Text(text = "$SizeBite")
        Text(text = "$SizeByte")

        var MaximoFloat : Float = Float.MAX_VALUE
        var MinimoFloat : Float = Float.MIN_VALUE

        var MaximoDouble : Double = Double.MAX_VALUE
        var MinimoDouble : Double = Double.MIN_VALUE

        Text(
            text = "$MaximoFloat - $MinimoFloat",
            color = Color(red=0 ,green=100 ,blue=100)
        )
        Text(
            text = "$MaximoDouble - $MinimoDouble",
            color = Color.Red
        )
        val num1: Int = 10
        val num2: Int = 25

        val suma = num1+num2
        val resta = num1-num2
        val multiplicacion = num1*num2
        val division = num1/num2
        val resto = num1%num2

        Text(
            text = "$suma - $resta - $multiplicacion - $division - $resto",
            color=Color.Green
        )
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MyApplicationTheme {
        Greeting("Android")
    }
}