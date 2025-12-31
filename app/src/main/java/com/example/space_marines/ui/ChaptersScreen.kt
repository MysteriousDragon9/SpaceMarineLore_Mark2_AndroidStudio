package com.example.space_marines.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.space_marines.data.Chapter
import com.example.space_marines.data.UnitModel
import com.example.space_marines.viewmodel.ChaptersViewModel

@Composable
fun ChaptersScreen(viewModel: ChaptersViewModel = viewModel()) {
    val state by viewModel.state.collectAsState()

    when (state) {
        is LoreUiState.Loading -> CircularProgressIndicator()

        is LoreUiState.Error -> Text("Error: ${(state as LoreUiState.Error).message}")

        is LoreUiState.Success -> {
            // Directly cast and use
            val success = state as LoreUiState.Success
            ChaptersList(
                chapters = success.chapters,
                guilliman = success.guilliman
            )
        }
    }
}

@Composable
fun ChaptersList(chapters: List<Chapter>, guilliman: UnitModel?) {
    LazyColumn(
        contentPadding = PaddingValues(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(chapters, key = { it.id }) { chapter ->
            ChapterRow(chapter)
        }
        guilliman?.let { unit ->
            item { GuillimanCard(unit) }
        }
    }
}