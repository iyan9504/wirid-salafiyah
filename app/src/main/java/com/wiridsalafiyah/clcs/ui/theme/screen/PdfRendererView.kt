package com.wiridsalafiyah.clcs.ui.screen

import android.content.Context
import android.graphics.Bitmap
import android.graphics.pdf.PdfRenderer
import android.os.ParcelFileDescriptor
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File
import kotlin.math.roundToInt

@Composable
fun PdfRendererView(
    context: Context,
    assetName: String,
    modifier: Modifier = Modifier,
    onRendered: () -> Unit = {}
) {

    val bitmaps = remember { mutableStateListOf<Bitmap>() }
    val configuration = LocalConfiguration.current

    val screenWidthPx = configuration.screenWidthDp *
            context.resources.displayMetrics.density

    LaunchedEffect(assetName) {

        bitmaps.clear()

        withContext(Dispatchers.IO) {

            val file = File(context.cacheDir, assetName)
            context.assets.open(assetName).use { input ->
                file.outputStream().use { output ->
                    input.copyTo(output)
                }
            }

            val fileDescriptor = ParcelFileDescriptor.open(
                file,
                ParcelFileDescriptor.MODE_READ_ONLY
            )

            val renderer = PdfRenderer(fileDescriptor)

            for (i in 0 until renderer.pageCount) {

                val page = renderer.openPage(i)

                val scale = screenWidthPx / page.width
                val newWidth = screenWidthPx.roundToInt()
                val newHeight = (page.height * scale).roundToInt()

                val bitmap = Bitmap.createBitmap(
                    newWidth,
                    newHeight,
                    Bitmap.Config.ARGB_8888
                )

                page.render(
                    bitmap,
                    null,
                    null,
                    PdfRenderer.Page.RENDER_MODE_FOR_DISPLAY
                )

                page.close()

                withContext(Dispatchers.Main) {
                    bitmaps.add(bitmap)

                    if (i == 0) {
                        onRendered() // setelah halaman pertama tampil
                    }
                }
            }

            renderer.close()
            fileDescriptor.close()
        }
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(8.dp)
    ) {
        itemsIndexed(bitmaps) { _, bitmap ->
            Image(
                bitmap = bitmap.asImageBitmap(),
                contentDescription = null,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 12.dp)
            )
        }
    }

    DisposableEffect(Unit) {
        onDispose {
            bitmaps.forEach { it.recycle() }
            bitmaps.clear()
        }
    }
}
