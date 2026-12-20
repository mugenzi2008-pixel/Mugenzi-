
package com.mugenzi.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MugenziApp()
        }
    }
}

@Composable
fun MugenziApp() {
    var message by remember { mutableStateOf("") }

    val handwritten = FontFamily.Cursive

    MaterialTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFF10131C))
                .padding(20.dp)
        ) {
            Text(
                text = "MUGENZI",
                color = Color.White,
                fontSize = 32.sp,
                fontFamily = handwritten
            )

            Text(
                text = "Umufasha wawe w'ubwenge",
                color = Color.LightGray,
                fontSize = 18.sp,
                fontFamily = handwritten
            )

            Spacer(modifier = Modifier.height(24.dp))

            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Muraho! Ndi MUGENZI.\nTugiye gutangura urugendo rwacu.",
                    color = Color.White,
                    fontSize = 23.sp,
                    fontFamily = handwritten
                )
            }

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                TextField(
                    value = message,
                    onValueChange = { message = it },
                    modifier = Modifier.weight(1f),
                    textStyle = LocalTextStyle.current.copy(
                        fontFamily = handwritten,
                        fontSize = 20.sp
                    ),
                    placeholder = {
                        Text(
                            text = "Andika ubutumwa...",
                            fontFamily = handwritten
                        )
                    },
                    shape = RoundedCornerShape(20.dp),
                    singleLine = true
                )

                Spacer(modifier = Modifier.width(8.dp))

                Button(
                    onClick = { message = "" },
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Text(
                        text = "➤",
                        fontFamily = handwritten,
                        fontSize = 20.sp
                    )
                }
            }
        }
    }
}
