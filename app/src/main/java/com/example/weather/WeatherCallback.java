package com.example.weather;

public interface WeatherCallback {
    void onSuccess(WeatherResponse weather);
    void onError(Exception e);
}
