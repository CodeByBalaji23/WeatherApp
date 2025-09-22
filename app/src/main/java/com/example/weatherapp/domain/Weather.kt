package com.example.weatherapp.domain

data class Weather(
    val city: String,
    val country: String?,
    val temperatureC: Double,
    val feelsLikeC: Double?,
    val description: String?,
    val iconCode: String?,
    val humidity: Int?,
    val windSpeed: Double?

)
