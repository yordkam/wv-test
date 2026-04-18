package com.wv.test.feature.singlecard

import androidx.recyclerview.widget.RecyclerView
import com.wv.test.databinding.LayoutSingleCardItemBinding
import com.wv.test.extension.loadImage
import com.wv.test.model.GetSampleDataResponseModel

class SingleCardItemViewHolder(
    private val binding: LayoutSingleCardItemBinding
) : RecyclerView.ViewHolder(binding.root) {

    fun setData(data: GetSampleDataResponseModel.ContentShelf) {
        binding.apply {
            txtTitle.text = data.title ?: ""
            txtSubtitle.text = data.subTitle ?: ""
            imgCover.loadImage(data.coverUrl)
        }
    }
}
