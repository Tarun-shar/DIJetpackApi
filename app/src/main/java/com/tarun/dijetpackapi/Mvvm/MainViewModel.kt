package com.tarun.dijetpackapi.Mvvm

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tarun.dijetpackapi.Util.UiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    private val mainRepository: MainRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<UiState>(UiState.Loading)
    val uiState: StateFlow<UiState> = _uiState

    fun getPosts() {
        viewModelScope.launch {
            _uiState.value = UiState.Loading
            try {
                val response = mainRepository.getPosts()
                if(response.isSuccessful && response.body() != null){
                    _uiState.value = UiState.Success(response.body()!!)
                }else{
                    _uiState.value = UiState.Failure("Error Code: ${response.code()}")
                }

            } catch (
                e: Exception
            ) {
                _uiState.value = UiState.Failure(e.localizedMessage ?: "Unknown Error")
            }
        }
    }

}