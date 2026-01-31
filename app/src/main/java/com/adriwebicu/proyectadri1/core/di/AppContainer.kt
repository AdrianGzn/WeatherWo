package com.adriwebicu.proyectadri1.core.di

import android.content.Context
import com.adriwebicu.proyectadri1.core.network.WeatherApi
import com.adriwebicu.proyectadri1.features.weather.data.repositories.WeatherRepositoryImpl
import com.adriwebicu.proyectadri1.features.weather.domain.repositories.WeaterRepository
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class AppContainer(context: Context) {

    private val weatherRetrofit: Retrofit = Retrofit.Builder()
        .baseUrl("https://api.weatherapi.com/v1/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    private val weatherApiKey = "ade5ae37daf645ba9c735959263101"

    val weatherApi: WeatherApi by lazy {
        weatherRetrofit.create(WeatherApi::class.java)
    }

    val weatherRepository: WeaterRepository by lazy {
        WeatherRepositoryImpl(
            api = weatherApi,
            apiKey = weatherApiKey,
            defaultLocation = "Chiapas"
        )
    }
}