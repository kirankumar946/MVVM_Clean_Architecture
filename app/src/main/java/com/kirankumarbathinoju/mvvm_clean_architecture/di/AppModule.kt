package com.kirankumarbathinoju.mvvm_clean_architecture.di

import com.kirankumarbathinoju.mvvm_clean_architecture.data.remote.api.ApiService
import com.kirankumarbathinoju.mvvm_clean_architecture.data.repository.PostRepositoryImpl
import com.kirankumarbathinoju.mvvm_clean_architecture.domain.repository.PostRepository
import com.kirankumarbathinoju.mvvm_clean_architecture.domain.usecase.CreatePostUseCase
import com.kirankumarbathinoju.mvvm_clean_architecture.domain.usecase.GetPostsUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideApiService(): ApiService {
        return Retrofit.Builder()
            .baseUrl("https://jsonplaceholder.typicode.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }

    @Provides
    @Singleton
    fun providePostRepository(apiService: ApiService): PostRepository {
        return PostRepositoryImpl(apiService)
    }

    @Provides
    @Singleton
    fun provideGetPostsUseCase(repository: PostRepository): GetPostsUseCase {
        return GetPostsUseCase(repository)
    }

    @Provides
    @Singleton
    fun provideCreatePostUseCase(repository: PostRepository): CreatePostUseCase {
        return CreatePostUseCase(repository)
    }
}