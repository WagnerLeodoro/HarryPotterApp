package com.wagnerleodoro.harrypotterapp

import retrofit2.Response
import retrofit2.http.GET

interface HarryPotterApi {
    @GET("https://hp-api.onrender.com/api/characters")
    suspend fun getCharacters(): Response<List<Char>>

    @GET("https://hp-api.onrender.com/api/characters/staff")
    suspend fun getStaff(): Response<List<Char>>
}