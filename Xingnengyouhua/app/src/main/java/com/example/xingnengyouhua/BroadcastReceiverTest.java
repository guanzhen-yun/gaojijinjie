package com.example.xingnengyouhua;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;

public class BroadcastReceiverTest {
    private Context mContext;
    private void enableBroadcastReceiver(boolean isEnabled, Class<?> receiver) {
        PackageManager pm = mContext.getPackageManager();
        ComponentName receiverName = new ComponentName(mContext, receiver);

        int newState;
        if (isEnabled) {
            newState = PackageManager.COMPONENT_ENABLED_STATE_ENABLED;
        } else {
            newState = PackageManager.COMPONENT_ENABLED_STATE_DISABLED;
        }
        pm.setComponentEnabledSetting(receiverName, newState, PackageManager.DONT_KILL_APP);
    }
}
