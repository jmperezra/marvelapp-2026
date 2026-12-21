package edu.iesam.marvelapp.features.superheroes.di

import android.content.Context
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import edu.iesam.marvelapp.core.cache.AppCache
import edu.iesam.marvelapp.core.cache.AppCacheTTL
import edu.iesam.marvelapp.core.serialization.GsonJsonSerializer
import edu.iesam.marvelapp.core.serialization.JsonSerializer
import edu.iesam.marvelapp.core.time.AppTime
import edu.iesam.marvelapp.features.superheroes.data.SuperHeroDataRepository
import edu.iesam.marvelapp.features.superheroes.data.local.xml.SuperHeroXmlLocalDataSource
import edu.iesam.marvelapp.features.superheroes.data.remote.SuperHeroApiRemoteDataSource
import edu.iesam.marvelapp.features.superheroes.data.remote.SuperHeroApiService
import edu.iesam.marvelapp.features.superheroes.domain.SuperHero
import edu.iesam.marvelapp.features.superheroes.domain.SuperHeroRepository
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object SuperHeroModule {

    @Provides
    @Singleton
    fun provideSuperHeroApiService(retrofit: Retrofit): SuperHeroApiService =
        retrofit.create(SuperHeroApiService::class.java)

    @Provides
    fun provideSuperHeroSerializer(): JsonSerializer<List<SuperHero>> {
        return GsonJsonSerializer.create()
    }

    @Provides
    fun provideSuperHeroAppCache(@ApplicationContext context: Context, appTime: AppTime): AppCache {
        return AppCacheTTL(context, appTime)
    }

    @Provides
    fun provideSuperHeroRepository(
        xmlLocalDataSource: SuperHeroXmlLocalDataSource,
        apiRemoteDataSource: SuperHeroApiRemoteDataSource
    ): SuperHeroRepository {
        return SuperHeroDataRepository(xmlLocalDataSource, apiRemoteDataSource)
    }
}