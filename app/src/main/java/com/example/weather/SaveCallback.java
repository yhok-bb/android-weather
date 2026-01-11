package com.example.weather;

public interface SaveCallback {
    void onSuccess();
    void onError(Exception e);
}
