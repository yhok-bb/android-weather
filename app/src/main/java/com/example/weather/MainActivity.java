package com.example.weather;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.gson.Gson;

import org.w3c.dom.Text;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {
    private static final String API_KEY = BuildConfig.WEATHER_API_KEY;
    private TextView textWeather;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        setupWeatherUI();
    }

    private void setupWeatherUI() {
        EditText editCity = findViewById(R.id.editCity);
        Button btnFetchWeather = findViewById(R.id.btnFetchWeather);
        textWeather = findViewById(R.id.textWeather);

        btnFetchWeather.setOnClickListener(v -> {
            String city = editCity.getText().toString();

            if (city.isEmpty()) {
                Toast.makeText(this, "都市名を入力してください", Toast.LENGTH_SHORT).show();
                return;
            }

            fetchWeather(city);
        });
    }

    private void fetchWeather(String city) {
        textWeather.setText("読み込み中...");

        WeatherApi api = RetrofitClient.getWeatherApi();

        Call<WeatherResponse> call = api.getWeather(city, API_KEY, "ja");
        call.enqueue(new Callback<WeatherResponse>() {
            @Override
            public void onResponse(Call<WeatherResponse> call, Response<WeatherResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    WeatherResponse weather = response.body();
                    textWeather.setText(weather.toString());
                    Log.d("Weather", "成功: " + weather.toString());
                } else {
                    textWeather.setText("エラー：　" + response.code() + response.message());
                    Log.e("Weather", "HTTPエラー：　" + response.code());
                }
            }

            @Override
            public void onFailure(Call<WeatherResponse> call, Throwable t) {
                textWeather.setText("エラー: " + t.getMessage());
                Log.e("Weather", "通信失敗", t);
            }
        });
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