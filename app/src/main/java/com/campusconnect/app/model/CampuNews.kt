package com.campusconnect.app.model

data class CampusNews(

    val id: String = "",

    val title: String = "",

    val description: String = "",

    val department: String = "",

    val createdBy: String = "",

    val createdAt: Long = System.currentTimeMillis(),

    val pinned: Boolean = false

)