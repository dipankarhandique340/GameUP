package com.civclicker.game.data.local

import androidx.room.TypeConverter
import com.civclicker.game.data.model.Era

class Converters {

    @TypeConverter
    fun fromEra(era: Era): String {
        return era.name
    }

    @TypeConverter
    fun toEra(value: String): Era {
        return Era.valueOf(value)
    }
}
