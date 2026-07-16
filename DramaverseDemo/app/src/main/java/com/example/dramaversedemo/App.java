package com.example.dramaversedemo;

import android.app.Application;
import android.util.Log;

import com.bytedance.sdk.shortplay.api.PSSDK;

public class App extends Application {
    private static final String TAG = "PSSDK.App";
    @Override
    public void onCreate() {
        super.onCreate();
        String appId = "8309530";
        String securityKey = "82dc912698c9e4e7cd8176da48906fde";
        String vodAppid = "568708";
        PSSDK.Config.Builder builder = new PSSDK.Config.Builder();
        builder.appId(appId)
                .vodAppId(vodAppid)
                .securityKey(securityKey)
                .licenseAssertPath("vod_player.lic");
        PSSDK.init(this, builder.build(), new PSSDK.PSSDKInitListener() {
            @Override
            public void onInitFinished(boolean success, PSSDK.ErrorInfo errorInfo) {
                Log.d(TAG, "onInitFinished() called with: success = [" + success + "], errorInfo = [" + errorInfo + "]");
            }
        });
    }
}
