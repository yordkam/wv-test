package com.wv.test.feature.carousel

import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.wv.test.databinding.LayoutCarouselItemBinding
import com.wv.test.model.GetSampleDataResponseModel

class CarouselViewHolder(
    private val binding: LayoutCarouselItemBinding
) : RecyclerView.ViewHolder(binding.root) {

    fun setData(data: GetSampleDataResponseModel.ContentShelf) {
        val linearLayoutManager = LinearLayoutManager(itemView.context)
            .apply { orientation = LinearLayoutManager.HORIZONTAL }

        binding.recyclerCarousel.apply {
            layoutManager = linearLayoutManager
            adapter = CarouselAdapter(data.items?.filterNotNull())
        }

        binding.txtHeader.text = data.title ?: ""
    }
}