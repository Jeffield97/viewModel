package com.devsox.jetpackv1.api

import com.devsox.jetpackv1.Model.ResponseDTO
import retrofit2.http.GET

interface RetrofitService {

    @GET("/character")
    suspend fun getCharacters(): ResponseDTO
}