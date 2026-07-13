package com.campusconnect.app.model

data class Note(

    val id: String = "",

    val title: String = "",

    val subject: String = "",

    val department: String = "",

    val semester: String = "",

    val description: String = "",

    val pdfUrl: String = "",

    val uploadedBy: String = "",

    val uploadedAt: Long = 0L

)