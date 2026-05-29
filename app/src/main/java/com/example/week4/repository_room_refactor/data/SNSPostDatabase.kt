package com.example.week4.repository_room_refactor.data

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [SNSPost::class], version = 1, exportSchema = false)
abstract class SnsPostDatabase : RoomDatabase() {
    abstract fun snsPostDao(): SNSPostDAO
}