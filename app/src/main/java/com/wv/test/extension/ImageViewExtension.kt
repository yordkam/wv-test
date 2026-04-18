package com.wv.test.extension

import android.widget.ImageView
import coil.ImageLoader
import coil.decode.SvgDecoder
import coil.request.CachePolicy
import coil.request.ImageRequest
import com.wv.test.R

fun ImageView.loadImage(imageUrl: String?) {
    try {
        val imageLoader = ImageLoader
            .Builder(context)
            .components { add(SvgDecoder.Factory()) }
            .build()

        val request = ImageRequest.Builder(context)
            .listener(
                onError = { _, _ ->
                    scaleType = ImageView.ScaleType.CENTER_INSIDE
                },
                onSuccess = { _, _ ->
                    scaleType = ImageView.ScaleType.CENTER_CROP
                }
            )
            .placeholder(R.drawable.ic_broken_image)
            .error(R.drawable.ic_broken_image)
            .data(imageUrl ?: "")
            .memoryCachePolicy(CachePolicy.ENABLED)
            .target(this)
            .build()

        imageLoader.enqueue(request)

    } catch (e: Throwable) {
        e.printStackTrace()
    }
}
