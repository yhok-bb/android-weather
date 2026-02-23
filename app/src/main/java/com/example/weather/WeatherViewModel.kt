package com.example.weather

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class WeatherViewModel : ViewModel() {
    private val api = RetrofitClient.getWeatherApi()

    private val _uiState = MutableLiveData<UiState<WeatherResponse>>()
    val uiState: LiveData<UiState<WeatherResponse>> = _uiState

    fun fetchWeather(city: String) {
        if(city.isEmpty()) {
            _uiState.value = UiState.Error("都市名を入力してください")
            return
        }

        _uiState.value = UiState.Loading

        viewModelScope.launch {
            try {
                val res = api.getWeather(city, BuildConfig.WEATHER_API_KEY, "ja")
                _uiState.value = UiState.Success(res)
            } catch (e: Exception) {
                _uiState.value = UiState.Error("エラー: ${e.message}")
            }
        }
    }
}

sealed class UiState<out T> {
    object Loading: UiState<Nothing>()
    data class Success<T>(val data: T): UiState<T>()
    data class Error(val message: String): UiState<Nothing>()
}