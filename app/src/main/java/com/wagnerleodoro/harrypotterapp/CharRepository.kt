package com.wagnerleodoro.harrypotterapp

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import retrofit2.Response

class CharRepository(private val apiService: HarryPotterApi) {
    suspend fun getCharacters(): Response<List<Char>> {
        return withContext(Dispatchers.IO) {
            apiService.getCharacters()
        }
    }

    suspend fun getStaff(): Response<List<Staff>> {
        return withContext(Dispatchers.IO) {
            apiService.getStaff()
        }
    }

    suspend fun getStudents(house: String): Response<List<Student>> {
        return withContext(Dispatchers.IO) {
            apiService.getStudents(house)
        }
    }

}