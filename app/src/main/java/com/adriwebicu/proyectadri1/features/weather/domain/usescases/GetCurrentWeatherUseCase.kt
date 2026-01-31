package com.adriwebicu.proyectadri1.features.weather.domain.usescases

import com.adriwebicu.proyectadri1.features.weather.domain.entities.CurrentWeather
import com.adriwebicu.proyectadri1.features.weather.domain.repositories.WeaterRepository

class GetCurrentWeatherUseCase (
    private val repository: WeaterRepository
) {

    suspend operator fun invoke(): Result<CurrentWeather> {
        return try {
            val weather = repository.getCurrentWeather()


            when {
                weather.temp_c < -100 || weather.temp_c > 60 ->
                    Result.failure(Exception("Temperatura fuera de rango válido"))

                weather.humidity < 0 || weather.humidity > 100 ->
                    Result.failure(Exception("Humedad fuera de rango válido"))

                weather.condition.text.isBlank() ->
                    Result.failure(Exception("Condición climática no disponible"))

                else -> Result.success(weather)
            }
        } catch (e: Exception) {
            Result.failure(Exception("Error al obtener clima actual: ${e.message}"))
        }
    }
}