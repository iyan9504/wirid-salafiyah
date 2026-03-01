package com.wiridsalafiyah.clcs.ui.screen

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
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
fun KumpulanDoaScreen(onDoaClick: (String) -> Unit) {
    val doaList = listOf(
        "Doa Dhuha" to "doa_dhuha",
        "Doa Tahajud" to "doa_tahajud",
        "Doa Qunut Subuh" to "doa_qunut",
        "Doa Setelah Sholat" to "doa_setelah_sholat",
        "Doa Takhtim" to "doa_takhtim",
        "Doa Setelah Adzan" to "doa_setelah_adzan",
        "Sujud Tilawah" to "sujud_tilawah",
        "Sujud Syahwi" to "sujud_syahwi",
        "Doa Ngaji Qur'an" to "doa_ngaji_quran",
        "Qasidah Ngaji" to "qasidah_ngaji",
        "Qasidah Rotib" to "qasidah_rotib",
        "Doa Umum" to "doa_umum"
    )

    Box(modifier = Modifier.fillMaxSize()) {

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
                .padding(16.dp)
        ) {
            Text(
                text = "Kumpulan Do'a",
                style = MaterialTheme.typography.headlineLarge,
                fontFamily = Poppins,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )

            Spacer(modifier = Modifier.height(24.dp))

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier.weight(1f)
            ) {
                items(doaList) { (judul, key) ->
                    val shape = RoundedCornerShape(22.dp)
                    
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable(
                                interactionSource = remember { MutableInteractionSource() },
                                indication = null
                            ) {
                                onDoaClick(key)
                            }
                            // Desain Clean: Tanpa background (Transparent)
                            .background(Color.Transparent, shape)
                            .border(
                                BorderStroke(2.dp, Color.White.copy(alpha = 0.5f)),
                                shape
                            )
                            .padding(20.dp)
                    ) {
                        Text(
                            text = judul,
                            style = MaterialTheme.typography.titleMedium,
                            fontFamily = Poppins,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                }
            }
            

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)
                    .navigationBarsPadding(),
                contentAlignment = Alignment.Center
            ) {
                Box(
                    modifier = Modifier
                        .background(
                            color = Color.White.copy(alpha = 0.15f),
                            shape = RoundedCornerShape(50.dp)
                        )
                        .border(
                            BorderStroke(1.dp, Color.White.copy(alpha = 0.3f)),
                            shape = RoundedCornerShape(50.dp)
                        )
                        .padding(horizontal = 24.dp, vertical = 8.dp)
                ) {
                    Text(
                        text = "Powered by IKSAS Batang",
                        color = Color.White.copy(alpha = 0.9f),
                        fontFamily = Poppins,
                        style = MaterialTheme.typography.bodySmall,
                        textAlign = TextAlign.Center
                    )
                }
            }
        }
    }
}
