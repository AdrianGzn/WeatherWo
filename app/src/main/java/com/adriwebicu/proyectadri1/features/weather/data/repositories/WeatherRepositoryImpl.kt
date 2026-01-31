package com.adriwebicu.proyectadri1.features.weather.data.repositories

import android.util.Log
import com.adriwebicu.proyectadri1.core.network.WeatherApi
import com.adriwebicu.proyectadri1.features.weather.data.datasources.remote.mapper.toDomain
import com.adriwebicu.proyectadri1.features.weather.domain.entities.CurrentWeather
import com.adriwebicu.proyectadri1.features.weather.domain.entities.HouForecast
import com.adriwebicu.proyectadri1.features.weather.domain.repositories.WeaterRepository
import com.google.gson.JsonSyntaxException

class WeatherRepositoryImpl(
    private val api: WeatherApi,
    private val apiKey: String,
    private val defaultLocation: String = "Chiapas"
) : WeaterRepository {

    companion object {
        private const val TAG = "WeatherRepository"
    }

    override suspend fun getCurrentWeather(): CurrentWeather {
        Log.d(TAG, "getCurrentWeather para: $defaultLocation")
        try {
            val response = api.getCurrentWeather(
                apiKey = apiKey,
                location = defaultLocation
            )

            Log.d(TAG, "Respuesta recibida, current: ${response.current != null}")


            return response.current.toDomain()

        } catch (e: JsonSyntaxException) {
            Log.e(TAG, "Error de JSON: ${e.message}")
            throw Exception("Error en formato de datos: ${e.message}")
        } catch (e: Exception) {
            Log.e(TAG, "Error general: ${e.message}")
            throw Exception("Error de red o servidor: ${e.message}")
        }
    }

    override suspend fun getHourForecast(): List<HouForecast> {
        Log.d(TAG, "getHourForecast para: $defaultLocation")
        try {
            val response = api.getForecast(
                apiKey = apiKey,
                location = defaultLocation,
                days = 1
            )

            Log.d(TAG, "Forecast recibido, días: ${response.forecast?.forecastday?.size ?: 0}")


            return response.forecast?.forecastday?.flatMap { forecastDay ->
                forecastDay.hour?.map { hourDto ->
                    hourDto.toDomain()
                } ?: emptyList()
            } ?: emptyList()

        } catch (e: JsonSyntaxException) {
            Log.e(TAG, "Error de JSON en forecast: ${e.message}")
            Log.e(TAG, "Stack trace:", e)
            return emptyList()
        } catch (e: Exception) {
            Log.e(TAG, "Error general en forecast: ${e.message}")
            return emptyList()
        }
    }
}