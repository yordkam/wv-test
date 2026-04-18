package com.wv.test.feature.banner

import androidx.recyclerview.widget.RecyclerView
import com.wv.test.feature.banner.BannerPagerAdapter
import com.wv.test.databinding.LayoutBannerItemBinding
import com.wv.test.model.GetSampleDataResponseModel

class BannerItemViewHolder(
    private val binding: LayoutBannerItemBinding
) : RecyclerView.ViewHolder(binding.root) {

    fun setData(data: GetSampleDataResponseModel.ContentShelf) {
        binding.pagerBanner.adapter = BannerPagerAdapter(data.items?.filterNotNull())
        binding.circleIndicator.setViewPager(binding.pagerBanner)
    }
}