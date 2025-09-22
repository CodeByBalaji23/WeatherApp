package com.example.weatherapp.ui.theme.weather

import com.example.weatherapp.domain.Weather

data class WeatherUiState(
    val isLoading: Boolean = false,
    val weather: Weather?= null,
    val error: String? = null,
    val cityInput: String = ""
)
