package com.example.xingnengyouhua;

import android.content.Context;

public class SingleInstance {

    private Context mContext;

    private static SingleInstance sInstance;

    private SingleInstance(Context context) {
        mContext = context;
    }

    public static SingleInstance getInstance(Context context) {
        if (sInstance == null) {
//            sInstance = new SingleInstance(context);
            sInstance = new SingleInstance(context.getApplicationContext());
        }
        return sInstance;
        }
}
