package com.example.xingnengyouhua;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.telephony.TelephonyManager;

import java.io.File;

public class ContextTest {

    public void test(Context context) {
        Resources resources = context.getResources();

//        context.startActivity(new Intent(this, MainActivity.class));

        TelephonyManager tm = (TelephonyManager) context.getSystemService(Context.TELEPHONY_SERVICE);

        File internalDir = context.getCacheDir();
        File externalDir = context.getExternalCacheDir();


    }
}
