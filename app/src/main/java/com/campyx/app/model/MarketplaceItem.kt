package com.campusconnect.app.model

data class MarketplaceItem(

    val id: String = "",

    val title: String = "",

    val description: String = "",

    val price: Double = 0.0,

    val category: String = "",

    val imageUrls: List<String> = emptyList(),

    val sellerUid: String = "",

    val sellerName: String = "",

    val department: String = "",

    val semester: String = "",

    val phone: String = "",

    val showPhone: Boolean = false,

    val sold: Boolean = false,

    val createdAt: Long = 0L,

    val views: Int = 0,

    val interestedBuyers: Int = 0,

)