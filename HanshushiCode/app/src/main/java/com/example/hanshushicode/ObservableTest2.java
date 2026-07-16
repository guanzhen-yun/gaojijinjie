package com.example.hanshushicode;

import android.annotation.SuppressLint;

import io.reactivex.Observable;

//代码的简化

public class ObservableTest2 {

    @SuppressLint("CheckResult")
    public static void main(String[] args) {
        Observable.just("asce1885").subscribe(System.out::println);
    }
}



