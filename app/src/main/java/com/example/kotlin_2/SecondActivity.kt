package com.example.kotlin_2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.kotlin_2.ui.theme.Kotlin_2Theme

class SecondActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val textFromFirst = intent.getStringExtra("extra_text") ?: "Текст не передан"

        setContent {
            Kotlin_2Theme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    SecondScreen(textFromFirst)
                }
            }
        }
    }
}

@Composable
fun SecondScreen(text: String) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.headlineMedium
        )
    }
}

@Preview(showBackground = true)
@Composable
fun SecondScreenPreview() {
    Kotlin_2Theme {
        SecondScreen("Пример текста")
    }
}
