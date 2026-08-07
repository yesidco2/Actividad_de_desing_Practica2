package com.example.actividad2.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.example.actividad2.ui.theme.PurpleLight
import androidx.compose.ui.unit.dp
import com.example.actividad2.ui.theme.PurplePrimary

@Composable
fun ActionButtons() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Button(
            onClick = { /* TODO: acción de ver detalles */ },
            modifier = Modifier.weight(1f),
            colors = ButtonDefaults.buttonColors(
                containerColor = PurpleLight,
                contentColor = PurplePrimary
            )
        ) {
            Text("Ver detalles")
        }

        Button(
            onClick = { /* TODO: acción de continuar */ },
            modifier = Modifier.weight(1f),
            colors = ButtonDefaults.buttonColors(
                containerColor = PurplePrimary,
                contentColor = Color.White
            )
        ) {
            Text("Continuar")
        }
    }
}