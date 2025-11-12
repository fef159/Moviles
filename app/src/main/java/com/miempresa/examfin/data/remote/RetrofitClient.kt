package com.miempresa.examfin.data.remote


import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory


object RetrofitClient {
    private const val BASE_URL = "https://6914264cf34a2ff1170e6046.mockapi.io/"

    val apiService: CursoApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(CursoApiService::class.java)
    }
}