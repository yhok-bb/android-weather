package com.example.weather;

import androidx.annotation.NonNull;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class WeatherResponse {
    @SerializedName("name")
    public String cityName;

    public Main main;
    public List<Weather> weather;

    public String getName() {
        return cityName;
    }

    public Main getMain() {
        return main;
    }

    public List<Weather> getWeather() {
        return weather;
    }

    public static class Main {
        @SerializedName("temp")
        public float temperature;
        public int humidity;
        @SerializedName("feels_like")
        private float feelslike;

        public float getTemperature() {
            return temperature;
        }

        public  int getHumidity() {
            return humidity;
        }
        public float getFeelslike() {
            return feelslike;
        }
    }

    public static class Weather {
        public String main;
        public String description;

        public String getMain() {
            return main;
        }

        public String getDescription() {
            return description;
        }
    }

    @NonNull
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("都市： ").append(cityName).append("\n");
        if(main != null) {
            float celsius = main.temperature - 273.15f;
            sb.append("気温： ").append(String.format("%.1f", celsius)).append("°C\n");

            float feelsLikeCelsius = main.feelslike - 273.15f;
            sb.append("体感温度： ").append(String.format("%.1f", feelsLikeCelsius)).append("°C\n");

            sb.append("湿度： ").append(main.humidity).append("%\n");
        }

        if(weather != null && !weather.isEmpty()) {
            sb.append("天気： ").append(weather.get(0).description);
        }
        return sb.toString();
    }
}
