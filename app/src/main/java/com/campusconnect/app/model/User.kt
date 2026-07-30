package com.campusconnect.app.model

data class User(

    val uid: String = "",

    val name: String = "",

    val email: String = "",

    val role: String = "",

    val branch: String = "",

    val semester: String = "",

    val rollNo: String = "",

    val phone: String = "",

    val profileCompleted: Boolean = false,

    val photoUrl: String = "",

    val createdAt: Long = System.currentTimeMillis()

)