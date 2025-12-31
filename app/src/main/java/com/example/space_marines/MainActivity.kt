package com.example.space_marines

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.rememberScrollState
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.example.space_marines.data.Stats
import com.example.space_marines.data.UnitModel
import com.example.space_marines.network.ChaptersApi
import com.example.space_marines.network.UnitsApi
import com.example.space_marines.repository.LoreRepository
import com.example.space_marines.ui.ChaptersScreen
import com.example.space_marines.ui.GuillimanCard
import com.example.space_marines.viewmodel.ChaptersViewModel
import com.example.space_marines.viewmodel.ChaptersViewModelFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Create both APIs
        val chaptersApi = ChaptersApi.create()
        val unitsApi = UnitsApi.create()

        // Repository that merges both sources
        val repo = LoreRepository(chaptersApi, unitsApi)
        val guilliman = UnitModel(
            name = "Roboute Guilliman",
            chapter = "Ultramarines",
            iconUrl = "file:///android_asset/guilliman.png",
            stats = Stats(
                M = "6\"",
                WS = "2+",
                BS = "2+",
                S = 6,
                T = 6,
                W = 9,
                A = 6,
                Ld = "10",
                OC = 5,
                Sv = "2+",
                Invuln = "4+"
            ),
            keywords = listOf("Primarch", "Ultramarines", "Imperium")
        )

        setContent {
            MaterialTheme {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                ) {
                    GuillimanCard(guilliman)
                    Spacer(modifier = Modifier.height(16.dp))
                    val viewModel: ChaptersViewModel = viewModel(
                        factory = ChaptersViewModelFactory(repo)
                    )
                    ChaptersScreen(viewModel)
                }
            }
        }
    }

    @Composable
    fun AssetImageTest() {
        AsyncImage(
            model = "file:///android_asset/guilliman.png",
            contentDescription = "Test Guilliman",
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp),
            contentScale = ContentScale.Crop,
            placeholder = painterResource(R.drawable.ic_launcher_foreground),
            error = painterResource(R.drawable.ic_launcher_foreground)
        )
    }
}
