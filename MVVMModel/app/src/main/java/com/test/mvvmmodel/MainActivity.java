package com.test.mvvmmodel;

import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.DataBindingUtil;

import com.test.mvvmmodel.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityMainBinding binding = DataBindingUtil.setContentView(this, R.layout.activity_main);
        User user = new User("Test", "User", false);
        binding.setUser(user);
        binding.setHandlers(new MyHandlers());
//        ActivityMainBinding binding = ActivityMainBinding.inflate(getLayoutInflater());
    }
}
