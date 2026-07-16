package com.example.myutilsforandroid;

import com.facebook.stetho.okhttp3.StethoInterceptor;

import okhttp3.OkHttpClient;

public class OKHttpInterceptorUtils {
    public void listen() {
        OkHttpClient okHttpClient = new OkHttpClient();
        okHttpClient.networkInterceptors().add(new StethoInterceptor());

//        new OkHttpClient.Builder().addNetworkInterceptor(new StethoInterceptor()).build();
    }
}
