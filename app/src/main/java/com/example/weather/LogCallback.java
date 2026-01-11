package com.example.weather;

public interface LogCallback {
    void onSuccess();
    void onError(Exception e);
}
