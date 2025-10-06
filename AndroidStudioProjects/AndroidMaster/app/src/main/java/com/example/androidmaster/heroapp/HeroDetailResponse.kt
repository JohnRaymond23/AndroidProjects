package com.example.androidmaster.heroapp

import com.google.gson.annotations.SerializedName

data class HeroDetailResponse (
    @SerializedName("name") val name:String,
    @SerializedName("powerstats") val powerstats:PowerStatsResponse,
    @SerializedName("image") val image: HeroImageDetailResponse,
    @SerializedName("biography") val biography: BiographyDetail
)

data class PowerStatsResponse (
    @SerializedName("intelligence") val intelligence:String,
    @SerializedName("strength") val strength:String,
    @SerializedName("speed") val speed:String,
    @SerializedName("durability") val durability:String,
    @SerializedName("power") val power:String,
    @SerializedName("combat") val combat:String
)

data class HeroImageDetailResponse (
    @SerializedName("url") val url:String
)

data class BiographyDetail(
    @SerializedName("full-name") val fullName:String,
    @SerializedName("place-of-birth") val placeBirth:String,
    @SerializedName("first-appearance") val firstAppearance:String,
    @SerializedName("publisher") val publisher:String,
)