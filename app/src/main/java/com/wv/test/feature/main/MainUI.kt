package com.wv.test.feature.main

import com.wv.test.model.GetSampleDataResponseModel
import com.wv.test.service.ApiStatus

data class MainUI(
    val isLoading: Boolean,
    val apiStatus: String? = ApiStatus.NONE.alias,
    val contents: List<GetSampleDataResponseModel.ContentShelf>? = null
)