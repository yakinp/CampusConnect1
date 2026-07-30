package com.campusconnect.app.model

data class Timetable(

    val id: String = "",

    val branch: String = "",

    val semester: String = "",

    val pdfUrl: String = "",

    val fileName: String = "",

    val uploadedBy: String = "",

    val uploadedAt: Long = 0L

)