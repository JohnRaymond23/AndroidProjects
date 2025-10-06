package com.example.androidmaster.heroapp

import com.google.gson.annotations.SerializedName

data class HeroDataResponse (
    @SerializedName("response") val response:String,
    @SerializedName("results") val heroes: List<heroItemResponse>
)


data class heroItemResponse(
    @SerializedName("id") val heroId:String,
    @SerializedName("name") val name:String,
    @SerializedName("image") val heroImage:HeroImageResponse
)

data class HeroImageResponse(
    @SerializedName("url") val url:String
)
