package com.ashish.apollographqlpoc

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.rememberNavController
import androidx.paging.compose.collectAsLazyPagingItems
import com.ashish.apollographqlpoc.screen.CharacterCard
import com.ashish.apollographqlpoc.screen.EpisodeCard
import com.ashish.apollographqlpoc.ui.theme.ApolloGraphQlPOCTheme
import com.ashish.apollographqlpoc.viewmodel.ApiResponse
import com.ashish.apollographqlpoc.viewmodel.RickAndMortyViewModel
import com.ashish.apollographqlpoc.viewmodel.UiState
import dagger.hilt.android.AndroidEntryPoint
@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ApolloGraphQlPOCTheme {
                val viewModel: RickAndMortyViewModel by viewModels()
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    when(val uiState = viewModel.uiState.collectAsState().value){

                        is UiState.Loading -> {
                            CircularProgressIndicator()
                        }

                        is UiState.Success -> {
                            LazyColumn(modifier = Modifier.padding(innerPadding)) {
                                when(val response = uiState.data){
                                    is ApiResponse.Characters -> {
                                        items(key = { data -> data }, count = response.data?.size?:0) { character ->
                                            if(response.data!=null && response.data[character]!=null){
                                                CharacterCard(
                                                    data = response.data[character]!!,
                                                    modifier = Modifier
                                                        .padding(horizontal = innerPadding.calculateTopPadding(), vertical = innerPadding.calculateTopPadding()/2)
                                                )
                                            }else{
                                                Text(text = "no data")
                                            }
                                        }
                                    }
                                    is ApiResponse.Episodes -> {
                                        items(key = { data -> data }, count = response.data.episodes?.results?.size?:0) { character ->
                                            if(response.data.episodes?.results!=null && response.data.episodes.results[character]!=null){
                                                EpisodeCard(
                                                    data = response.data.episodes.results[character]!!,
                                                    modifier = Modifier
                                                        .padding(horizontal = innerPadding.calculateTopPadding(), vertical = innerPadding.calculateTopPadding()/2)
                                                )
                                            }else{
                                                Text(text = "no data")
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        is UiState.Error -> {
                            Text(text = uiState.message)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun NavigationStack(innerPadding: PaddingValues,viewModel: RickAndMortyViewModel) {
    val navigationController = rememberNavController()

    LaunchedEffect(Unit) {

    }
}