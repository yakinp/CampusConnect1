package com.campusconnect.app.model

data class Announcement(

    val id: String = "",

    val title: String = "",

    val description: String = "",

    val department: String = "",

    val semester: String = "",

    val pinned: Boolean = false,

    val createdBy: String = "",

    val createdAt: Long = System.currentTimeMillis()

)