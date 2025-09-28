package com.dg.dragonball_kmp.android

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.dg.dragonball_kmp.data.model.Items
import com.dg.dragonball_kmp.presentation.vm.CharacterState
import com.dg.dragonball_kmp.presentation.vm.GetCharacterViewModel
import io.kamel.image.KamelImage
import io.kamel.image.asyncPainterResource
import org.koin.androidx.compose.koinViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MyApplicationTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    HomeScreen()
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(vm: GetCharacterViewModel = koinViewModel()) {
    val result = vm.state.collectAsStateWithLifecycle().value

    Scaffold(
        topBar = { TopAppBar(title = { Text("Dragon Ball") }) },
        floatingActionButton = {
            FloatingActionButton(onClick = { vm.getCharacters() }) {
                Text("Refresh")
            }
        }
    ) { paddingValue ->
        when (result) {
            is CharacterState.Success -> {
                LazyColumn(
                    modifier = Modifier.padding(paddingValue)
                ) {
                    items(result.data.items ?: emptyList()) {
                        CharacterCard(character = it) {}
                    }
                }
            }

            is CharacterState.Error -> Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValue),
                contentAlignment = Alignment.Center
            ) {
                Text(result.message)
            }

            is CharacterState.Initiate -> Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValue),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        }
    }
}

@Composable
fun CharacterCard(character: Items, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .clickable { onClick() },
        elevation = CardDefaults.cardElevation(5.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(2.dp, Color.White)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
                    .background(Color.LightGray.copy(alpha = 0.3f))
            ) {
                KamelImage(
                    resource = asyncPainterResource(character.image ?: ""),
                    contentDescription = character.name,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp),
                    onLoading = { CircularProgressIndicator() },
                    onFailure = { exception ->
                        Text("Image failed: $exception", color = Color.Red)
                    }
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                character.name ?: "Unknown",
                fontSize = MaterialTheme.typography.titleLarge.fontSize,
                fontWeight = FontWeight.Bold
            )
            Text(
                "${character.race ?: "Unknown"} - ${character.gender ?: "Unknown"}",
                fontSize = MaterialTheme.typography.bodyMedium.fontSize
            )
            Text(
                "Base Ki: ${character.ki?.toString() ?: "N/A"}",
                fontSize = MaterialTheme.typography.bodyMedium.fontSize
            )
            Text(
                "Total Ki: ${character.ki}",
                fontSize = MaterialTheme.typography.bodyMedium.fontSize
            )
            Text(
                "Affiliation: ${character.affiliation ?: "N/A"}",
                fontSize = MaterialTheme.typography.bodyMedium.fontSize
            )
        }
    }
}


