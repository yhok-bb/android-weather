package com.example.weather;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.gson.Gson;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        EditText editTextCity = findViewById(R.id.editTextCity);
        Button searchButton = findViewById(R.id.buttonSearch);
        TextView viewWeather = findViewById(R.id.textViewResult);

        searchButton.setOnClickListener(v -> {
            String city = editTextCity.getText().toString();

            fetchWeather(city, new WeatherCallback() {
                @Override
                public void onSuccess(WeatherResponse weather) {
                    saveToDatabase(weather, new SaveCallback() {
                        @Override
                        public void onSuccess() {
                            sendLog("weather_fetched_for_" + city, new LogCallback() {
                                @Override
                                public void onSuccess() {
                                    String result = weather.name + ": " +
                                            weather.weather[0].description + " " +
                                            weather.main.temp + "℃\n" +
                                            "湿度: " + weather.main.humidity + "%";
                                    viewWeather.setText(result);
                                }

                                @Override
                                public void onError(Exception e) {
                                    viewWeather.setText("ログ送信エラー: " + e.getMessage());
                                }
                            });
                        }

                        @Override
                        public void onError(Exception e) {
                            viewWeather.setText("保存エラー: " + e.getMessage());
                        }
                    });
                }

                @Override
                public void onError(Exception e) {
                    viewWeather.setText("天気取得エラー: " + e.getMessage());
                }
            });
        });
    }

    private void fetchWeather(String city, WeatherCallback callback) {
        new Thread(() -> {
            try {
                String apiKey = "";
                String urlString = "https://api.openweathermap.org/data/2.5/weather?q="
                        + city + "&appid=" + apiKey + "&units=metric&lang=ja";
                URL url = new URL(urlString);

                HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                conn.setRequestMethod("GET");

                BufferedReader reader = new BufferedReader(
                        new InputStreamReader(conn.getInputStream())
                );

                StringBuilder response = new StringBuilder();
                String line;
                while ((line = reader.readLine()) != null) {
                    response.append(line);
                }
                reader.close();

                Gson gson = new Gson();
                WeatherResponse weather = gson.fromJson(response.toString(), WeatherResponse.class);

                // UI更新（メインスレッドに戻す）
                runOnUiThread(() -> callback.onSuccess(weather));

            } catch (Exception e) {
                runOnUiThread(() -> callback.onError(e));
                e.printStackTrace();
            }
        }).start();
    }

    private void saveToDatabase(WeatherResponse weather, SaveCallback callback) {
        new Thread(() -> {
            try {
                Thread.sleep(1000);
                runOnUiThread(() -> callback.onSuccess());

            } catch (Exception e) {
                runOnUiThread(() -> callback.onError(e));
            }
        }).start();
    }

    private void sendLog(String message, LogCallback callback) {
        new Thread(() -> {
            try {
                Thread.sleep(500);
                runOnUiThread(() -> callback.onSuccess());
            } catch (Exception e) {
                runOnUiThread(() -> callback.onError(e));
            }
        }).start();
    }
}