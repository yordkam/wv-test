package com.wv.test.feature.main

import androidx.recyclerview.widget.RecyclerView
import com.wv.test.databinding.LayoutRetryLoadItemBinding
import com.wv.test.extension.setOnClickListener

class RetryLoadViewHolder(
    private val binding: LayoutRetryLoadItemBinding,
    private val listener: OnRetryLoadDataListener? = null
) : RecyclerView.ViewHolder(binding.root) {

    fun setData() {
        binding.txtTryAgain.setOnClickListener(1_000L) {
            listener?.onRetryLoadData()
        }
    }

    interface OnRetryLoadDataListener {
        fun onRetryLoadData()
    }
}
