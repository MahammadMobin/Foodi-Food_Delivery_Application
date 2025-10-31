package com.example.ea.data.api

import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

object RetrofitClient {

    public const val BASE_URL = "https://yxxflhdhjkpbrizggjbj.supabase.co" // Replace with your Supabase URL
    public const val API_KEY = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJzdXBhYmFzZSIsInJlZiI6Inl4eGZsaGRoamtwYnJpemdnamJqIiwicm9sZSI6ImFub24iLCJpYXQiOjE3NDE3MTg2ODgsImV4cCI6MjA1NzI5NDY4OH0.tG6q2KogG6hUU1vS7g19lV0k2Mek-QH5vyW3j5h22y0" // Replace with your Supabase API key

    private val okHttpClient = OkHttpClient.Builder()
        .connectTimeout(30, TimeUnit.SECONDS) // 30 সেকেন্ড টাইমআউট
        .readTimeout(30, TimeUnit.SECONDS)
        .writeTimeout(30, TimeUnit.SECONDS)
        .retryOnConnectionFailure(true) // নেটওয়ার্ক ফেইল হলে রিট্রাই করবে
        .addInterceptor { chain ->
            val request = chain.request().newBuilder()
                .addHeader("Authorization", "Bearer $API_KEY")
                .addHeader("apikey", API_KEY)
                .build()
            chain.proceed(request)
        }
        .build()


    val api: SupabaseApi by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(SupabaseApi::class.java)
    }

    const val AUTH_HEADER = "Bearer $API_KEY"
}
