package com.example.actividad2.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.actividad2.ui.theme.PurpleLight
import com.example.actividad2.ui.theme.PurplePrimary
import com.example.actividad2.ui.theme.TextGray

@Composable
fun WelcomeBanner() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(PurpleLight)
            .padding(16.dp)
    ) {
        Column {
            Text(
                text = "¡Hola, Estudiante! 👋",
                fontWeight = FontWeight.Bold,
                color = PurplePrimary
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Aquí tienes un resumen de tu progreso",
                color = TextGray
            )
        }
    }
}