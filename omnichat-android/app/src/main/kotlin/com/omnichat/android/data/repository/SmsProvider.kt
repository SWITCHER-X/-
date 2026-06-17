package com.omnichat.android.data.repository

import android.content.ContentResolver
import android.content.Context
import android.net.Uri
import android.provider.Telephony
import android.telephony.SmsManager
import com.omnichat.android.domain.model.ChatMessage
import com.omnichat.android.domain.model.MessagePlatform
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class SmsProvider(private val context: Context) {

    private val contentResolver: ContentResolver = context.contentResolver

    suspend fun fetchSmsMessages(): List<ChatMessage> = withContext(Dispatchers.IO) {
        val messages = mutableListOf<ChatMessage>()
        val cursor = contentResolver.query(
            Telephony.Sms.CONTENT_URI,
            arrayOf(
                Telephony.Sms._ID,
                Telephony.Sms.THREAD_ID,
                Telephony.Sms.ADDRESS,
                Telephony.Sms.BODY,
                Telephony.Sms.DATE,
                Telephony.Sms.TYPE
            ),
            null,
            null,
            "${Telephony.Sms.DATE} DESC"
        )

        cursor?.use {
            val idIndex = it.getColumnIndex(Telephony.Sms._ID)
            val threadIdIndex = it.getColumnIndex(Telephony.Sms.THREAD_ID)
            val addressIndex = it.getColumnIndex(Telephony.Sms.ADDRESS)
            val bodyIndex = it.getColumnIndex(Telephony.Sms.BODY)
            val dateIndex = it.getColumnIndex(Telephony.Sms.DATE)
            val typeIndex = it.getColumnIndex(Telephony.Sms.TYPE)

            while (it.moveToNext()) {
                val type = it.getInt(typeIndex)
                messages.add(
                    ChatMessage(
                        id = it.getString(idIndex),
                        threadId = it.getString(threadIdIndex),
                        content = it.getString(bodyIndex),
                        timestamp = it.getLong(dateIndex),
                        platform = MessagePlatform.SMS,
                        senderName = it.getString(addressIndex),
                        isFromMe = type == Telephony.Sms.MESSAGE_TYPE_SENT
                    )
                )
            }
        }
        messages
    }

    fun sendSms(phoneNumber: String, message: String) {
        val smsManager = context.getSystemService(SmsManager::class.java)
        smsManager.sendTextMessage(phoneNumber, null, message, null, null)
    }
}
