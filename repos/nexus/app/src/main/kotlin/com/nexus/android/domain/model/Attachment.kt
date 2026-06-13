package com.nexus.android.domain.model

sealed class Attachment {
    data class Image(val uri: String) : Attachment()
    data class Pdf(val uri: String) : Attachment()
    data class Audio(val uri: String) : Attachment()
    data class Text(val uri: String, val content: String) : Attachment()
}

class AttachmentProcessor {
    fun process(uri: String, type: String): Attachment {
        return when {
            type.contains("image") -> Attachment.Image(uri)
            type.contains("pdf") -> Attachment.Pdf(uri)
            type.contains("audio") -> Attachment.Audio(uri)
            else -> Attachment.Text(uri, "")
        }
    }
}
