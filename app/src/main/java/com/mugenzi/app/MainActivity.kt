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
import androidx.compose.ui.text.font.Font // NSHYA
import androidx.compose.ui.text.font.FontFamily // NSHYA
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// NSHYA: font ya app yose
val CaveatFont = FontFamily(Font(R.font.caveat_regular))

// NSHYA: Typography ikoresha Caveat mu mitwe yose y'inyandiko
private val base = Typography()
val MugenziTypography = Typography(
    displayLarge = base.displayLarge.copy(fontFamily = CaveatFont),
    displayMedium = base.displayMedium.copy(fontFamily = CaveatFont),
    displaySmall = base.displaySmall.copy(fontFamily = CaveatFont),
    headlineLarge = base.headlineLarge.copy(fontFamily = CaveatFont),
    headlineMedium = base.headlineMedium.copy(fontFamily = CaveatFont),
    headlineSmall = base.headlineSmall.copy(fontFamily = CaveatFont),
    titleLarge = base.titleLarge.copy(fontFamily = CaveatFont),
    titleMedium = base.titleMedium.copy(fontFamily = CaveatFont),
    titleSmall = base.titleSmall.copy(fontFamily = CaveatFont),
    bodyLarge = base.bodyLarge.copy(fontFamily = CaveatFont),
    bodyMedium = base.bodyMedium.copy(fontFamily = CaveatFont),
    bodySmall = base.bodySmall.copy(fontFamily = CaveatFont),
    labelLarge = base.labelLarge.copy(fontFamily = CaveatFont),
    labelMedium = base.labelMedium.copy(fontFamily = CaveatFont),
    labelSmall = base.labelSmall.copy(fontFamily = CaveatFont)
)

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

    MaterialTheme(typography = MugenziTypography) { // NSHYA: typography
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFF10131C))
                .padding(20.dp)
        ) {
            Text(
                text = "MUGENZI",
                color = Color.White,
                fontSize = 28.sp
            )

            Text(
                text = "Umufasha wawe w'ubwenge",
                color = Color.LightGray,
                fontSize = 14.sp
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
                    fontSize = 18.sp
                )
            }

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                TextField(
                    value = message,
                    onValueChange = { message = it },
                    modifier = Modifier.weight(1f),
                    placeholder = { Text("Andika ubutumwa...") },
                    shape = RoundedCornerShape(20.dp),
                    singleLine = true
                )

                Spacer(modifier = Modifier.width(8.dp))

                Button(
                    onClick = { message = "" },
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Text("➤")
                }
            }
        }
    }
}
