package com.example.weatherapp.domain

import com.example.weatherapp.core.ApiResult

interface WeatherRepository {
    suspend fun getCurrentWeather(city: String): ApiResult<Weather>
}