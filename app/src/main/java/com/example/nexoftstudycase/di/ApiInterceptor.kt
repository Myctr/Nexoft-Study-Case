package com.example.nexoftstudycase.di

import com.example.nexoftstudycase.BuildConfig
import okhttp3.Interceptor
import okhttp3.Response
import javax.inject.Inject

class ApiInterceptor @Inject constructor() : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val currentRequest = chain.request().newBuilder()
        currentRequest.addHeader("ApiKey", BuildConfig.API_KEY)
        return chain.proceed(currentRequest.build())
    }
}