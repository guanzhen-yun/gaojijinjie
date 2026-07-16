package com.example.mobilesafe;

import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class LocalRefuceService extends AppCompatActivity {
    private static final String TAG = "LocalRefuceService";

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        Intent intent = getIntent();
        intent.getSerializableExtra("serializable_object_key");

        //攻击代码
        attactCode();

        if (intent.getAction().equals("android.intent.action.asce1885.share")) {  //需要判空或调整顺序 if (("android.intent.action.asce1885.share").equals(intent.getAction())) {
            // do something
        }
        attachCode2();

        User user = (User) intent.getSerializableExtra("key_user");
        attachCode3();

        long[] array = intent.getLongArrayExtra("long_array");
        if (null != array) {
            for (int i = 0; i < 50; ++i) {
                Log.d(TAG, "array value: " + array[i]);
            }
        }
    }

    private void attachCode3() {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName("com.example.mobilesafe", "com.example.mobilesafe.MainActivity"));
        intent.putExtra("key_user", 10);
        startActivity(intent);
    }

    private void attachCode2() {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName("com.example.mobilesafe", "com.example.mobilesafe.MainActivity"));
        startActivity(intent);
    }

    private void attactCode() {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName("com.example.mobilesafe", "com.example.mobilesafe.MainActivity"));
        intent.putExtra("serializable_object_key", new ThirdPartyObject());
        startActivity(intent);
    }
}
