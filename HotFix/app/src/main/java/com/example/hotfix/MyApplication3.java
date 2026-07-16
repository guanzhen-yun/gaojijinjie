package com.example.hotfix;

import android.app.Application;
import android.content.Context;
import android.os.Environment;
import android.util.Log;

import com.alipay.euler.andfix.patch.PatchManager;

import java.io.IOException;

public class MyApplication3 extends Application {

    @Override
    protected void attachBaseContext(Context base) {
        super.attachBaseContext(base);
        Nuwa.init(this);
    }

    public void loadPatch() {
        Nuwa.loadPatch(this, patchFile);
    }
}
