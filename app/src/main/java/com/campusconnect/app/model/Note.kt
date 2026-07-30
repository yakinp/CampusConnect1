package com.campusconnect.app.model

data class Note(

    val id: String = "",

    val title: String = "",

    val subject: String = "",

    val branch: String = "",

    val semester: String = "",

    val description: String = "",

    val pdfUrl: String = "",

    val fileName: String = "",

    val uploadedBy: String = "",

    val uploadedAt: Long = 0L

)