package com.example.mobilesafe;

import android.app.PendingIntent;
import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class PendingIntentActivity extends AppCompatActivity {
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

//        PendingIntent intent;
//        intent = PendingIntent.getBroadcast();
//        intent = PendingIntent.getActivity();
//        intent = PendingIntent.getService();
//        intent = PendingIntent.getActivities();

        //漏洞代码

        Intent intent = new Intent("com.asce1885.action.SHARE");  //隐式的Intent  应该使用显示的Intent来避免漏洞
        intent.addFlags(10);
        intent.putExtra("key", "asce1885");
        PendingIntent.getBroadcast(this, 0, intent, 0);
    }

}
