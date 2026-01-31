package com.adriwebicu.proyectadri1.features.weather.presentation.ui.states

import com.adriwebicu.proyectadri1.features.weather.domain.entities.CurrentWeather
import com.adriwebicu.proyectadri1.features.weather.domain.entities.HouForecast


data class WeatherUiState(
    val isLoading: Boolean = false,
    val currentWeather: CurrentWeather? = null,
    val hourForecast: List<HouForecast> = emptyList(),
    val error: String? = null,
    val isRefreshing: Boolean = false,
    val lastUpdated: String? = null
)


data class CurrentWeatherState(
    val isLoading: Boolean = false,
    val weather: CurrentWeather? = null,
    val error: String? = null
)

data class HourForecastState(
    val isLoading: Boolean = false,
    val forecasts: List<HouForecast> = emptyList(),
    val error: String? = null
)


sealed class WeatherScreenState {
    object Loading : WeatherScreenState()
    data class Success(
        val currentWeather: CurrentWeather,
        val hourForecast: List<HouForecast>
    ) : WeatherScreenState()

    data class Error(val message: String) : WeatherScreenState()
    data class PartialData(
        val currentWeather: CurrentWeather? = null,
        val hourForecast: List<HouForecast> = emptyList(),
        val error: String? = null
    ) : WeatherScreenState()
}


data class WeatherActionsState(
    val isRefreshing: Boolean = false,
    val isLocationSearching: Boolean = false,
    val isSettingsOpen: Boolean = false
)


data class WeatherMetricsState(
    val temperature: TemperatureState? = null,
    val precipitation: PrecipitationState? = null,
    val wind: WindState? = null,
    val humidity: HumidityState? = null
)

data class TemperatureState(
    val current: Double,
    val feelsLike: Double,
    val min: Double? = null,
    val max: Double? = null,
    val unit: String = "°C"
)

data class PrecipitationState(
    val chanceOfRain: Int,
    val chanceOfSnow: Int,
    val amount: Double? = null
)

data class WindState(
    val speed: Double,
    val direction: String,
    val gust: Double? = null
)

data class HumidityState(
    val percentage: Int,
    val dewPoint: Double? = null
)