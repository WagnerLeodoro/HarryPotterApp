package com.wagnerleodoro.harrypotterapp

import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path

interface HarryPotterApi {
    @GET("https://hp-api.onrender.com/api/characters")
    suspend fun getCharacters(): Response<List<Char>>

    @GET("https://hp-api.onrender.com/api/characters/staff")
    suspend fun getStaff(): Response<List<Staff>>

    @GET("https://hp-api.onrender.com/api/characters/house/{house}")
    suspend fun getStudents(@Path("house") house: String): Response<List<Student>>
}