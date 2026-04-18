package com.wv.test.feature.banner

import androidx.recyclerview.widget.RecyclerView
import com.wv.test.databinding.LayoutBannerImageItemBinding
import com.wv.test.extension.loadImage
import com.wv.test.model.GetSampleDataResponseModel

class BannerImageViewHolder(
    private val binding: LayoutBannerImageItemBinding
) : RecyclerView.ViewHolder(binding.root) {

    fun setData(data: GetSampleDataResponseModel.ContentShelf.Item?) {
        binding.apply {
            imgBanner.loadImage(data?.coverUrl)
        }
    }
}