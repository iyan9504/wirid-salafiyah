package com.wiridsalafiyah.clcs.ui.screen

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.wiridsalafiyah.clcs.R
import com.wiridsalafiyah.clcs.ui.theme.Poppins

@Composable
fun HomeScreen(
    onItemClick: (String) -> Unit
) {

    val daftarWirid = remember {
        listOf(
            "Rotib Al-Haddad" to "rotib_al_haddad",
            "Surah Yasin" to "surah_yasin",
            "Tahlil dan Do'a" to "tahlil",
            "Wirdul Lathif" to "wirdul_lathif",
            "Hisb Nashr" to "hisb_nashr",
            "Istighosah" to "istighosah",
            "Shalawat Nariyah" to "shalawat_nariyah",
            "Wirid Subuh" to "wirid_subuh",
            "Wirid Ba'da Sholat" to "wirid_bada_sholat",
            "Kumpulan Do'a" to "kumpulan_doa"
        )
    }

    val haptic = LocalHapticFeedback.current

    Box(modifier = Modifier.fillMaxSize()) {

        // 1. Background Pattern
        Image(
            painter = painterResource(id = R.drawable.background_pattern),
            contentDescription = null,
            modifier = Modifier
                .fillMaxSize()
                .blur(3.dp),
            contentScale = ContentScale.Crop
        )

        // 2. Gradient Overlay dari Bawah ke Atas (Belakang Footer)
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(250.dp) // Tinggi area gradasi
                .align(Alignment.BottomCenter)
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            Color.Transparent,
                            Color.Black.copy(alpha = 0.6f)
                        )
                    )
                )
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .padding(horizontal = 16.dp)
        ) {

            // Title
            Text(
                text = "Wirid Salafiyah",
                style = MaterialTheme.typography.headlineLarge,
                fontFamily = Poppins,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                modifier = Modifier.padding(top = 16.dp)
            )

            Spacer(modifier = Modifier.height(14.dp))

            // Grid Items
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier.weight(1f)
            ) {
                items(daftarWirid, key = { it.second }) { item ->
                    HomeCard(
                        title = item.first,
                        onClick = {
                            haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                            onItemClick(item.second)
                        }
                    )
                }
            }

            // Footer Section
            Footer()
        }
    }
}

@Composable
private fun HomeCard(
    title: String,
    onClick: () -> Unit
) {
    var pressed by remember { mutableStateOf(false) }

    val scale by animateFloatAsState(
        targetValue = if (pressed) 0.95f else 1f,
        animationSpec = tween(100),
        label = "scale"
    )

    val shape = RoundedCornerShape(22.dp)

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(155.dp)
            .scale(scale)
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null
            ) {
                pressed = true
                onClick()
                pressed = false
            }
            // Menggunakan background transparan tipis agar tidak blur di perangkat
            .background(Color.White.copy(alpha = 0.12f), shape)
            .border(
                BorderStroke(1.5.dp, Color.White.copy(alpha = 0.2f)),
                shape
            )
            .padding(12.dp),
        contentAlignment = Alignment.Center
    ) {

        Column(horizontalAlignment = Alignment.CenterHorizontally) {

            Icon(
                painter = painterResource(id = R.drawable.ic_card_homescreen),
                contentDescription = null,
                tint = Color.Unspecified,
                modifier = Modifier.size(80.dp)
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                fontFamily = Poppins,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                textAlign = TextAlign.Center,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun Footer() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            // Menambahkan gradasi transparan dari bawah ke atas
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        Color.Transparent,           // Atas transparan
                        Color.Black.copy(alpha = 0.7f) // Bawah gelap (solid)
                    )
                )
            )
            .navigationBarsPadding()
            .padding(bottom = 24.dp, top = 24.dp), // Padding top ditambah agar gradasi terlihat luas
        contentAlignment = Alignment.Center
    ) {
        // Bar Glassmorphism
        Box(
            modifier = Modifier
                .background(
                    color = Color.White.copy(alpha = 0.12f),
                    shape = RoundedCornerShape(50.dp)
                )
                .border(
                    BorderStroke(1.dp, Color.White.copy(alpha = 0.2f)),
                    shape = RoundedCornerShape(50.dp)
                )
                .padding(horizontal = 24.dp, vertical = 8.dp)
        ) {
            Text(
                text = "Powered by IKSAS Batang | v 1.1.0",
                color = Color.White.copy(alpha = 0.9f),
                style = MaterialTheme.typography.bodySmall,
                fontFamily = Poppins,
                fontWeight = FontWeight.Medium
            )
        }
    }
}
