package com.example.weatherapp.data

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable


@Serializable
data class WeatherDtos(
    @SerialName("name") val name: String? = null,
    @SerialName("sys") val sys: SysDto? = null,
    @SerialName("weather") val weather: List<WeatherDetailsDto>? = null,
    @SerialName("main") val main: MainDto? = null,
    @SerialName("wind") val wind: WindDto? = null,

)
@Serializable
data class SysDto(@SerialName("country") val country: String? = null)

@Serializable
data class WeatherDetailsDto(
    @SerialName("main") val main: String? = null,
    @SerialName("description") val description: String? = null,
    @SerialName("icon") val icon: String? = null,
)

@Serializable
data class MainDto(
    @SerialName("temp") val temp: Double? = null,
    @SerialName("feels_like") val feelsLike: Double? = null,
    @SerialName("humidity") val humidity: Int? = null
)

@Serializable
data class WindDto(@SerialName("speed") val speed: Double? = null)