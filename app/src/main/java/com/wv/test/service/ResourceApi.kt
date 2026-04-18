package com.wv.test.service

import com.wv.test.model.GetSampleDataResponseModel
import com.wv.test.model.ResponseModel
import retrofit2.Response
import retrofit2.http.GET

interface ResourceApi {

    @GET("resource/data.json")
    suspend fun getSampleData(
    ): Response<ResponseModel<GetSampleDataResponseModel>>
}

val resourceService: ResourceApi
    get() = RetrofitService.retrofit.create(ResourceApi::class.java)
