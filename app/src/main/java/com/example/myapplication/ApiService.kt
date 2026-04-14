package com.example.myapplication

import retrofit2.http.GET

interface ApiService {
    @GET("Usuario") // Este es el endpoint que falta en la URL base
    suspend fun obtenerUsuarios(): List<Usuario>
}