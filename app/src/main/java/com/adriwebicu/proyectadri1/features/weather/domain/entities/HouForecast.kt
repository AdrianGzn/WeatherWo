package com.adriwebicu.proyectadri1.features.weather.domain.entities

class HouForecast (
    val time: String,
    val temp_c: Double,
    val condition: Condition,
    val chance_of_rain: Int,
    val chance_of_snow: Int,
    val wind_kph: Double
)
