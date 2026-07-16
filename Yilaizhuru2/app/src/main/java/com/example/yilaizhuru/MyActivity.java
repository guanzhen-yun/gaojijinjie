//package com.example.yilaizhuru;
//
//import android.app.Activity;
//import android.app.NotificationManager;
//import android.os.Bundle;
//import android.os.Vibrator;
//import android.view.animation.Animation;
//import android.widget.TextView;
//
//import androidx.annotation.ContentView;
//import androidx.annotation.Nullable;
//
//import com.google.inject.Inject;
//
//@ContentView(R.layout.myactivity_layout)
//public class MyActivity extends RoboActivity {
//    @InjectView(R.id.text1) TextView textView;
//    @InjectResource(R.anim.my_animation) Animation animation;
//
//    @Inject Vibrator vibrator;
//    @Inject NotificationManager notificationManager;
//
//    @Inject Foo foo;
//
//    @Override
//    protected void onCreate(@Nullable Bundle savedInstanceState) {
//        super.onCreate(savedInstanceState);
//        textView.setText("Hello!");
//        vibrator.vibrate(1000L);
//        notificationManager.cancelAll();
//    }
//
//    class Foo {
//        Bar bar;
//
//        @Inject
//        public Foo(Bar bar) {
//            this.bar = bar;
//        }
//    }
//
//    class Bar {
//
//    }
//}
