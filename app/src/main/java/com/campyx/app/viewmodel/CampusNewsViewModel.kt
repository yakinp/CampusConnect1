package com.campusconnect.app.viewmodel

import androidx.lifecycle.ViewModel
import com.campusconnect.app.model.CampusNews
import com.campusconnect.app.repository.CampusNewsRepository

class CampusNewsViewModel : ViewModel() {

    private val repository = CampusNewsRepository()

    fun addNews(
        news: CampusNews,
        onSuccess: () -> Unit,
        onFailure: (String) -> Unit
    ) {
        repository.addNews(
            news,
            onSuccess,
            onFailure
        )
    }

    fun getNews(
        onSuccess: (List<CampusNews>) -> Unit,
        onFailure: (String) -> Unit
    ) {
        repository.getNews(
            onSuccess,
            onFailure
        )
    }

    fun updateNews(
        news: CampusNews,
        onSuccess: () -> Unit,
        onFailure: (String) -> Unit
    ) {
        repository.updateNews(
            news,
            onSuccess,
            onFailure
        )
    }

    fun deleteNews(
        id: String,
        onSuccess: () -> Unit,
        onFailure: (String) -> Unit
    ) {
        repository.deleteNews(
            id,
            onSuccess,
            onFailure
        )
    }

}