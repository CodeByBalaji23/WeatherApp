package com.example.weatherapp.ui.theme.weather

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.weatherapp.core.ApiResult
import com.example.weatherapp.domain.Weather
import com.example.weatherapp.core.Logger
import com.example.weatherapp.domain.WeatherRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class WeatherViewModel @Inject constructor(
    private val repository: WeatherRepository
): ViewModel() {

    var state = mutableStateOf(WeatherUiState())
        private set

    private var currentJob: Job? = null

    fun onCityChanged(newValue: String) {
        state.value = state.value.copy(cityInput = newValue)
    }


    fun search(){
        val city = state.value.cityInput.trim()
        if(city.isEmpty()){
            state.value = state.value.copy(error = "Enter a city name")
            return
        }
        currentJob?.cancel()
        currentJob = viewModelScope.launch {
            Logger.d("Searching weather for: $city")
            state.value = state.value.copy(isLoading = true,weather = null, error = null)
            when(val result: ApiResult<Weather> = repository.getCurrentWeather(city)) {
                is ApiResult.Success -> state.value = state.value.copy(isLoading = false, weather = result.data)
                is ApiResult.Error -> state.value = state.value.copy(isLoading = false, error = result.message)
            }
        }
    }



}