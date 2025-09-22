package com.example.weatherapp.data.repository

import com.example.weatherapp.core.ApiResult
import com.example.weatherapp.core.Logger
import com.example.weatherapp.data.WeatherApi
import com.example.weatherapp.data.WeatherDtos
import com.example.weatherapp.domain.Weather
import com.example.weatherapp.domain.WeatherRepository
import java.io.IOException
import retrofit2.HttpException

class WeatherRepositoryImpl(
    private val api: WeatherApi
) : WeatherRepository {

    override suspend fun getCurrentWeather(city: String): ApiResult<Weather> {
        return try {
            Logger.d("Requesting weather for '$city'")
            val dto: WeatherDtos = api.getCurrentWeather(city)
            ApiResult.Success(dto.toDomain())
        } catch (e: HttpException) {
            val msg = "HTTP ${e.code()} fetching weather"
            Logger.e(msg, e); ApiResult.Error(msg, e)
        } catch (e: IOException) {
            val msg = "Network error fetching weather"
            Logger.e(msg, e); ApiResult.Error(msg, e)
        } catch (e: Exception) {
            val msg = "Unexpected error fetching weather"
            Logger.e(msg, e); ApiResult.Error(msg, e)
        }
    }

    private fun WeatherDtos.toDomain(): Weather {
        val first = weather?.firstOrNull()
        return Weather(
            city = name.orEmpty(),
            country = sys?.country,
            temperatureC = main?.temp ?: 0.0,
            feelsLikeC = main?.feelsLike,
            description = first?.description,
            iconCode = first?.icon,
            humidity = main?.humidity,
            windSpeed = wind?.speed
        )
    }
}
