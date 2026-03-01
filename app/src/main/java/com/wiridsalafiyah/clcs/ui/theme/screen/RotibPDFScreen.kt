package com.wiridsalafiyah.clcs.ui.screen

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext

@Composable
fun RotibPdfScreen(
    pdfName: String
) {

    val context = LocalContext.current
    var isLoading by remember(pdfName) { mutableStateOf(true) }

    Box(modifier = Modifier.fillMaxSize()) {

        PdfRendererView(
            context = context,
            assetName = pdfName,
            modifier = Modifier.fillMaxSize(),
            onRendered = {
                isLoading = false
            }
        )

        if (isLoading) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        }
    }
}
