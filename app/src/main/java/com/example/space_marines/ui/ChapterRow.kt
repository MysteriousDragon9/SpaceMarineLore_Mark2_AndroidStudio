package com.example.space_marines.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.space_marines.data.Chapter

@Composable
fun ChapterRow(chapter: Chapter) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Row {
            when {
                chapter.imageRes != null -> {
                    // Local drawable
                    Image(
                        painter = painterResource(id = chapter.imageRes),
                        contentDescription = "${chapter.name} icon",
                        modifier = Modifier.size(64.dp),
                        contentScale = ContentScale.Crop
                    )
                }
                !chapter.iconUrl.isNullOrEmpty() -> {
                    // Remote URL via Coil
                    AsyncImage(
                        model = chapter.iconUrl,
                        contentDescription = "${chapter.name} icon",
                        modifier = Modifier.size(64.dp),
                        contentScale = ContentScale.Crop
                    )
                }
            }

            Spacer(Modifier.width(12.dp))

            Column {
                Text(chapter.name, style = MaterialTheme.typography.titleMedium)
                Text("Homeworld: ${chapter.homeworld}", style = MaterialTheme.typography.bodyMedium)
                Text("Primarch: ${chapter.primarch}", style = MaterialTheme.typography.bodyMedium)
                Text("Specialty: ${chapter.specialty}", style = MaterialTheme.typography.bodyMedium)
            }
        }

        Spacer(Modifier.height(8.dp))

        Text(
            text = chapter.lore,
            style = MaterialTheme.typography.bodySmall,
            maxLines = 4
        )
    }
}
