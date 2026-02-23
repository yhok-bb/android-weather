package com.example.weather

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import kotlin.concurrent.thread
import androidx.activity.viewModels

class MainActivity: AppCompatActivity() {
    private val viewModel: WeatherViewModel by viewModels()

    private lateinit var editCity: EditText
    private lateinit var btnFetchWeather: Button
    private lateinit var textWeather: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        editCity = findViewById(R.id.editCity)
        btnFetchWeather = findViewById(R.id.btnFetchWeather)
        textWeather = findViewById(R.id.textWeather)

        setupObservers()

        btnFetchWeather.setOnClickListener {
            val city = editCity.text.toString()
            viewModel.fetchWeather(city)
        }
    }

    private fun setupObservers() {
        viewModel.uiState.observe(this) { state ->
            when(state) {
                is UiState.Loading -> {
                    textWeather.text = getString(R.string.loading)
                }
                is UiState.Success -> {
                    textWeather.text = state.data.toString()

                }
                is UiState.Error -> {
                    Toast.makeText(this, state.message, Toast.LENGTH_SHORT).show()
                    textWeather.text = getString(R.string.error_text_message)
                }
            }
        }
    }

    private fun saveToDatabase(weather: WeatherResponse, callback: SaveCallback) {
        thread {
            try {
                Thread.sleep(1000)
                runOnUiThread(Runnable { callback.onSuccess() })
            } catch (e: Exception) {
                runOnUiThread(Runnable { callback.onError(e) })
            }
        }
    }

    private fun sendLog(message: String, callback: LogCallback) {
        thread {
            try {
                Thread.sleep(500)
                runOnUiThread(Runnable { callback.onSuccess() })
            } catch (e: java.lang.Exception) {
                runOnUiThread(Runnable { callback.onError(e) })
            }
        }
    }
}