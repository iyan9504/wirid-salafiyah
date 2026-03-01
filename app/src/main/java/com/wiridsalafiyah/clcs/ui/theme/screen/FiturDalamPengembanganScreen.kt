package com.wiridsalafiyah.clcs.ui.screen

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.wiridsalafiyah.clcs.R
import com.wiridsalafiyah.clcs.ui.theme.Poppins

@Composable
fun FiturDalamPengembanganScreen() {
    val isDarkMode = isSystemInDarkTheme()
    // Border dinamis: lebih terang di mode terang, sedikit redup di mode gelap agar elegan
    val borderColor = if (isDarkMode) Color.White.copy(alpha = 0.4f) else Color.White.copy(alpha = 0.6f)

    var visible by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        visible = true
    }

    Box(modifier = Modifier.fillMaxSize()) {
        // Background dengan blur
        Image(
            painter = painterResource(id = R.drawable.background_pattern),
            contentDescription = null,
            modifier = Modifier
                .fillMaxSize()
                .blur(8.dp),
            contentScale = ContentScale.Crop
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp)
        ) {
            Spacer(modifier = Modifier.weight(1f))

            AnimatedVisibility(
                visible = visible,
                enter = fadeIn(tween(800))
            ) {
                val shape = RoundedCornerShape(32.dp)

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        // MENGHILANGKAN KOTAK: Background transparan sesuai permintaan
                        .background(Color.Transparent, shape)
                        .border(
                            BorderStroke(2.dp, borderColor),
                            shape
                        )
                        .padding(vertical = 40.dp, horizontal = 24.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.ic_development),
                            contentDescription = null,
                            modifier = Modifier.size(100.dp)
                        )

                        Spacer(modifier = Modifier.height(24.dp))

                        Text(
                            text = "Fitur Dalam Pengembangan",
                            style = MaterialTheme.typography.headlineSmall,
                            fontFamily = Poppins,
                            fontWeight = FontWeight.Bold,
                            color = Color.White,
                            textAlign = TextAlign.Center
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        Text(
                            text = "InsyaAllah fitur akan diselesaikan secara bertahap oleh tim IKSAS Batang.",
                            style = MaterialTheme.typography.bodyMedium,
                            fontFamily = Poppins,
                            color = Color.White.copy(alpha = 0.8f),
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            // Footer dengan Poppins
            Text(
                text = "Powered by IKSAS Batang",
                modifier = Modifier
                    .fillMaxWidth()
                    .navigationBarsPadding()
                    .padding(bottom = 24.dp),
                fontFamily = Poppins,
                fontWeight = FontWeight.Medium,
                color = Color.White.copy(alpha = 0.6f),
                style = MaterialTheme.typography.bodySmall,
                textAlign = TextAlign.Center
            )
        }
    }
}
