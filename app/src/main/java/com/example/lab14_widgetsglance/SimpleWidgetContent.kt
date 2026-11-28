package com.example.lab14_widgetsglance

import android.annotation.SuppressLint
import android.content.Context
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.glance.Button
import androidx.glance.ButtonDefaults
import androidx.glance.GlanceId
import androidx.glance.GlanceModifier
import androidx.glance.GlanceTheme
import androidx.glance.action.actionStartActivity
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.cornerRadius
import androidx.glance.appwidget.provideContent
import androidx.glance.background
import androidx.glance.layout.Alignment
import androidx.glance.layout.Column
import androidx.glance.layout.Row
import androidx.glance.layout.Spacer
import androidx.glance.layout.fillMaxSize
import androidx.glance.layout.fillMaxWidth
import androidx.glance.layout.padding
import androidx.glance.layout.size
import androidx.glance.layout.width
import androidx.glance.text.FontWeight
import androidx.glance.text.Text
import androidx.glance.text.TextStyle
import androidx.glance.unit.ColorProvider

class SimpleWidgetContent : GlanceAppWidget() {

    override suspend fun provideGlance(context: Context, id: GlanceId) {
        provideContent {
            GlanceTheme {
                MyContent()
            }
        }
    }

    @SuppressLint("RestrictedApi")
    @Composable
    private fun MyContent() {
        val azulOscuro = ColorProvider(Color(0xFF0F172A))
        val celesteBoton = ColorProvider(Color(0xFF0EA5E9))
        val bordeCeleste = ColorProvider(Color(0xFFBAE6FD))
        val colorBlanco = ColorProvider(Color.White)

        // Contenedor principal con fondo blanco y borde redondeado celeste
        Column(
            modifier = GlanceModifier.fillMaxSize()
                .background(ColorProvider(Color.White))
                .cornerRadius(24.dp) // Bordes redondeados modernos
                .padding(20.dp),
            verticalAlignment = Alignment.Top,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Título del Proyecto
            Text(
                text = "DevTrack",
                style = TextStyle(
                    fontWeight = FontWeight.Bold,
                    fontSize = 22.sp,
                    color = azulOscuro
                )
            )

            Text(
                text = "Gestión de Proyectos",
                style = TextStyle(
                    fontWeight = FontWeight.Medium,
                    fontSize = 14.sp,
                    color = ColorProvider(Color.Gray)
                ),
                modifier = GlanceModifier.padding(top = 4.dp, bottom = 20.dp)
            )

            // Fila de Botones (Separados uniformemente)
            Row(
                modifier = GlanceModifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Button(
                    text = "Inicio",
                    onClick = actionStartActivity<MainActivity>(),
                    colors = ButtonDefaults.buttonColors(
                        backgroundColor = celesteBoton,
                        contentColor = colorBlanco
                    ),
                    modifier = GlanceModifier.defaultWeight().padding(end = 8.dp)
                )

                Spacer(modifier = GlanceModifier.width(8.dp))

                Button(
                    text = "Mis Proyectos",
                    onClick = actionStartActivity<TasksActivity>(),
                    colors = ButtonDefaults.buttonColors(
                        backgroundColor = celesteBoton,
                        contentColor = colorBlanco
                    ),
                    modifier = GlanceModifier.defaultWeight().padding(start = 8.dp)
                )
            }
        }
    }
}