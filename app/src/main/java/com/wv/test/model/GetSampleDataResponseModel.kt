package com.wv.test.model

import android.os.Parcelable
import com.google.gson.annotations.SerializedName
import kotlinx.parcelize.Parcelize

@Parcelize
data class GetSampleDataResponseModel(
    @SerializedName("contentShelfs")
    val contentShelfs: List<ContentShelf?>?
) : Parcelable {

    @Parcelize
    data class ContentShelf(
        @SerializedName("coverUrl")
        val coverUrl: String?,
        @SerializedName("items")
        val items: List<Item?>?,
        @SerializedName("subTitle")
        val subTitle: String?,
        @SerializedName("title")
        val title: String?,
        @SerializedName("type")
        val type: String?,
        @SerializedName("viewMore")
        val viewMore: ViewMore?
    ) : Parcelable {

        @Parcelize
        data class Item(
            @SerializedName("album")
            val album: String?,
            @SerializedName("artist")
            val artist: String?,
            @SerializedName("conditions")
            val conditions: Int?,
            @SerializedName("contentUrl")
            val contentUrl: String?,
            @SerializedName("coverUrl")
            val coverUrl: String?,
            @SerializedName("id")
            val id: Int?,
            @SerializedName("numOfListener")
            val numOfListener: String?,
            @SerializedName("numOfSong")
            val numOfSong: Int?,
            @SerializedName("statusTag")
            val statusTag: Int?,
            @SerializedName("subTitle")
            val subTitle: String?,
            @SerializedName("title")
            val title: String?,
            @SerializedName("type")
            val type: String?
        ) : Parcelable

        @Parcelize
        data class ViewMore(
            @SerializedName("contentUrl")
            val contentUrl: String?,
            @SerializedName("enabled")
            val enabled: Boolean?
        ) : Parcelable
    }
}