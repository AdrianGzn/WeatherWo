package com.adriwebicu.proyectadri1

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.adriwebicu.proyectadri1.core.di.AppContainer
import com.adriwebicu.proyectadri1.features.weather.di.WeatherModule
import com.adriwebicu.proyectadri1.features.weather.presentation.ui.screens.WeatherScreen
import com.adriwebicu.proyectadri1.ui.theme.ProyectAdri1Theme

class MainActivity : ComponentActivity() {

    companion object {
        private const val TAG = "MainActivity"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        try {
            val appContainer = AppContainer(applicationContext)
            val weatherModule = WeatherModule(appContainer)

            setContent {
                ProyectAdri1Theme {
                    WeatherScreen(
                        viewModelFactory = weatherModule.provideWeatherViewModelFactory()
                    )
                }
            }
        } catch (e: Exception) {
            setContent {
                ProyectAdri1Theme {
                    ErrorContent(message = e.message ?: "Error desconocido")
                }
            }
        }
    }
}

@Composable
fun ErrorContent(message: String) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column (
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Error al iniciar la aplicación", style = MaterialTheme.typography.headlineMedium)
            Spacer(modifier = Modifier.height(16.dp))
            Text(message)
        }
    }
}