package com.tph.mediacontentapps.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "bookmarks")
data class BookmarkEntity(
    @PrimaryKey val storyId: Int,
    val title: String,
    val category: String,
    val description: String,
    val imageColor: String
)