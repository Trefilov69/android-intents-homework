package com.example.kotlin_2

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.kotlin_2.ui.theme.Kotlin_2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Kotlin_2Theme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    MainScreen(
                        onOpenSecond = { text ->
                            if (text.isBlank()) {
                                Toast.makeText(
                                    this,
                                    "Введите текст для передачи",
                                    Toast.LENGTH_SHORT
                                ).show()
                            } else {
                                val intent = Intent(this, SecondActivity::class.java)
                                intent.putExtra("extra_text", text)
                                startActivity(intent)
                            }
                        },
                        onCallFriend = { phone ->
                            if (phone.isBlank()) {
                                Toast.makeText(
                                    this,
                                    "Введите номер телефона",
                                    Toast.LENGTH_SHORT
                                ).show()
                            } else {
                                val uri = Uri.parse("tel:$phone")
                                val intent = Intent(Intent.ACTION_DIAL, uri)
                                startActivity(intent)
                            }
                        },
                        onShareText = { text ->
                            if (text.isBlank()) {
                                Toast.makeText(
                                    this,
                                    "Введите текст для отправки",
                                    Toast.LENGTH_SHORT
                                ).show()
                            } else {
                                val sendIntent = Intent(Intent.ACTION_SEND).apply {
                                    type = "text/plain"
                                    putExtra(Intent.EXTRA_TEXT, text)
                                }
                                val chooser =
                                    Intent.createChooser(sendIntent, "Поделиться через…")
                                startActivity(chooser)
                            }
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun MainScreen(
    onOpenSecond: (String) -> Unit,
    onCallFriend: (String) -> Unit,
    onShareText: (String) -> Unit
) {
    var text by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        OutlinedTextField(
            value = text,
            onValueChange = { text = it },
            label = { Text("Введите текст или номер телефона") },
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = { onOpenSecond(text) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Открыть вторую Activity")
        }

        Button(
            onClick = { onCallFriend(text) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Позвонить другу")
        }

        Button(
            onClick = { onShareText(text) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Поделиться текстом")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MainScreenPreview() {
    Kotlin_2Theme {
        MainScreen({}, {}, {})
    }
}
