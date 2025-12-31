package com.example.space_marines.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.space_marines.data.Stats

@Composable
fun StatsTable(stats: Stats) {
    Column(Modifier.fillMaxWidth().padding(12.dp)) {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("M: ${stats.M}", style = MaterialTheme.typography.bodyMedium)
            Text("WS: ${stats.WS}", style = MaterialTheme.typography.bodyMedium)
            Text("BS: ${stats.BS}", style = MaterialTheme.typography.bodyMedium)
        }
        Spacer(Modifier.height(6.dp))
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("S: ${stats.S}", style = MaterialTheme.typography.bodyMedium)
            Text("T: ${stats.T}", style = MaterialTheme.typography.bodyMedium)
            Text("W: ${stats.W}", style = MaterialTheme.typography.bodyMedium)
        }
        Spacer(Modifier.height(6.dp))
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("A: ${stats.A}", style = MaterialTheme.typography.bodyMedium)
            Text("Ld: ${stats.Ld}", style = MaterialTheme.typography.bodyMedium)
            Text("OC: ${stats.OC}", style = MaterialTheme.typography.bodyMedium)
        }
        Spacer(Modifier.height(6.dp))
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("Sv: ${stats.Sv}", style = MaterialTheme.typography.bodyMedium)
            stats.Invuln?.let { Text("Invuln: $it", style = MaterialTheme.typography.bodyMedium) }
        }
    }
}

