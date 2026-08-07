package com.example.actividad2.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.actividad2.ui.theme.BlueAccent
import com.example.actividad2.ui.theme.GreenAccent
import com.example.actividad2.ui.theme.YellowAccent

@Composable
fun StatsRow() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        StatCard(
            emoji = "📘",
            emojiBackground = BlueAccent.copy(alpha = 0.15f),
            value = "12",
            label = "Cursos",
            modifier = Modifier.weight(1f)
        )
        StatCard(
            emoji = "✅",
            emojiBackground = GreenAccent.copy(alpha = 0.15f),
            value = "85%",
            label = "Progreso",
            modifier = Modifier.weight(1f)
        )
        StatCard(
            emoji = "⭐",
            emojiBackground = YellowAccent.copy(alpha = 0.25f),
            value = "3",
            label = "Logros ",
            modifier = Modifier.weight(1f)
        )
    }
}