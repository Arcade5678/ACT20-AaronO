package com.example.act_20simplecoroutines_aarono

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.act_20simplecoroutines_aarono.ui.theme.ACT20SimpleCoroutines_AaronOTheme
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ACT20SimpleCoroutines_AaronOTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    PantallaDescarga(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun PantallaDescarga(modifier: Modifier = Modifier) {
    var estado by remember { mutableStateOf("") }
    val scope = rememberCoroutineScope()

    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = estado)

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = {
            scope.launch(Dispatchers.Main) {
                estado = "Descargando..."

                withContext(Dispatchers.IO) {
                    val delayMs = Random.nextLong(2000, 5000)
                    delay(delayMs)
                }

                estado = "¡Descargado correctamente!"
            }
        }) {
            Text("Iniciar Descarga")
        }
    }
}