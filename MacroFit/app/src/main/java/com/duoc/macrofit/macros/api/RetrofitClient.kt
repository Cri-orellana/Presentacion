package com.duoc.macrofit.macros.api

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import com.duoc.macrofit.usuarios.utils.Constants
object RetrofitClient {
    private const val BASE_URL = "http://10.0.2.2:8080/api/v1/comidasOpen"

    val apiMacros: ApiMacros by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiMacros::class.java)
    }
}