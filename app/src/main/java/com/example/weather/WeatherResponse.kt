package com.example.weather

import com.google.gson.annotations.SerializedName

data class WeatherResponse(
    @SerializedName("name")
    val cityName: String,
    @SerializedName("main")
    val main: Main,
    @SerializedName("weather")
    val weather: List<Weather>
) {
    data class Main(
        @SerializedName("temp")
        val temperature: Float,
        @SerializedName("humidity")
        val humidity: Int,
        @SerializedName("feels_like")
        val feelslike: Float,
    )

    data class Weather(
        @SerializedName("main")
        val main: String,
        @SerializedName("description")
        val description: String,
    )

    override fun toString(): String = buildString {
        append("都市： ").append(cityName).append("\n")

        main.let {
            val celsius: Float = it.temperature - 273.15f
            append("気温：　").append("%.1f".format(celsius)).append("°C\n");

            val feelsLikeCelsius: Float = it.feelslike - 273.15f
            append("体感温度：　").append("%.1f".format(feelsLikeCelsius)).append("°C\n");

            append("湿度：　").append(it.humidity).append("%\n");
        }

        weather.firstOrNull()?.let {
            append("天気：　").append(it.description)
        }
    }
}