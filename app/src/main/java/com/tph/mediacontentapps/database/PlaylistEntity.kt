package com.tph.mediacontentapps.database

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "playlist_items",
    foreignKeys = [
        ForeignKey(
            entity = UserEntity::class,
            parentColumns = ["userId"],
            childColumns = ["userOwnerId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index(value = ["userOwnerId"])]
)
data class PlaylistEntity(
    @PrimaryKey(autoGenerate = true)
    val playlistItemId: Int = 0,
    val userOwnerId: Int,
    val videoUrl: String
)