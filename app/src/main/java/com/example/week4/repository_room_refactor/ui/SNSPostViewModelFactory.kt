package com.example.week4.repository_room_refactor.ui

import SnsPostViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.week4.repository_room_refactor.data.SNSPostRepositoryInterface
class SnsPostViewModelFactory(
    private val repository: SNSPostRepositoryInterface
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(SnsPostViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return SnsPostViewModel(repository) as T
        }

        throw IllegalArgumentException("Unknown ViewModel class")
    }
}