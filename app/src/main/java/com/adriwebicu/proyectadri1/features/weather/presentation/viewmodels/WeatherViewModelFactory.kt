package com.adriwebicu.proyectadri1.features.weather.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.adriwebicu.proyectadri1.features.weather.domain.usescases.GetCurrentWeatherUseCase
import com.adriwebicu.proyectadri1.features.weather.domain.usescases.GetHourForecastUseCase

class WeatherViewModelFactory(
    private val getCurrentWeatherUseCase: GetCurrentWeatherUseCase,
    private val getHourForecastUseCase: GetHourForecastUseCase
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(WeatherViewModel::class.java)) {
            return WeatherViewModel(
                getCurrentWeatherUseCase,
                getHourForecastUseCase
            ) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}