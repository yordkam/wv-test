package com.wv.test.feature.carousel

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.wv.test.feature.carousel.CarouselImageItemViewHolder
import com.wv.test.databinding.LayoutCarouselImageItemBinding
import com.wv.test.model.GetSampleDataResponseModel

class CarouselAdapter(
    private val data: List<GetSampleDataResponseModel.ContentShelf.Item>? = null
) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    override fun getItemCount(): Int = data?.size ?: 0

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        val view = LayoutCarouselImageItemBinding.inflate(inflater, parent, false)
        return CarouselImageItemViewHolder(view)
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val imageUrl = data?.getOrNull(position)?.coverUrl
        (holder as? CarouselImageItemViewHolder)?.setData(imageUrl)
    }
}