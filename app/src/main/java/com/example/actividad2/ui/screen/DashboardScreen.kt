package com.example.actividad2.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.actividad2.ui.components.ActionButtons
import com.example.actividad2.ui.components.Footer
import com.example.actividad2.ui.components.InfoCard
import com.example.actividad2.ui.components.TopBar
import com.example.actividad2.ui.components.WelcomeBanner
import com.example.actividad2.ui.theme.BlueAccent
import com.example.actividad2.ui.theme.GreenAccent
import com.example.actividad2.ui.theme.YellowAccent
import com.example.actividad2.ui.components.StatsRow
import com.example.actividad2.ui.theme.Actividad2Theme

@Composable
fun DashboardScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        TopBar()
        WelcomeBanner()
        StatsRow()

        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            InfoCard(
                emoji = "🎓",
                emojiBackground = BlueAccent.copy(alpha = 0.15f),
                title = "Curso actual",
                subtitle = "Desarrollo Android con Compose"
            )
            InfoCard(
                emoji = "📅",
                emojiBackground = YellowAccent.copy(alpha = 0.25f),
                title = "Próxima clase",
                subtitle = "Martes, 21 de mayo - 10:00 AM"
            )
            InfoCard(
                emoji = "📈",
                emojiBackground = GreenAccent.copy(alpha = 0.15f),
                title = "Calificación actual",
                subtitle = "9.2 / 10"
            )
        }

        ActionButtons()
        Footer()

        Spacer(modifier = Modifier.height(8.dp))
    }
}

@Preview(showBackground = true)
@Composable
fun DashboardScreenPreview() {
    Actividad2Theme {
        DashboardScreen()
    }
}