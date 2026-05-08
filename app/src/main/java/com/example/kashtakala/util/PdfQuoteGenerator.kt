package com.example.kashtakala.util

import android.content.Context
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.pdf.PdfDocument
import com.example.kashtakala.data.local.entity.QuoteEntity
import java.io.File
import java.io.FileOutputStream

object PdfQuoteGenerator {
    fun generate(context: Context, quote: QuoteEntity): File {
        val document = PdfDocument()
        val pageInfo = PdfDocument.PageInfo.Builder(595, 842, 1).create()
        val page = document.startPage(pageInfo)
        val canvas: Canvas = page.canvas
        val paint = Paint()

        // Header
        paint.textSize = 24f
        canvas.drawText("Kashta-Kala Quote", 50f, 50f, paint)
        
        paint.textSize = 14f
        canvas.drawText("Shop: ${quote.shopName}", 50f, 80f, paint)
        canvas.drawText("Carpenter: ${quote.carpenterName}", 50f, 100f, paint)
        canvas.drawText("Date: ${java.text.SimpleDateFormat("dd/MM/yyyy").format(quote.createdAt)}", 400f, 100f, paint)

        // Details
        canvas.drawText("Furniture: ${quote.furnitureType}", 50f, 150f, paint)
        canvas.drawText("Total Amount: ₹${quote.totalCost}", 50f, 180f, paint)

        // Narrative
        val narrativeLines = quote.narrative.chunked(70)
        var y = 220f
        narrativeLines.forEach { line ->
            canvas.drawText(line, 50f, y, paint)
            y += 20f
        }

        document.finishPage(page)
        
        val file = File(context.cacheDir, "Quote_${quote.id}.pdf")
        document.writeTo(FileOutputStream(file))
        document.close()
        
        return file
    }
}
