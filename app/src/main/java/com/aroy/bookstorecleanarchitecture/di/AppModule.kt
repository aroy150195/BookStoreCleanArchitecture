package com.aroy.bookstorecleanarchitecture.di

import com.aroy.bookstorecleanarchitecture.data.network.ApiService
import com.aroy.bookstorecleanarchitecture.data.repo.BookRepoImpl
import com.aroy.bookstorecleanarchitecture.domain.repo.BookRepository
import com.aroy.bookstorecleanarchitecture.domain.use_cases.GetBooksUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

/**
 * Created by Amit Roy on Date : 20/02/26
 */
@InstallIn(SingletonComponent::class)
@Module
object AppModule {

    @Singleton
    @Provides
    fun provideApiService(): ApiService {
        return Retrofit.Builder().baseUrl("https://www.googleapis.com").addConverterFactory(
            GsonConverterFactory.create()
        ).build().create(ApiService::class.java)
    }

    @Singleton
    @Provides
    fun provideBookRepository(apiService: ApiService): BookRepository {
        return BookRepoImpl(apiService)
    }

    @Singleton
    @Provides
    fun provideGetBooksUseCase(bookRepository: BookRepository): GetBooksUseCase {
        return GetBooksUseCase(bookRepository)
    }

}