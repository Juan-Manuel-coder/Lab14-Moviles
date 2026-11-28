package com.example.lab14_widgetsglance

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                DashboardScreen()
            }
        }
    }
}

@Composable
fun DashboardScreen() {
    val celesteTecsup = Color(0xFF0EA5E9)
    val fondoCelesteClaro = Color(0xFFF0F9FF)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(fondoCelesteClaro)
            .padding(24.dp)
    ) {
        // Encabezado
        Text(
            text = "DevTrack 👋",
            fontSize = 32.sp,
            fontWeight = FontWeight.ExtraBold,
            color = Color(0xFF0F172A)
        )
        Text(
            text = "Tu espacio de trabajo",
            fontSize = 16.sp,
            color = Color.Gray,
            modifier = Modifier.padding(bottom = 32.dp)
        )

        // Tarjeta de Resumen
        Card(
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
            shape = RoundedCornerShape(24.dp),
            modifier = Modifier.fillMaxWidth().padding(bottom = 24.dp)
        ) {
            Column(modifier = Modifier.padding(24.dp)) {
                Text(text = "Progreso del Sprint", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = Color(0xFF0F172A))
                Spacer(modifier = Modifier.height(16.dp))

                LinearProgressIndicator(
                    progress = { 0.75f },
                    modifier = Modifier.fillMaxWidth().height(8.dp),
                    color = celesteTecsup,
                    trackColor = fondoCelesteClaro
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(text = "75% completado", fontSize = 14.sp, color = Color.Gray)
            }
        }

        // Accesos rápidos
        Text(text = "Accesos Rápidos", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = Color(0xFF0F172A), modifier = Modifier.padding(bottom = 12.dp))

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            QuickActionCard("Mis Proyectos", "📁", celesteTecsup)
            QuickActionCard("Equipo", "👥", celesteTecsup)
            QuickActionCard("Reportes", "📊", celesteTecsup)
        }
    }
}

@Composable
fun QuickActionCard(title: String, emoji: String, color: Color) {
    Card(
        colors = CardDefaults.cardColors(containerColor = Color.White),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier.width(100.dp).height(100.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(text = emoji, fontSize = 28.sp)
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = title, fontSize = 12.sp, fontWeight = FontWeight.SemiBold, color = Color.DarkGray)
        }
    }
}