package com.mugenzi.app

import android.content.Context
import android.content.SharedPreferences
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

val CaveatFont = FontFamily(Font(R.font.caveat_regular))

fun typographyWith(family: FontFamily): Typography {
    val b = Typography()
    return Typography(
        displayLarge = b.displayLarge.copy(fontFamily = family),
        displayMedium = b.displayMedium.copy(fontFamily = family),
        displaySmall = b.displaySmall.copy(fontFamily = family),
        headlineLarge = b.headlineLarge.copy(fontFamily = family),
        headlineMedium = b.headlineMedium.copy(fontFamily = family),
        headlineSmall = b.headlineSmall.copy(fontFamily = family),
        titleLarge = b.titleLarge.copy(fontFamily = family),
        titleMedium = b.titleMedium.copy(fontFamily = family),
        titleSmall = b.titleSmall.copy(fontFamily = family),
        bodyLarge = b.bodyLarge.copy(fontFamily = family),
        bodyMedium = b.bodyMedium.copy(fontFamily = family),
        bodySmall = b.bodySmall.copy(fontFamily = family),
        labelLarge = b.labelLarge.copy(fontFamily = family),
        labelMedium = b.labelMedium.copy(fontFamily = family),
        labelSmall = b.labelSmall.copy(fontFamily = family)
    )
}

val backgroundColors = listOf(
    Color(0xFF10131C), // Ubururu bwijimye
    Color(0xFF000000), // Umukara
    Color(0xFF0F2A1D), // Icyatsi cyijimye
    Color(0xFF2A1033)  // Umuhengeri wijimye
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val prefs = getSharedPreferences("mugenzi_settings", Context.MODE_PRIVATE)
        setContent {
            MugenziApp(prefs)
        }
    }
}

@Composable
fun MugenziApp(prefs: SharedPreferences) {
    var useCaveat by remember { mutableStateOf(prefs.getBoolean("caveat", true)) }
    var textScale by remember { mutableStateOf(prefs.getFloat("scale", 1f)) }
    var bgIndex by remember { mutableStateOf(prefs.getInt("bg", 0)) }
    var showSettings by remember { mutableStateOf(false) }
    var message by remember { mutableStateOf("") }

    val family = if (useCaveat) CaveatFont else FontFamily.Default
    val bg = backgroundColors[bgIndex.coerceIn(0, backgroundColors.lastIndex)]
    val baseDensity = LocalDensity.current

    CompositionLocalProvider(
        LocalDensity provides Density(baseDensity.density, baseDensity.fontScale * textScale)
    ) {
        MaterialTheme(typography = typographyWith(family)) {
            if (showSettings) {
                BackHandler { showSettings = false }
                SettingsScreen(
                    bg = bg,
                    useCaveat = useCaveat,
                    textScale = textScale,
                    bgIndex = bgIndex,
                    onBack = { showSettings = false },
                    onCaveat = {
                        useCaveat = it
                        prefs.edit().putBoolean("caveat", it).apply()
                    },
                    onScale = {
                        textScale = it
                        prefs.edit().putFloat("scale", it).apply()
                    },
                    onBg = {
                        bgIndex = it
                        prefs.edit().putInt("bg", it).apply()
                    }
                )
            } else {
                ChatScreen(
                    bg = bg,
                    message = message,
                    onMessage = { message = it },
                    onSend = { message = "" },
                    onSettings = { showSettings = true }
                )
            }
        }
    }
}

@Composable
fun ChatScreen(
    bg: Color,
    message: String,
    onMessage: (String) -> Unit,
    onSend: () -> Unit,
    onSettings: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(bg)
            .padding(20.dp)
    ) {
        Row(verticalAlignment = Alignment.Top) {
            Column(modifier = Modifier.weight(1f)) {
                Text(text = "MUGENZI", color = Color.White, fontSize = 28.sp)
                Text(
                    text = "Umufasha wawe w'ubwenge",
                    color = Color.LightGray,
                    fontSize = 14.sp
                )
            }
            TextButton(onClick = onSettings) {
                Text("⚙", color = Color.White, fontSize = 24.sp)
            }
        }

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

        Row(verticalAlignment = Alignment.CenterVertically) {
            TextField(
                value = message,
                onValueChange = onMessage,
                modifier = Modifier.weight(1f),
                placeholder = { Text("Andika ubutumwa...") },
                shape = RoundedCornerShape(20.dp),
                singleLine = true
            )

            Spacer(modifier = Modifier.width(8.dp))

            Button(onClick = onSend, shape = RoundedCornerShape(16.dp)) {
                Text("➤")
            }
        }
    }
}

@Composable
fun SettingsScreen(
    bg: Color,
    useCaveat: Boolean,
    textScale: Float,
    bgIndex: Int,
    onBack: () -> Unit,
    onCaveat: (Boolean) -> Unit,
    onScale: (Float) -> Unit,
    onBg: (Int) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(bg)
            .padding(20.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            TextButton(onClick = onBack) {
                Text("← Subira", color = Color.White, fontSize = 18.sp)
            }
        }

        Text("Igenamiterere", color = Color.White, fontSize = 28.sp)

        Spacer(modifier = Modifier.height(24.dp))

        // 1. Font
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(modifier = Modifier.weight(1f)) {
                Text("Inyandiko ya Caveat", color = Color.White, fontSize = 18.sp)
                Text(
                    "Zimya kugira usubire ku nyandiko y'ubusanzwe",
                    color = Color.LightGray,
                    fontSize = 13.sp
                )
            }
            Switch(checked = useCaveat, onCheckedChange = onCaveat)
        }

        Spacer(modifier = Modifier.height(28.dp))

        // 2. Ubunini
        Text("Ubunini bw'inyandiko", color = Color.White, fontSize = 18.sp)
        Slider(
            value = textScale,
            onValueChange = onScale,
            valueRange = 0.8f..1.4f
        )
        Text(
            "Urugero: Muraho! Ndi MUGENZI.",
            color = Color.LightGray,
            fontSize = 16.sp
        )

        Spacer(modifier = Modifier.height(28.dp))

        // 3. Ibara
        Text("Ibara ry'inyuma", color = Color.White, fontSize = 18.sp)
        Spacer(modifier = Modifier.height(12.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            backgroundColors.forEachIndexed { index, color ->
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(color)
                        .border(
                            width = if (index == bgIndex) 3.dp else 1.dp,
                            color = if (index == bgIndex) Color(0xFF9C7BEA) else Color.Gray,
                            shape = CircleShape
                        )
                        .clickable { onBg(index) }
                )
            }
        }
    }
}
