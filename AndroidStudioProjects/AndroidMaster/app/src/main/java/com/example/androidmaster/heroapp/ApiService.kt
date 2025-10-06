package com.example.androidmaster.heroapp

import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.Response

interface ApiService {

    @GET("/api/f13067821bb0bdf1ed242d0eba5725ab/search/{name}")
    suspend fun getHeroes(@Path("name") heroName:String):Response<HeroDataResponse>

    @GET("/api/f13067821bb0bdf1ed242d0eba5725ab/{id}")
    suspend fun getHeroDetail(@Path("id") heroId:String):Response<HeroDetailResponse>

}