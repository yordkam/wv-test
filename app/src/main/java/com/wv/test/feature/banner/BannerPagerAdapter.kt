package com.wv.test.feature.banner

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.wv.test.databinding.LayoutBannerImageItemBinding
import com.wv.test.model.GetSampleDataResponseModel

class BannerPagerAdapter(
    private val data: List<GetSampleDataResponseModel.ContentShelf.Item>? = null
) : RecyclerView.Adapter<BannerImageViewHolder>() {

    override fun getItemCount(): Int = data?.size ?: 0

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BannerImageViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        val view = LayoutBannerImageItemBinding.inflate(inflater, parent, false)
        return BannerImageViewHolder(view)
    }

    override fun onBindViewHolder(holder: BannerImageViewHolder, position: Int) {
        holder.setData(data?.getOrNull(position))
    }
}