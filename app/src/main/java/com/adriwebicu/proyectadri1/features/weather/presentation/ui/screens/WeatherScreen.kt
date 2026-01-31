package com.adriwebicu.proyectadri1.features.weather.presentation.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.adriwebicu.proyectadri1.features.weather.presentation.ui.states.WeatherUiState
import com.adriwebicu.proyectadri1.features.weather.presentation.viewmodels.WeatherViewModel
import com.adriwebicu.proyectadri1.features.weather.presentation.viewmodels.WeatherViewModelFactory
import kotlinx.coroutines.launch

@Composable
fun WeatherScreen(
    viewModelFactory: WeatherViewModelFactory
) {
    val viewModel: WeatherViewModel = viewModel(factory = viewModelFactory)

    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()


    LaunchedEffect(key1 = uiState.error) {
        uiState.error?.let { errorMessage ->
            val result = snackbarHostState.showSnackbar(
                message = errorMessage,
                actionLabel = "Reintentar",
                duration = SnackbarDuration.Long
            )

            if (result == SnackbarResult.ActionPerformed) {
                viewModel.refreshWeather()
            } else {
                viewModel.clearError()
            }
        }
    }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            WeatherTopBar(
                isLoading = uiState.isLoading,
                isRefreshing = uiState.isRefreshing,
                onRefresh = { viewModel.refreshWeather() },
                lastUpdated = uiState.lastUpdated
            )
        }
    ) { paddingValues ->
        WeatherContent(
            uiState = uiState,
            onRetry = { viewModel.refreshWeather() },
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        )
    }
}

@Composable
fun WeatherContent(
    uiState: WeatherUiState,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier
) {
    when {
        uiState.isLoading && uiState.currentWeather == null -> {
            FullScreenLoading()
        }

        uiState.error != null && uiState.currentWeather == null -> {
            FullScreenError(
                error = uiState.error,
                onRetry = onRetry
            )
        }

        else -> {
            WeatherDataContent(
                uiState = uiState,
                onRetry = onRetry,
                modifier = modifier
            )
        }
    }
}

@Composable
fun FullScreenLoading() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            CircularProgressIndicator()
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "Cargando datos del clima...",
                style = MaterialTheme.typography.bodyLarge
            )
        }
    }
}

@Composable
fun FullScreenError(
    error: String,
    onRetry: () -> Unit
) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.padding(24.dp)
        ) {
            Text(
                text = "¡Ups! Algo salió mal",
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.error
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = error,
                style = MaterialTheme.typography.bodyLarge,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(24.dp))

            Button(onClick = onRetry) {
                Text("Reintentar")
            }
        }
    }
}

@Composable
fun WeatherDataContent(
    uiState: WeatherUiState,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(modifier = modifier) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {

            if (!uiState.isLoading) {
                Button(
                    onClick = onRetry,
                    modifier = Modifier.align(Alignment.End)
                ) {
                    Icon(
                        imageVector = Icons.Default.Refresh,
                        contentDescription = "Recargar"
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Actualizar")
                }
                Spacer(modifier = Modifier.height(16.dp))
            }

            // Clima actual
            uiState.currentWeather?.let { weather ->
                CurrentWeatherSection(weather = weather)
                Spacer(modifier = Modifier.height(24.dp))
            }

            // Proonstico
            if (uiState.hourForecast.isNotEmpty()) {
                HourForecastSection(forecast = uiState.hourForecast)
            } else if (!uiState.isLoading) {
                Text(
                    text = "No hay datos de pronóstico disponibles",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.Gray,
                    modifier = Modifier
                        .padding(vertical = 16.dp)
                        .fillMaxWidth(),
                    textAlign = TextAlign.Center
                )
            }
        }


        if (uiState.isLoading && uiState.currentWeather != null) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(top = 16.dp),
                contentAlignment = Alignment.TopCenter
            ) {
                CircularProgressIndicator()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WeatherTopBar(
    isLoading: Boolean,
    isRefreshing: Boolean,
    onRefresh: () -> Unit,
    lastUpdated: String?
) {
    TopAppBar(
        title = {
            Column {
                Text("Clima Actual")
                if (lastUpdated != null) {
                    Text(
                        text = "Actualizado: $lastUpdated",
                        style = MaterialTheme.typography.labelSmall,
                        color = Color.Gray
                    )
                }
            }
        },
        actions = {
            if (isRefreshing) {
                CircularProgressIndicator(
                    modifier = Modifier
                        .size(24.dp)
                        .padding(8.dp),
                    strokeWidth = 2.dp
                )
            } else {
                IconButton(
                    onClick = onRefresh,
                    enabled = !isLoading
                ) {
                    Icon(
                        imageVector = Icons.Default.Refresh,
                        contentDescription = "Actualizar"
                    )
                }
            }
        }
    )
}

@Composable
fun CurrentWeatherSection(weather: com.adriwebicu.proyectadri1.features.weather.domain.entities.CurrentWeather) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = "Clima Actual",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                AsyncImage(
                    model = "https:${weather.condition.icon}",
                    contentDescription = weather.condition.text,
                    modifier = Modifier.size(64.dp),
                    contentScale = ContentScale.Fit
                )

                Spacer(modifier = Modifier.width(16.dp))

                Column {
                    Text(
                        text = "${weather.temp_c}°C",
                        style = MaterialTheme.typography.displaySmall,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        text = weather.condition.text,
                        style = MaterialTheme.typography.titleLarge
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Column {
                WeatherDetailRow(label = "Sensación térmica:", value = "${weather.feelslike_c}°C")
                WeatherDetailRow(label = "Humedad:", value = "${weather.humidity}%")
                WeatherDetailRow(label = "Viento:", value = "${weather.wind_kph} km/h ${weather.wind_dir}")
                WeatherDetailRow(label = "Presión:", value = "${weather.pressure_mb} mb")
                WeatherDetailRow(label = "Precipitación:", value = "${weather.precip_mm} mm")
                WeatherDetailRow(label = "Índice UV:", value = weather.uv.toString())
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Actualizado: ${weather.last_updated}",
                style = MaterialTheme.typography.bodySmall,
                color = Color.Gray
            )
        }
    }
}

@Composable
fun HourForecastSection(forecast: List<com.adriwebicu.proyectadri1.features.weather.domain.entities.HouForecast>) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = "Pronóstico por Horas",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(16.dp))

            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(forecast.take(24)) { hour -> // Tomar máximo 24 horas
                    HourForecastItem(hour = hour)
                }
            }
        }
    }
}

@Composable
fun HourForecastItem(hour: com.adriwebicu.proyectadri1.features.weather.domain.entities.HouForecast) {
    Card(
        modifier = Modifier.width(100.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            val timeParts = hour.time.split(" ")
            val displayTime = if (timeParts.size > 1) timeParts[1] else hour.time

            Text(
                text = displayTime,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Medium
            )

            Spacer(modifier = Modifier.height(8.dp))

            AsyncImage(
                model = "https:${hour.condition.icon}",
                contentDescription = hour.condition.text,
                modifier = Modifier.size(40.dp),
                contentScale = ContentScale.Fit
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = "${hour.temp_c}°C",
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(4.dp))

            if (hour.chance_of_rain > 0) {
                Text(
                    text = "🌧 ${hour.chance_of_rain}%",
                    fontSize = 12.sp
                )
            }

            if (hour.chance_of_snow > 0) {
                Text(
                    text = "❄ ${hour.chance_of_snow}%",
                    fontSize = 12.sp
                )
            }
        }
    }
}

@Composable
fun WeatherDetailRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            color = Color.Gray
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Medium
        )
    }
    Spacer(modifier = Modifier.height(4.dp))
}