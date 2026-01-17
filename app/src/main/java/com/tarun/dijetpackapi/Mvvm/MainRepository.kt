package com.tarun.dijetpackapi.Mvvm

import com.tarun.dijetpackapi.API.ApiInterface
import javax.inject.Inject

class MainRepository @Inject constructor(
    val apiInterface: ApiInterface
) {
    suspend fun getPosts() = apiInterface.getPosts()
}