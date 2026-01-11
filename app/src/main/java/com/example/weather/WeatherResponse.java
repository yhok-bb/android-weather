package com.example.weather;

public class WeatherResponse {
    public String name;  // 都市名
    public Main main;
    public Weather[] weather;

    public static class Main {
        public float temp;
        public int humidity;
    }

    public static class Weather {
        public String description;
    }
}
