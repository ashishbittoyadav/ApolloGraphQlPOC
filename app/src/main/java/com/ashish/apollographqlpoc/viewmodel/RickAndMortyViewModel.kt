package com.ashish.apollographqlpoc.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ashish.apollographqlpoc.GetCharactersQuery
import com.ashish.apollographqlpoc.GetEpisodesQuery
import com.ashish.apollographqlpoc.repository.RickMortyRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class ApiResponse{
    data class Characters(val data: List<GetCharactersQuery.Result?>?): ApiResponse()
    data class Episodes(val data: GetEpisodesQuery.Data): ApiResponse()
}
sealed class UiState{
    object Loading: UiState()
//    data class Success(val data: GetCharactersQuery.Data): UiState()
    data class Success(val data: ApiResponse): UiState()
    data class Error(val message: String): UiState()
}

sealed class UiEvent{
    data class GetCharacters(val page: Int): UiEvent()
    data class GetEpisodes(val page: Int): UiEvent()
}

@HiltViewModel
class RickAndMortyViewModel @Inject constructor(private val rickMortyRepository: RickMortyRepository) : ViewModel() {

    private val _eventFlow = MutableSharedFlow<UiEvent>()
    val eventFlow = _eventFlow.asSharedFlow()
    private val _uiState = MutableStateFlow<UiState>(UiState.Loading)
    val uiState: StateFlow<UiState> = _uiState.asStateFlow()

    init {
        getCharacters(1)
    }

    fun getCharacters(page: Int){
        viewModelScope.launch {
            _uiState.emit(UiState.Loading)
            rickMortyRepository.getCharacters(page)
                .let { it ->
                    if (it.hasErrors()) {
                        _uiState.emit(UiState.Error(it.errors?.firstOrNull()?.message?:"Something went wrong"))
                    } else {
                        it.data.let { data ->
                            if (data!=null){
                                _uiState.emit(UiState.Success(ApiResponse.Characters(data.characters?.results)))
                            }else{
                                _uiState.emit(UiState.Error("no data found...!!!"))
                            }
                        }
                    }
                }
        }
    }

    fun getEpisodes(page: Int){
        viewModelScope.launch {
            _uiState.emit(UiState.Loading)
            rickMortyRepository.getEpisodes(page)
                .let { it ->
                    if (it.hasErrors()) {
                        _uiState.emit(UiState.Error(it.errors?.firstOrNull()?.message?:"Something went wrong"))
                    } else {
                        it.data.let { data ->
                            if (data!=null){
                                _uiState.emit(UiState.Success(ApiResponse.Episodes(data)))
                            }else{
                                _uiState.emit(UiState.Error("no data found...!!!"))
                            }
                        }
                    }
                }
        }
    }

}