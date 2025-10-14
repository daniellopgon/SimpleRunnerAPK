package com.example.simplerunnerapk.di

import android.content.Context
import androidx.room.Room
import com.example.simplerunnerapk.config.GameConstants
import com.example.simplerunnerapk.data.local.AppDatabase
import com.example.simplerunnerapk.data.local.ScoreDao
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
    fun provideDatabase(@ApplicationContext context: Context): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            GameConstants.DATABASE_NAME
        ).build()
    }

    @Provides
    @Singleton
    fun provideScoreDao(db: AppDatabase): ScoreDao {
        return db.scoreDao()
    }
}