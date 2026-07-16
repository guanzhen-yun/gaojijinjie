package com.example.hanshushicode;

import android.annotation.SuppressLint;

import io.reactivex.Observable;
import io.reactivex.functions.Function;

//Operators

public class ObservableTest3 {

    @SuppressLint("CheckResult")
    public static void main(String[] args) {
//        Observable.just("asce1885")
//                .map(new Function<String, String>() {
//
//                    @Override
//                    public String apply(String s) throws Exception {
//                        return s + "@HUST";
//                    }
//                })
//                .subscribe(s -> System.out.println(s));

        Observable.just("asce1885")
                .map(s -> s + "@HUST")
                .subscribe(s -> System.out.println(s));
    }
}



