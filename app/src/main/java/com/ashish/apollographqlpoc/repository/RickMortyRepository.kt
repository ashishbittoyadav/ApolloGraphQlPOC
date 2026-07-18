package com.ashish.apollographqlpoc.repository

import androidx.paging.Pager
import androidx.paging.PagingConfig
import com.apollographql.apollo.ApolloClient
import com.apollographql.apollo.api.ApolloResponse
import com.apollographql.apollo.api.Optional
import com.ashish.apollographqlpoc.GetCharactersQuery
import com.ashish.apollographqlpoc.GetEpisodesQuery
import javax.inject.Inject

class RickMortyRepository @Inject constructor(private val apolloClient: ApolloClient) {

    suspend fun getCharacters(page: Int): ApolloResponse<GetCharactersQuery.Data> {
        return apolloClient.query(GetCharactersQuery(Optional.presentIfNotNull(page))).execute()
    }

    suspend fun getEpisodes(page: Int): ApolloResponse<GetEpisodesQuery.Data> {
        return apolloClient.query(GetEpisodesQuery(Optional.presentIfNotNull(page))).execute()
    }

//    fun getCharactersPager(): Pager<Int, GetCharactersQuery.Result> {
//        return Pager(
//            config = PagingConfig(
//                pageSize = 20,
//                enablePlaceholders = false
//            ),
//            pagingSourceFactory = {
//                CharacterPagingSource(this)
//            }
//        )
//    }

}