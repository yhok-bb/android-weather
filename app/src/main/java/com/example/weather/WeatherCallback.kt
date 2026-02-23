package com.example.weather

interface WeatherCallback {
    fun onSuccess(weather: WeatherResponse?)
    fun onError(e: Exception?)
}
