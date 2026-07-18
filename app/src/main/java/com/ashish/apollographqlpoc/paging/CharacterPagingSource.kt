//package com.ashish.apollographqlpoc.paging
//
//import androidx.paging.PagingSource
//import androidx.paging.PagingState
//import com.ashish.apollographqlpoc.GetCharactersQuery
//import com.ashish.apollographqlpoc.repository.RickMortyRepository
//import jakarta.inject.Inject
//
//class CharacterPagingSource @Inject constructor(
//    private val rickMortyRepository: RickMortyRepository
//) : PagingSource<Int, GetCharactersQuery.Result>(){
//
//    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, GetCharactersQuery.Result> {
//        val page = params.key ?: 1
//
//        return try{
//            val response = rickMortyRepository.getCharacters(page)
//
//            if (response.hasErrors()){
//                val errorMessage = response.errors?.firstOrNull()?.message ?: "Unknown error"
//                return LoadResult.Error(Exception(errorMessage))
//            }
//
//            val data = response.data?.characters?.results?.filterNotNull() ?: emptyList()
//
//            val nextPage = response.data
//                ?.characters
//                ?.info
//                ?.next
//
//            LoadResult.Page(
//                data = data,
//                prevKey = if (page==1) null else page-1,
//                nextKey = nextPage
//            )
//
//        }catch (e: Exception){
//            LoadResult.Error(e)
//        }
//    }
//
//    override fun getRefreshKey(state: PagingState<Int, GetCharactersQuery.Result>): Int? {
//        return state.anchorPosition?.let { position ->
//            val page = state.closestPageToPosition(position)
//            page?.prevKey?.plus(1)?:page?.nextKey?.minus(1)
//        }
//    }
//}