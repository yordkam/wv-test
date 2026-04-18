package com.wv.test.service

import com.google.gson.GsonBuilder
import com.google.gson.Strictness
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

object RetrofitService {

    private const val CONNECT_TIMEOUT_SEC = 20L
    private const val WRITE_TIMEOUT_SEC = 20L
    private const val READ_TIMEOUT_SEC = 20L

    val retrofit: Retrofit
        get() = Retrofit.Builder()
            .addConverterFactory(createGsonConverterFactory())
            .client(createOkHttpClient())
            .baseUrl(JNIProvider.baseUrl)
            .build()

    @JvmStatic
    private fun createGsonConverterFactory(): GsonConverterFactory =
        GsonBuilder().setStrictness(Strictness.LENIENT).create()
            .let { GsonConverterFactory.create(it) }

    @JvmStatic
    private fun createOkHttpClient(): OkHttpClient {
        val client = JNIProvider.okHttpClientBuilder
            .connectTimeout(CONNECT_TIMEOUT_SEC, TimeUnit.SECONDS)
            .writeTimeout(WRITE_TIMEOUT_SEC, TimeUnit.SECONDS)
            .readTimeout(READ_TIMEOUT_SEC, TimeUnit.SECONDS)

        try {
            client.addInterceptor { chain ->
                val request = chain.request()
                    .newBuilder()
                    .build()

                chain.proceed(request)
            }
        } catch (e: Throwable) {
            e.printStackTrace()
        }

        return client.build()
    }
}
