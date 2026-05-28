package com.tph.mediacontentapps.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface PlaylistDao {

    @Insert
    suspend fun insertPlaylistItem(item: PlaylistEntity): Long

    @Query("SELECT * FROM playlist_items WHERE userOwnerId = :userId ORDER BY playlistItemId DESC")
    suspend fun getPlaylistForUser(userId: Int): List<PlaylistEntity>
}