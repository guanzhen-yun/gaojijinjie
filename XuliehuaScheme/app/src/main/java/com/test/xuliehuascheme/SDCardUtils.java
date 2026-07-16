package com.test.xuliehuascheme;

import android.os.Environment;

public class SDCardUtils {
    public static boolean isSDCardWritable() {
        return Environment.MEDIA_MOUNTED.equals(Environment.getExternalStorageState());
    }

    public static boolean createBannerFolder() {
        return false;
    }

    public static boolean isSDCardAvailable() {
        return false;
    }
}
