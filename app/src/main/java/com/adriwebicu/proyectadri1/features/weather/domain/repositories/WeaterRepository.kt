package com.adriwebicu.proyectadri1.features.weather.domain.repositories
import com.adriwebicu.proyectadri1.features.weather.domain.entities.CurrentWeather
import com.adriwebicu.proyectadri1.features.weather.domain.entities.HouForecast

interface WeaterRepository {
    suspend fun getCurrentWeather(): CurrentWeather
    suspend fun getHourForecast(): List<HouForecast>
}