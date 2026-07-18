package com.ashish.apollographqlpoc.di

import com.apollographql.apollo.ApolloClient
import com.apollographql.apollo.network.okHttpClient
import com.ashish.apollographqlpoc.repository.RickMortyRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import jakarta.inject.Singleton
import okhttp3.OkHttpClient

@Module
@InstallIn(SingletonComponent::class)
object ApolloClientProvider {

    @Provides
    @Singleton
    fun provideApolloClient(): ApolloClient {
//        val okHttpClient = OkHttpClient.Builder()
//            .addInterceptor { chain ->
//                val token = "your_token_here" // get from SharedPreferences / DataStore
//
//                val newRequest = chain.request().newBuilder()
//                    .addHeader("Authorization", "Bearer $token")
//                    .build()
//
//                chain.proceed(newRequest)
//            }
//            .build()

        return ApolloClient.Builder()
            .serverUrl("https://rickandmortyapi.com/graphql")
//            .okHttpClient(okHttpClient)
            .build()
    }

    @Provides
    @Singleton
    fun provideCharacterPagingSource(apolloClient: ApolloClient): RickMortyRepository {
        return RickMortyRepository(apolloClient)
    }

}