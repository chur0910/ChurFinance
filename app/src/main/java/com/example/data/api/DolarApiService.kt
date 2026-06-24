package com.example.data.api

import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import retrofit2.http.GET
import java.util.concurrent.TimeUnit

interface DolarApiService {
    @GET("v1/dolares")
    suspend fun getAllDolares(): List<DolarResponse>

    @GET("v1/dolares/bcv")
    suspend fun getBcv(): DolarResponse

    @GET("v1/dolares/binance")
    suspend fun getBinance(): DolarResponse

    companion object {
        private const val BASE_URL = "https://ve.dolarapi.com/"

        fun create(): DolarApiService {
            val loggingInterceptor = HttpLoggingInterceptor().apply {
                level = HttpLoggingInterceptor.Level.BODY
            }

            val okHttpClient = OkHttpClient.Builder()
                .addInterceptor(loggingInterceptor)
                .connectTimeout(15, TimeUnit.SECONDS)
                .readTimeout(15, TimeUnit.SECONDS)
                .build()

            return Retrofit.Builder()
                .baseUrl(BASE_URL)
                .client(okHttpClient)
                .addConverterFactory(MoshiConverterFactory.create())
                .build()
                .create(DolarApiService::class.java)
        }
    }
}
