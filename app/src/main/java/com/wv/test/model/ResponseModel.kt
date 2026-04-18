package com.wv.test.model

import android.os.Parcelable
import com.google.gson.annotations.SerializedName
import kotlinx.parcelize.Parcelize

@Parcelize
data class ResponseModel<T : Parcelable>(
    @SerializedName("status")
    var status: String? = null,
    @SerializedName("code")
    var code: Int? = null,
    @SerializedName("message")
    var message: String? = null,
    @SerializedName("responseObject")
    var data: T? = null
) : Parcelable
