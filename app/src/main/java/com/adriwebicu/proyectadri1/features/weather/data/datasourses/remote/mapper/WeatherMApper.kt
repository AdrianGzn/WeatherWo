package com.adriwebicu.proyectadri1.features.weather.data.datasources.remote.mapper

import com.adriwebicu.proyectadri1.features.weather.data.datasources.remote.model.CurrentWeatherDto
import com.adriwebicu.proyectadri1.features.weather.data.datasources.remote.model.ConditionDto
import com.adriwebicu.proyectadri1.features.weather.data.datasources.remote.model.HourDto
import com.adriwebicu.proyectadri1.features.weather.domain.entities.CurrentWeather
import com.adriwebicu.proyectadri1.features.weather.domain.entities.Condition
import com.adriwebicu.proyectadri1.features.weather.domain.entities.HouForecast

fun CurrentWeatherDto?.toDomain(): CurrentWeather {
    return if (this != null) {
        CurrentWeather(
            temp_c = this.temp_c ?: 0.0,
            temp_f = this.temp_f ?: 0.0,
            condition = (this.condition ?: ConditionDto("", "", 0)).toDomain(),
            humidity = this.humidity ?: 0,
            wind_kph = this.wind_kph ?: 0.0,
            wind_dir = this.wind_dir ?: "",
            feelslike_c = this.feelslike_c ?: 0.0,
            uv = this.uv ?: 0.0,
            precip_mm = this.precip_mm ?: 0.0,
            pressure_mb = this.pressure_mb ?: 0.0,
            last_updated = this.last_updated ?: ""
        )
    } else {
        // Valor por defecto si es null
        CurrentWeather(
            temp_c = 0.0,
            temp_f = 0.0,
            condition = Condition("No data", "", 0),
            humidity = 0,
            wind_kph = 0.0,
            wind_dir = "",
            feelslike_c = 0.0,
            uv = 0.0,
            precip_mm = 0.0,
            pressure_mb = 0.0,
            last_updated = ""
        )
    }
}

fun ConditionDto?.toDomain(): Condition {
    return if (this != null) {
        Condition(
            text = this.text ?: "",
            icon = this.icon ?: "",
            code = this.code ?: 0
        )
    } else {
        Condition("No data", "", 0)
    }
}

fun HourDto?.toDomain(): HouForecast {
    return if (this != null) {
        HouForecast(
            time = this.time ?: "",
            temp_c = this.temp_c ?: 0.0,
            condition = (this.condition ?: ConditionDto("", "", 0)).toDomain(),
            chance_of_rain = this.chance_of_rain ?: 0,
            chance_of_snow = this.chance_of_snow ?: 0,
            wind_kph = this.wind_kph ?: 0.0
        )
    } else {
        HouForecast(
            time = "",
            temp_c = 0.0,
            condition = Condition("No data", "", 0),
            chance_of_rain = 0,
            chance_of_snow = 0,
            wind_kph = 0.0
        )
    }
}