package com.example.week4.repository_room_refactor.data

import kotlinx.coroutines.flow.Flow

interface SNSPostRepositoryInterface {

    suspend fun insertPost(post: SNSPost)
    suspend fun updatePost(post: SNSPost)
    suspend fun deletePost(post: SNSPost)
    fun getAllPosts(): Flow<List<SNSPost>>
}