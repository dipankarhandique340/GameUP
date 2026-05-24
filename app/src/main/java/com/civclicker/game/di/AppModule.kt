package com.civclicker.game.di

import android.content.Context
import androidx.room.Room
import com.civclicker.game.data.local.GameDao
import com.civclicker.game.data.local.GameDatabase
import com.civclicker.game.data.repository.GameRepository
import com.civclicker.game.data.repository.GameRepositoryImpl
import com.google.gson.Gson
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideGson(): Gson {
        return Gson()
    }

    @Provides
    @Singleton
    fun provideGameDatabase(@ApplicationContext context: Context): GameDatabase {
        return Room.databaseBuilder(
            context,
            GameDatabase::class.java,
            "civclicker_database"
        ).build()
    }

    @Provides
    @Singleton
    fun provideGameDao(database: GameDatabase): GameDao {
        return database.gameDao()
    }

    @Provides
    @Singleton
    fun provideGameRepository(
        gameDao: GameDao,
        gson: Gson
    ): GameRepository {
        return GameRepositoryImpl(gameDao, gson)
    }
}
