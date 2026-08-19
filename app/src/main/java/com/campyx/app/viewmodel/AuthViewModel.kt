package com.campyx.app.viewmodel

import androidx.lifecycle.ViewModel

import com.campyx.app.repository.AuthRepository

class AuthViewModel : ViewModel() {

    private val repository = AuthRepository()

    fun login(
        email: String,
        password: String,
        onSuccess: () -> Unit,
        onFailure: (String) -> Unit
    ) {

        repository.login(
            email,
            password,
            onSuccess,
            onFailure
        )

    }

    fun register(
        email: String,
        password: String,
        onSuccess: () -> Unit,
        onFailure: (String) -> Unit
    ) {

        repository.register(
            email,
            password,
            onSuccess,
            onFailure
        )

    }

    fun forgotPassword(
        email: String,
        onSuccess: () -> Unit,
        onFailure: (String) -> Unit
    ) {

        repository.forgotPassword(
            email,
            onSuccess,
            onFailure
        )

    }

    fun getUserRole(
        uid: String,
        onResult: (String?) -> Unit
    ) {

        repository.getUserRole(
            uid,
            onResult
        )

    }

    fun logout() {

        repository.logout()

    }

    fun getCurrentUser() = repository.getCurrentUser()

    fun getStudentDetails(
        uid: String,
        onSuccess: (String, String) -> Unit,
        onFailure: (String) -> Unit
    ) {

        repository.getStudentDetails(
            uid,
            onSuccess,
            onFailure
        )

    }

    fun getCurrentUserDetails(
        onSuccess: (String, String, String) -> Unit,
        onFailure: (String) -> Unit
    ) {

        repository.getCurrentUserDetails(
            onSuccess,
            onFailure
        )

    }
    fun deleteAccount(
        onSuccess: () -> Unit,
        onFailure: (String) -> Unit
    ) {

        repository.deleteAccount(
            onSuccess,
            onFailure
        )

    }
}

