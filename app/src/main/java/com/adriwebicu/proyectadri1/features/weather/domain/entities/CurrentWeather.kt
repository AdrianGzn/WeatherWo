package com.adriwebicu.proyectadri1.features.weather.domain.entities

class CurrentWeather (
    val temp_c: Double,
    val temp_f: Double,
    val condition: Condition,
    val humidity: Int,
    val wind_kph: Double,
    val wind_dir: String,
    val feelslike_c: Double,
    val uv: Double,
    val precip_mm: Double,
    val pressure_mb: Double,
    val last_updated: String
)

data class Condition(
    val text: String,
    val icon: String,
    val code: Int
)