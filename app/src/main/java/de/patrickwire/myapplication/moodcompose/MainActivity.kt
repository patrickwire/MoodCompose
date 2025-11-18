package de.patrickwire.myapplication.moodcompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import de.patrickwire.myapplication.moodcompose.data.Mood
import de.patrickwire.myapplication.moodcompose.data.MoodDatabase
import de.patrickwire.myapplication.moodcompose.ui.theme.MoodComposeTheme
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MoodComposeTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MoodScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun MoodScreen(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val db = MoodDatabase.getDatabase(context)
    val moods by db.moodDao().getAllMoods().collectAsState(initial = emptyList())
    val scope = rememberCoroutineScope()

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text("How do you feel today?", fontSize = 20.sp)
        Spacer(Modifier.height(16.dp))

        Row(
            horizontalArrangement = Arrangement.SpaceEvenly,
            modifier = Modifier.fillMaxWidth()
        ) {
            listOf("😊", "😐", "😢").forEach { emoji ->
                Button(onClick = {
                    scope.launch {
                        db.moodDao().insert(Mood(emoji = emoji))
                    }
                }) {
                    Text(emoji, fontSize = 32.sp)
                }
            }
        }

        Spacer(Modifier.height(32.dp))
        Text("Mood History:", fontSize = 18.sp)
        Spacer(Modifier.height(8.dp))

        LazyColumn {
            items(moods) { mood ->
                MoodItem(mood)
            }
        }
    }
}

@Composable
fun MoodItem(mood: Mood) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(mood.emoji, fontSize = 32.sp)
            Text(
                SimpleDateFormat("MMM dd, HH:mm", Locale.getDefault())
                    .format(Date(mood.timestamp)),
                fontSize = 14.sp
            )
        }
    }
}