package com.jarvis.assistant

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            JarvisScreen()
        }
    }
}

@Composable
fun JarvisScreen() {
    var message by remember { mutableStateOf("") }
    var listening by remember { mutableStateOf(false) }
    var response by remember {
        mutableStateOf("All systems initialized. Awaiting your command.")
    }

    val cyan = Color(0xFF00D9FF)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(
                        Color(0xFF020B18),
                        Color(0xFF06182C),
                        Color(0xFF00040A)
                    )
                )
            )
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(35.dp))

        Text(
            text = "J.A.R.V.I.S.",
            color = cyan,
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = "PERSONAL AI ASSISTANT",
            color = Color.LightGray,
            fontSize = 11.sp,
            letterSpacing = 3.sp
        )

        Spacer(modifier = Modifier.height(55.dp))

        Box(
            modifier = Modifier
                .size(190.dp)
                .background(
                    Brush.radialGradient(
                        listOf(
                            Color(0xFF00CFFF),
                            Color(0xFF075080),
                            Color(0xFF06182C)
                        )
                    ),
                    CircleShape
                ),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "J",
                color = Color.White,
                fontSize = 90.sp,
                fontWeight = FontWeight.Light
            )
        }

        Spacer(modifier = Modifier.height(30.dp))

        Text(
            text = if (listening) "LISTENING..." else "SYSTEM ONLINE",
            color = cyan,
            fontSize = 14.sp,
            letterSpacing = 2.sp
        )

        Spacer(modifier = Modifier.height(25.dp))

        Button(
            onClick = { listening = !listening },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF006C9D)
            ),
            shape = CircleShape,
            modifier = Modifier.size(75.dp)
        ) {
            Text(
                text = "MIC",
                color = Color.White,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(35.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFF10263A)
            ),
            shape = RoundedCornerShape(16.dp)
        ) {
            Column(modifier = Modifier.padding(18.dp)) {
                Text(
                    text = "JARVIS",
                    color = cyan,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = response,
                    color = Color.White,
                    fontSize = 14.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(25.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            BasicTextField(
                value = message,
                onValueChange = { message = it },
                modifier = Modifier
                    .weight(1f)
                    .background(
                        Color(0xFF142B40),
                        RoundedCornerShape(12.dp)
                    )
                    .padding(15.dp),
                singleLine = true,
                textStyle = androidx.compose.ui.text.TextStyle(
                    color = Color.White,
                    fontSize = 14.sp
                ),
                decorationBox = { innerTextField ->
                    Box {
                        if (message.isEmpty()) {
                            Text(
                                "Enter a command...",
                                color = Color.Gray
                            )
                        }
                        innerTextField()
                    }
                }
            )

            Spacer(modifier = Modifier.width(8.dp))

            Button(
                onClick = {
                    if (message.isNotBlank()) {
                        response = "Command received: $message"
                        message = ""
                    }
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF007DAF)
                )
            ) {
                Text("SEND")
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        Text(
            text = "JARVIS CORE  |  VERSION 1.0",
            color = Color.Gray,
            fontSize = 10.sp
        )
    }
}
