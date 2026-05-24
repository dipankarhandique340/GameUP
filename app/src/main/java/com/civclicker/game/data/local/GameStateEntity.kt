package com.civclicker.game.data.local

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "game_state")
data class GameStateEntity(
    @PrimaryKey val id: Int = 1,
    @ColumnInfo(name = "game_state_json") val gameStateJson: String,
    @ColumnInfo(name = "last_modified") val lastModified: Long = System.currentTimeMillis()
)
