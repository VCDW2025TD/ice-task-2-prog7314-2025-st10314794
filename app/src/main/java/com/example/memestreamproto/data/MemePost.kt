package com.example.memestreamproto.data

import androidx.room.Entity

@Entity
data class MemePost(
    val userId: String,
    val imageUrl: String,
    val caption: String,
    val lat: Double?,
    val lng: Double?,
    val timestamp: String
)
