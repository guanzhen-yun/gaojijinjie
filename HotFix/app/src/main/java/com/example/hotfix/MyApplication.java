package com.example.hotfix;

import android.app.Application;
import android.os.Build;
import android.util.Log;
import android.view.View;

import com.taobao.android.dexposed.DexposedBridge;
import com.taobao.patch.PatchMain;
import com.taobao.patch.PatchResult;

import java.io.File;

public class MyApplication extends Application {
    private boolean mIsSupported = false;
    private boolean mIsLDevice = false;

    @Override
    public void onCreate() {
        super.onCreate();

        mIsSupported = DexposedBridge.canDexposed(this);
        mIsLDevice = Build.VERSION.SDK_INT >= 21;
    }

    public boolean isSupported() {
        return mIsSupported;
    }

    public boolean isLDevice() {
        return mIsLDevice;
    }

    public void runPatchApk(View view) {
        Log.d("dexposed", "runPatchApk button clicked.");
        if (isLDevice()) {
            Log.d("dexposed", "It doesn't support this function on L device.");
            return;
        }
        if (!isSupported()) {
            Log.d("dexposed", "This device doesn't support dexposed!");
            return;
        }
        File cacheDir = getExternalCacheDir();
        if (cacheDir != null) {
            String fullPath = cacheDir.getAbsolutePath() + File.separator + "patch.apk";
            PatchResult result = PatchMain.load(this, fullPath, null);
            if (result.isSuccess()) {
                Log.e("dexposed", "patch success!");
            } else {
                Log.e("dexposed", "patch error is " + result.getErrorInfo());
            }
        }
//        showDialog();
    }
}
