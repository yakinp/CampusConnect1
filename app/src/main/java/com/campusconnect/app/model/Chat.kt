package com.campusconnect.app.model

data class Chat(

    val chatId: String = "",

    val buyerUid: String = "",

    val sellerUid: String = "",

    val productId: String = "",

    val productTitle: String = "",

    val productImage: String = "",

    val lastMessage: String = "",

    val lastMessageTime: Long = 0L

)