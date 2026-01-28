package com.example.photolabpro

import android.graphics.*
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.Crossfade
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import java.io.InputStream

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Surface(color = MaterialTheme.colorScheme.background) {
                PhotoLabScreen()
            }
        }
    }
}

@Composable
fun PhotoLabScreen() {
    val context = LocalContext.current

    // TODO 1: Declarar la variable de estado 'fotoActual' (Bitmap) inicializada en null
    // Debe usar 'remember' y 'mutableStateOf'

    var expandida by remember { mutableStateOf(false) }

    val original = remember {
        // TODO 2: Abrir el asset "ciudad.jpg" y decodificarlo manualmente
        null // Sustituir por la lógica de carga
    }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "PhotoLabPro", style = MaterialTheme.typography.headlineMedium)

        Box(
            modifier = Modifier.weight(1f).fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {
            // TODO 3: Implementar Crossfade usando la función "Crossfade"
            //  para que cambie entre 'fotoActual' (si no es null) y la imagen 'original'.
            Text("Aquí va la imagen")
        }

        Row(
            modifier = Modifier.fillMaxWidth().padding(vertical = 16.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Button(onClick = { /* TODO 4: Aplicar filtro DuoTone */ }) {
                Text("DuoTone")
            }

            Button(onClick = { /* TODO 4: Aplicar Flip */ }) {
                Text("Flip")
            }

            Button(onClick = { /* TODO 4: Resetear fotoActual a null */ }) {
                Text("Reset")
            }
        }
    }
}

// --- LÓGICA DE PROCESAMIENTO ---

fun aplicarFiltroDuoTone(original: Bitmap): Bitmap {
    val bmpDest = Bitmap.createBitmap(original.width, original.height, original.config!!)
    val canvas = Canvas(bmpDest)

    val matrix = ColorMatrix(floatArrayOf(
        0f, 0f, 0.5f, 0f, 0f,
        0f, 1f, 0f, 0f, 0f,
        1f, 0f, 1f, 0f, 0f,
        0f, 0f, 0f, 1f, 0f
    ))

    // TODO 5: Configurar el objeto Paint y asignarle el ColorMatrixColorFilter con la matriz anterior
    //  Luego, dibujar el bitmap original en el canvas

    return bmpDest
}

fun aplicarFlip(original: Bitmap): Bitmap {
    val matrix = Matrix()
    matrix.postScale(-1f, 1f)
    matrix.postTranslate(original.width.toFloat(), 0f)

    val bmpDest = Bitmap.createBitmap(original.width, original.height, original.config!!)

    // TODO 6: Crear un Canvas con el bitmap de destino y dibujar el original
    //  aplicando la matriz de transformación (Matrix)

    return bmpDest
}