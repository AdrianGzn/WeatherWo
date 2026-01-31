package com.adriwebicu.proyectadri1.features.weather.di

import com.adriwebicu.proyectadri1.core.di.AppContainer
import com.adriwebicu.proyectadri1.features.weather.domain.usescases.GetCurrentWeatherUseCase
import com.adriwebicu.proyectadri1.features.weather.domain.usescases.GetHourForecastUseCase
import com.adriwebicu.proyectadri1.features.weather.presentation.viewmodels.WeatherViewModelFactory

class WeatherModule(
    private val appContainer: AppContainer
) {

    private fun provideGetCurrentWeatherUseCase(): GetCurrentWeatherUseCase {
        return GetCurrentWeatherUseCase(appContainer.weatherRepository)
    }

    private fun provideGetHourForecastUseCase(): GetHourForecastUseCase {
        return GetHourForecastUseCase(appContainer.weatherRepository)
    }

    fun provideWeatherViewModelFactory(): WeatherViewModelFactory {
        return WeatherViewModelFactory(
            getCurrentWeatherUseCase = provideGetCurrentWeatherUseCase(),
            getHourForecastUseCase = provideGetHourForecastUseCase()
        )
    }
}