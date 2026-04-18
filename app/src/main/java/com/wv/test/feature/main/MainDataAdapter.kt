package com.wv.test.feature.main

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.wv.test.feature.main.RetryLoadViewHolder
import com.wv.test.databinding.LayoutBannerItemBinding
import com.wv.test.databinding.LayoutCarouselItemBinding
import com.wv.test.databinding.LayoutRetryLoadItemBinding
import com.wv.test.databinding.LayoutSingleCardItemBinding
import com.wv.test.feature.banner.BannerItemViewHolder
import com.wv.test.feature.carousel.CarouselViewHolder
import com.wv.test.feature.singlecard.SingleCardItemViewHolder
import com.wv.test.model.GetSampleDataResponseModel

class MainDataAdapter(
    private val retryLoadDataListener: RetryLoadViewHolder.OnRetryLoadDataListener? = null
) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    companion object {
        const val BANNER = 0
        const val EVENT_SINGLE_CARD = 1
        const val CAROUSEL = 2
        const val NO_RESULT = 3
    }

    enum class AdapterState {
        NORMAL, RETRY
    }

    private var adapterState = AdapterState.NORMAL
    private val sourceItems = mutableListOf<GetSampleDataResponseModel.ContentShelf>()

    override fun getItemCount(): Int = when (adapterState) {
        AdapterState.RETRY -> 1
        else -> sourceItems.size
    }

    override fun getItemViewType(position: Int): Int =
        if (adapterState == AdapterState.RETRY) {
            NO_RESULT
        } else {
            when (sourceItems[position].type) {
                "banner_1" -> BANNER
                "carousel" -> CAROUSEL
                else -> EVENT_SINGLE_CARD
            }
        }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        return when (viewType) {
            EVENT_SINGLE_CARD -> {
                val view = LayoutSingleCardItemBinding.inflate(inflater, parent, false)
                SingleCardItemViewHolder(view)
            }

            CAROUSEL -> {
                val view = LayoutCarouselItemBinding.inflate(inflater, parent, false)
                CarouselViewHolder(view)
            }

            BANNER -> {
                val view = LayoutBannerItemBinding.inflate(inflater, parent, false)
                BannerItemViewHolder(view)
            }

            // NO_RESULT
            else -> {
                val view = LayoutRetryLoadItemBinding.inflate(inflater, parent, false)
                RetryLoadViewHolder(view, retryLoadDataListener)
            }
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        when (getItemViewType(position)) {
            EVENT_SINGLE_CARD -> (holder as? SingleCardItemViewHolder)?.setData(sourceItems[position])
            CAROUSEL -> (holder as? CarouselViewHolder)?.setData(sourceItems[position])
            BANNER -> (holder as? BannerItemViewHolder)?.setData(sourceItems[position])

            // NO_RESULT
            else -> (holder as? RetryLoadViewHolder)?.setData()
        }
    }

    @Suppress("NotifyDataSetChanged")
    fun updateItems(newData: List<GetSampleDataResponseModel.ContentShelf>) {
        adapterState = AdapterState.NORMAL
        sourceItems.clear()
        sourceItems.addAll(newData)
        notifyDataSetChanged()
    }

    @Suppress("NotifyDataSetChanged")
    fun appendRetryItem() {
        adapterState = AdapterState.RETRY
        sourceItems.clear()
        notifyDataSetChanged()
    }
}