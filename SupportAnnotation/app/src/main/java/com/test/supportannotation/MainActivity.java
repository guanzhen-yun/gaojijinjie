package com.test.supportannotation;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import androidx.annotation.NonNull;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        helloWorld(null);
    }

    void helloWorld(@NonNull String s) {
        Toast.makeText(this, "Hello " + s, Toast.LENGTH_SHORT).show();
    }
}