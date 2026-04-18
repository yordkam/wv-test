package com.wv.test.service

import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor

object JNIProvider {

    init {
        System.loadLibrary("native-lib")
    }

    val okHttpClientBuilder: OkHttpClient.Builder
        get() = OkHttpClient.Builder().apply {
            val bodyLogging = HttpLoggingInterceptor()

            /* when use body level
               cause to call request body writeTo() twice
            */
            bodyLogging.level = HttpLoggingInterceptor.Level.BODY
            this.addNetworkInterceptor(bodyLogging)
        }

    val baseUrl: String
        get() = getApiBaseUrl()

    private external fun getApiBaseUrl(): String

}
