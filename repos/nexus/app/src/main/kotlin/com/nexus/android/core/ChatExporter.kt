package com.nexus.android.core

import android.content.Context
import com.itextpdf.kernel.pdf.PdfDocument
import com.itextpdf.kernel.pdf.PdfWriter
import com.itextpdf.layout.Document
import com.itextpdf.layout.element.Paragraph
import com.nexus.android.data.local.entity.MessageEntity
import dagger.hilt.android.qualifiers.ApplicationContext
import java.io.File
import javax.inject.Inject

class ChatExporter @Inject constructor(
    @ApplicationContext private val context: Context
) {
    fun exportToPdf(messages: List<MessageEntity>, fileName: String): File {
        val file = File(context.getExternalFilesDir(null), "$fileName.pdf")
        val writer = PdfWriter(file)
        val pdf = PdfDocument(writer)
        val document = Document(pdf)

        messages.forEach { msg ->
            document.add(Paragraph("${msg.role.uppercase()}: ${msg.content}"))
            document.add(Paragraph(" "))
        }

        document.close()
        return file
    }

    fun exportToTxt(messages: List<MessageEntity>, fileName: String): File {
        val file = File(context.getExternalFilesDir(null), "$fileName.txt")
        file.writeText(
            messages.joinToString("\n\n") { "${it.role.uppercase()}: ${it.content}" }
        )
        return file
    }
}
