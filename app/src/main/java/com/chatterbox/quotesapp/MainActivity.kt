package com.chatterbox.quotesapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.chatterbox.quotesapp.ui.theme.QuotesAppTheme

val quotes = listOf(
    "The secret of getting ahead is getting started. — Mark Twain",
    "Don’t watch the clock; do what it does. Keep going. — Sam Levenson",
    "Discipline is the bridge between goals and accomplishment. — Jim Rohn",
    "Start where you are. Use what you have. Do what you can. — Arthur Ashe",
    "Dream big. Start small. Act now. — Robin Sharma",
    "You will never be free until you free yourself from the prison of your own false thoughts. — Philip Arnold",
    "The wound is the place where the Light enters you. — Rumi",
    "Life is really simple, but we insist on making it complicated. — Confucius",
    "What lies behind us and what lies before us are tiny matters compared to what lies within us. — Ralph Waldo Emerson",
    "Every next level of your life will demand a different you. — Leonardo DiCaprio",
    "Creativity takes courage. — Henri Matisse",
    "Art enables us to find ourselves and lose ourselves at the same time. — Thomas Merton",
    "You can’t use up creativity. The more you use, the more you have. — Maya Angelou",
    "Music expresses that which cannot be said and on which it is impossible to be silent. — Victor Hugo",
    "The role of the artist is to ask the questions, not answer them. — Anton Chekhov",
    "He who has a why to live can bear almost any how. — Friedrich Nietzsche",
    "We suffer more often in imagination than in reality. — Seneca",
    "The unexamined life is not worth living. — Socrates",
    "Man is not worried by real problems so much as by his imagined anxieties about real problems. — Epictetus",
    "We are what we repeatedly do. Excellence, then, is not an act, but a habit. — Aristotle"
)
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            QuotesAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Column(modifier = Modifier.padding(innerPadding),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                    ) {
                        QuotesDisplay()
                    }
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Composable
fun QuotesDisplay() {
    var randomQuote by remember { mutableStateOf(quotes.random()) }
    ElevatedCard(
        shape = MaterialTheme.shapes.large,
        modifier = Modifier.height(300.dp)
            .fillMaxWidth()
            .padding(16.dp),
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = randomQuote,
                style = MaterialTheme.typography.headlineMedium,
                textAlign = TextAlign.Center,
            )
        }
    }

    Spacer(modifier = Modifier.padding(1.dp))

    Button(
        onClick = {
            var newQuote: String
            do {
                newQuote = quotes.random()
            } while (newQuote == randomQuote)
            randomQuote = newQuote
        }
    ) {
        Text(text = "Generate")
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    QuotesAppTheme {
        Greeting("Android")
    }
}