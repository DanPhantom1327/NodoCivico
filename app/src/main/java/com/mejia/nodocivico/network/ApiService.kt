package com.mejia.nodocivico.network

import com.mejia.nodocivico.model.PostResponse
import retrofit2.http.GET

interface ApiService {

    @GET("posts")
    suspend fun getPosts(): List<PostResponse>

}