package com.wv.test.feature.carousel

import androidx.recyclerview.widget.RecyclerView
import com.wv.test.databinding.LayoutCarouselImageItemBinding
import com.wv.test.extension.loadImage

class CarouselImageItemViewHolder(
    private val binding: LayoutCarouselImageItemBinding
) : RecyclerView.ViewHolder(binding.root) {

    fun setData(imageUrl: String? = null) {
        binding.carouselImage.loadImage(imageUrl)
    }
}