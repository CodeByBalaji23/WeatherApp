package com.example.weatherapp.ui.theme.weather

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import androidx.hilt.navigation.compose.hiltViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WeatherScreen(viewModel: WeatherViewModel = hiltViewModel()) {

    val state by viewModel.state
    val focus = LocalFocusManager.current

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Weather") })
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.Top
        ) {
            OutlinedTextField(
                value = state.cityInput,
                onValueChange = viewModel::onCityChanged,
                label = { Text("City") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                keyboardActions = KeyboardActions(
                    onSearch = {
                        focus.clearFocus()
                        viewModel.search()
                    }
                ),
                trailingIcon = {
                    IconButton(onClick = {
                        focus.clearFocus()
                        viewModel.search()
                    }) {
                        Icon(Icons.Default.Search, contentDescription = "Search")
                    }
                }
            )

            Spacer(Modifier.height(16.dp))

            when {
                state.isLoading -> {
                    Box(
                        modifier = Modifier.fillMaxWidth(),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator()
                    }
                }

                state.weather != null -> {
                    val weather = state.weather!!
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        if (!weather.iconCode.isNullOrBlank()) {
                            AsyncImage(
                                model = "https://openweathermap.org/img/wn/${weather.iconCode}@2x.png",
                                contentDescription = null,
                                modifier = Modifier.size(72.dp)
                            )
                            Spacer(Modifier.width(12.dp))
                        }

                        Column(modifier = Modifier.weight(1f)) {
                            Text(text = listOfNotNull(weather.city, weather.country).joinToString(", "))
                            Text(
                                text = "${weather.temperatureC.toInt()}°C",
                                style = MaterialTheme.typography.displaySmall
                            )
                            if (!weather.description.isNullOrBlank()) {
                                Text(weather.description.replaceFirstChar { it.uppercase() })
                            }
                            Spacer(Modifier.height(8.dp))
                            Text(
                                "Feels: ${weather.feelsLikeC?.toInt() ?: "--"}°C  •  Humidity: ${weather.humidity ?: "--"}%  •  Wind: ${weather.windSpeed ?: "--"} m/s"
                            )
                        }
                    }
                }

                state.error != null -> {
                    Text(
                        text = state.error!!,
                        color = MaterialTheme.colorScheme.error
                    )
                }
            }
        }
    }
}
