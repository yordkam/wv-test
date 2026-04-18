package com.wv.test.feature.main

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.wv.test.extension.mapApiResponse
import com.wv.test.model.GetSampleDataResponseModel
import com.wv.test.model.ResponseModel
import com.wv.test.service.ApiStatus
import com.wv.test.service.resourceService
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class MainViewModel : ViewModel() {

    private val _mainUILiveData = MutableLiveData<MainUI?>()
    val mainUILiveData: LiveData<MainUI?>
        get() = _mainUILiveData

    fun loadSampleData() {
        viewModelScope.launch(Dispatchers.IO) {
            _mainUILiveData.postValue(MainUI(isLoading = true))

            var resp = ResponseModel<GetSampleDataResponseModel>()
            try {
                consumeGetCoinsApi()
                    ?.also {
                        resp = it.apply {
                            status = ApiStatus.SUCCESS.alias
                        }
                    } ?: run { resp.status = ApiStatus.FAIL.alias }

            } catch (e: Throwable) {
                e.printStackTrace()
                delay(1_500)
                resp.message = e.message
                resp.status = ApiStatus.FAIL.alias

            } finally {
                MainUI(
                    isLoading = false,
                    apiStatus = resp.status,
                    contents = resp.data?.contentShelfs?.filterNotNull()
                ).also { _mainUILiveData.postValue(it) }
            }
        }
    }

    private suspend fun consumeGetCoinsApi(): ResponseModel<GetSampleDataResponseModel>? {
        resourceService.getSampleData().apply {
            return when {
                isSuccessful -> body()
                else -> errorBody()?.charStream()?.mapApiResponse()
            }
        }
    }
}
