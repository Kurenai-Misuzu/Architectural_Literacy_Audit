package com.example.week4.repository_room_refactor.data

import kotlinx.coroutines.flow.Flow

class SnsPostRepositoryInterfaceImpl(private val snsPostDao: SNSPostDAO) : SNSPostRepositoryInterface {
    override suspend fun insertPost(post: SNSPost) {
        snsPostDao.insertPost(post)
    }
    override suspend fun updatePost(post: SNSPost) {
        snsPostDao.updatePost(post)
    }
    override suspend fun deletePost(post: SNSPost) {
        snsPostDao.deletePost(post)
    }
    override fun getAllPosts(): Flow<List<SNSPost>> {
        return snsPostDao.getAllPosts()
    }
}