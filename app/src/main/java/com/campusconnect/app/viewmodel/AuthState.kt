package com.campusconnect.app.viewmodel

sealed class AuthState {

    data object Idle : AuthState()

    data object Loading : AuthState()

    data class Success(
        val role: String
    ) : AuthState()

    data class Error(
        val message: String
    ) : AuthState()

}