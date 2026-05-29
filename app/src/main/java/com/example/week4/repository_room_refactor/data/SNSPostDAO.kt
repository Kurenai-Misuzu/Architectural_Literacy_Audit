package com.example.week4.repository_room_refactor.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface SNSPostDAO {
    @Insert
    suspend fun insertPost(post: SNSPost)

    @Update
    suspend fun updatePost(post: SNSPost)

    @Delete
    suspend fun deletePost(post: SNSPost)

    @Query("SELECT * FROM sns_posts")
    fun getAllPosts(): Flow<List<SNSPost>>
}