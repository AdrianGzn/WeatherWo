package com.adriwebicu.proyectadri1.features.weather.data.datasources.remote.model

data class CurrentWeatherResponse(
    val location: LocationDto,
    val current: CurrentWeatherDto
)

data class CurrentWeatherDto(
    val last_updated: String,
    val temp_c: Double,
    val temp_f: Double,
    val condition: ConditionDto,
    val wind_kph: Double,        // OJO: la API tiene wind_kph, está bien
    val wind_dir: String,
    val pressure_mb: Double,
    val precip_mm: Double,
    val humidity: Int,
    val feelslike_c: Double,
    val uv: Double,
    // Campos adicionales que vienen en la API pero NO necesitas mapear:
    // val wind_mph: Double,
    // val wind_degree: Int,
    // val pressure_in: Double,
    // val gust_kph: Double,
    // val is_day: Int,
    // etc...
)

data class ConditionDto(
    val text: String,
    val icon: String,
    val code: Int
)

data class LocationDto(
    val name: String,
    val region: String,
    val country: String
)

data class ForecastResponse(
    val location: LocationDto,
    val current: CurrentWeatherDto,
    val forecast: ForecastDto
)

data class ForecastDto(
    val forecastday: List<ForecastDayDto>
)

data class ForecastDayDto(
    val date: String,
    val hour: List<HourDto>
)


data class HourDto(
    val time: String,

    val temp_c: Double,
    val condition: ConditionDto,

    val chance_of_rain: Int,
    val chance_of_snow: Int,

    val wind_kph: Double
)