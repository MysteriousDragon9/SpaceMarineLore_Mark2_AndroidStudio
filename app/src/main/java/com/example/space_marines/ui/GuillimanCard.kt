package com.example.space_marines.ui
import com.example.space_marines.ui.StatsTable
import com.example.space_marines.R
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.space_marines.data.UnitModel

@Composable
fun GuillimanCard(unit: UnitModel) {
    Card(
        modifier = Modifier
            .padding(16.dp)
            .fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            when {
                unit.imageRes != null -> {
                    Image(
                        painter = painterResource(id = unit.imageRes),
                        contentDescription = "Icon of ${unit.name}",
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(200.dp),
                        contentScale = ContentScale.Crop
                    )
                }
                !unit.iconUrl.isNullOrEmpty() -> {
                    AsyncImage(
                        model = unit.iconUrl,
                        contentDescription = "Icon of ${unit.name}",
                        placeholder = painterResource(R.drawable.ic_launcher_foreground),
                        error = painterResource(R.drawable.ic_launcher_foreground),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(200.dp),
                        contentScale = ContentScale.Crop
                    )
                }
                else -> {
                    Text(
                        text = "No image available",
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.padding(8.dp)
                    )
                }
            }

            Spacer(Modifier.height(12.dp))

            Text(unit.name, style = MaterialTheme.typography.headlineSmall)
            unit.chapter?.let {
                Text("Chapter: $it", style = MaterialTheme.typography.bodyMedium)
            }

            Spacer(Modifier.height(12.dp))

            StatsTable(unit.stats)

            if (unit.keywords.isNotEmpty()) {
                Spacer(Modifier.height(12.dp))
                Text(
                    text = "Keywords: ${unit.keywords.joinToString(", ")}",
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
    }
}