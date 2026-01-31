package com.adriwebicu.proyectadri1.features.weather.domain.usescases

import com.adriwebicu.proyectadri1.features.weather.domain.entities.HouForecast
import com.adriwebicu.proyectadri1.features.weather.domain.repositories.WeaterRepository

class GetHourForecastUseCase (
    private val repository: WeaterRepository
) {

    suspend operator fun invoke(): Result<List<HouForecast>> {
        return try {
            val forecast = repository.getHourForecast()

            val validForecasts = forecast.filter { forecastItem ->
                forecastItem.time.isNotBlank() &&
                        forecastItem.temp_c >= -50 && forecastItem.temp_c <= 60 &&
                        forecastItem.chance_of_rain in 0..100 &&
                        forecastItem.chance_of_snow in 0..100
            }

            if (validForecasts.isEmpty()) {
                Result.failure(Exception("No hay pronósticos válidos disponibles"))
            } else {
                Result.success(validForecasts)
            }
        } catch (e: Exception) {
            Result.failure(Exception("Error al obtener pronóstico: ${e.message}"))
        }
    }
}