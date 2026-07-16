package com.example.hotfix;

import android.app.Application;
import android.os.Environment;
import android.util.Log;

import com.alipay.euler.andfix.patch.PatchManager;

import java.io.IOException;

public class MyApplication2 extends Application {
    private static final String TAG = "MyApplication";

    private static final String APATCH_PATH = "/out.apatch";

    private PatchManager mPatchManager;

    @Override
    public void onCreate() {
        super.onCreate();
        mPatchManager = new PatchManager(this);
        mPatchManager.init("1.0");
        Log.d(TAG, "inited.");

        mPatchManager.loadPatch();
        Log.d(TAG, "apatch loaded.");

        try {
            String patchFileString = Environment.getExternalStorageDirectory().getAbsolutePath() + APATCH_PATH;
            mPatchManager.addPatch(patchFileString);
        } catch (IOException e) {
            Log.e(TAG, "", e);
        }
    }
}
