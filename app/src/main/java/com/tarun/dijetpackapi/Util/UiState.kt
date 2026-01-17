package com.tarun.dijetpackapi.Util

import com.tarun.dijetpackapi.Model.Post

sealed class UiState {
    object Loading : UiState()
    data class Success(val data: List<Post>) : UiState()
    data class Failure(val message: String) : UiState()
}