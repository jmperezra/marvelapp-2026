package edu.iesam.marvelapp.core.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import edu.iesam.marvelapp.core.time.AppTime
import edu.iesam.marvelapp.core.time.LocalAppTime

@Module
@InstallIn(SingletonComponent::class)
object CoreModule {

    @Provides
    fun provideAppTime(): AppTime {
        return LocalAppTime()
    }
}