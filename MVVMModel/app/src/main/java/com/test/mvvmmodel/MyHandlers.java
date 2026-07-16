package com.test.mvvmmodel;

import android.util.Log;
import android.view.View;

public class MyHandlers {
    public void onClickFriend(View view) {
        Log.w("MyHandlers", "onClickFriend");
    }

    public void onClickEnemy(View view) {
        Log.e("MyHandlers", "onClickEnemy");
    }
}
