package com.example.lab14_widgetsglance

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class TasksActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                ProjectsScreen()
            }
        }
    }
}

@Composable
fun ProjectsScreen() {
    val fondoCelesteClaro = Color(0xFFF0F9FF)
    val listaProyectos = listOf(
        "🟢 App Móvil DevTrack",
        "🟡 API de Usuarios",
        "🔵 Diseño UI en Figma",
        "🟣 Base de Datos Local"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(fondoCelesteClaro)
            .padding(24.dp)
    ) {
        Text(
            text = "Mis Proyectos",
            fontSize = 28.sp,
            fontWeight = FontWeight.ExtraBold,
            color = Color(0xFF0F172A),
            modifier = Modifier.padding(bottom = 24.dp)
        )

        LazyColumn {
            items(listaProyectos) { proyecto ->
                Card(
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    shape = RoundedCornerShape(16.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 12.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(20.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(text = proyecto, fontSize = 16.sp, fontWeight = FontWeight.Medium, color = Color(0xFF0F172A))
                    }
                }
            }
        }
    }
}