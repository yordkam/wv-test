package com.wv.test.extension

import android.os.Parcelable
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.wv.test.model.ResponseModel
import java.io.Reader

fun <T : Parcelable> Reader.mapApiResponse(): ResponseModel<T>? = try {
    val respType = object : TypeToken<ResponseModel<T>>() {}.type
    Gson().fromJson<ResponseModel<T>>(this, respType)
} catch (e: Throwable) {
    e.printStackTrace()
    null
}
