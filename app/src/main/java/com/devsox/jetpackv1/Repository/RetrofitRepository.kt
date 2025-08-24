package com.devsox.jetpackv1.Repository

import com.devsox.jetpackv1.api.RetrofitClient
import retrofit2.Retrofit

class RetrofitRepository {
    suspend fun getCharacters()= RetrofitClient.retrofitService.getCharacters()
}