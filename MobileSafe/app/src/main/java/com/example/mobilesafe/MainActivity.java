package com.example.mobilesafe;

import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    private static final String STATISTIC_APP_KEY = "512b45e0527015964a0000a7";

    private static final byte[] STATISTIC_APP_KEY_ARRAY = new byte[]{'5','1','2','b','4','5','e','0','5','2','7','0','1','5','9','6','4','a','0','0','0','a','7'};

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        SharedPreferences sp = getSharedPreferences("my_pref", MODE_PRIVATE);  //文件位于 /data/data/APP包名/shared_prefs/my_pref.xml

    }
}
