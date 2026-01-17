package com.tarun.dijetpackapi.API

import com.tarun.dijetpackapi.Model.Post
import com.tarun.dijetpackapi.Util.ApiEndPoints
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.POST

interface ApiInterface {

    @GET(ApiEndPoints.POSTS)
    suspend fun getPosts(): Response<List<Post>>

}
