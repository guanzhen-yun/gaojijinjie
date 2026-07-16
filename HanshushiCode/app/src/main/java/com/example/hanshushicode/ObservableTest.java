package com.example.hanshushicode;


import android.util.Log;

import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;

public class ObservableTest {

    public static void main(String[] args) {
        myObservable.subscribe(mySubscriber);
    }

    static Observable<String> myObservable = Observable.create(
            new ObservableOnSubscribe<String>() {
                @Override
                public void subscribe(ObservableEmitter<String> sub) throws Exception {
                    sub.onNext("asce1885");
                    sub.onComplete();
                }
            }
    );


    static Observer<String> mySubscriber = new Observer<>() {

        @Override
        public void onSubscribe(Disposable d) {

        }

        @Override
        public void onNext(String s) {
            System.out.println(s);
            Log.d("ObservableTest", s);
        }

        @Override
        public void onError(Throwable t) {

        }

        @Override
        public void onComplete() {

        }
    };
}



