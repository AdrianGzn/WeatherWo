package com.adriwebicu.proyectadri1.features.weather.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.adriwebicu.proyectadri1.features.weather.domain.usescases.GetCurrentWeatherUseCase
import com.adriwebicu.proyectadri1.features.weather.domain.usescases.GetHourForecastUseCase
import com.adriwebicu.proyectadri1.features.weather.presentation.ui.states.WeatherUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class WeatherViewModel(
    private val getCurrentWeatherUseCase: GetCurrentWeatherUseCase,
    private val getHourForecastUseCase: GetHourForecastUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(WeatherUiState())
    val uiState: StateFlow<WeatherUiState> = _uiState.asStateFlow()

    init {
        loadWeatherData()
    }

    fun loadWeatherData(isRefreshing: Boolean = false) {
        if (isRefreshing) {
            _uiState.update { it.copy(isRefreshing = true, error = null) }
        } else {
            _uiState.update { it.copy(isLoading = true, error = null) }
        }

        viewModelScope.launch {
            try {

                getCurrentWeatherUseCase().onSuccess { weather ->
                    _uiState.update { state ->
                        state.copy(
                            currentWeather = weather,
                            lastUpdated = getCurrentTime()
                        )
                    }
                }.onFailure { error ->
                    _uiState.update { state ->
                        state.copy(error = "Error clima actual: ${error.message}")
                    }
                }


                getHourForecastUseCase().onSuccess { forecast ->
                    _uiState.update { state ->
                        state.copy(hourForecast = forecast)
                    }
                }.onFailure { error ->
                    if (_uiState.value.error == null) {
                        _uiState.update { state ->
                            state.copy(error = "Error pronóstico: ${error.message}")
                        }
                    }
                }
            } catch (e: Exception) {
                _uiState.update { state ->
                    state.copy(error = "Error inesperado: ${e.message}")
                }
            } finally {
                _uiState.update { state ->
                    state.copy(
                        isLoading = false,
                        isRefreshing = false
                    )
                }
            }
        }
    }

    fun refreshWeather() {
        loadWeatherData(isRefreshing = true)
    }

    fun clearError() {
        _uiState.update { it.copy(error = null) }
    }

    private fun getCurrentTime(): String {
        val formatter = SimpleDateFormat("HH:mm:ss", Locale.getDefault())
        return formatter.format(Date())
    }
}