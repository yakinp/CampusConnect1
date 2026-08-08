package com.campusconnect.app.model

data class Admin(

    val uid: String = "",

    val name: String = "",

    val email: String = "",

    val role: String = "admin",

    val adminType: String = "department_admin",

    val branch: String = "",

    val semesterAccess: List<String> = emptyList()

)