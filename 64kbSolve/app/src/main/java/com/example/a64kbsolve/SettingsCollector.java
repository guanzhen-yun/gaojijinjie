package com.example.a64kbsolve;

import android.content.ContentResolver;
import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.PublicKey;
import java.security.Security;

public class SettingsCollector {

    private static final String LOG_TAG = "SettingsCollector";

    private final Context mContext;

    public SettingsCollector(Context context) {
        mContext = context;
    }

    @NonNull
    public String collectSystemSettings() {
        final StringBuilder result = new StringBuilder();
        final Field[] keys = Settings.System.class.getFields();
        for (final Field key : keys) {
            if (!key.isAnnotationPresent(Deprecated.class) && key.getType() == String.class) {
                try {
                    final Object value = Settings.System.getString(mContext.getContentResolver(), (String) key.get(null));
                    if(value != null) {
                        result.append(key.getName()).append("=").append(value).append("\n");
                    }
                } catch (@NonNull IllegalArgumentException e) {
                    Log.w(LOG_TAG, "Error : ", e);
                } catch (@NonNull IllegalAccessException e) {
                    Log.w(LOG_TAG, "Error : ", e);
                }
            }
        }

        return result.toString();
    }

    @NonNull
    public String collectSecureSettings() {
        final StringBuilder result = new StringBuilder();
        final Field[] keys = Settings.Secure.class.getFields();
        for (final Field key : keys) {
            if (!key.isAnnotationPresent(Deprecated.class) && key.getType() == String.class && isAuthorized(key)) {
                try {
                    final Object value = Settings.Secure.getString(mContext.getContentResolver(), (String) key.get(null));
                    if(value != null) {
                        result.append(key.getName()).append("=").append(value).append("\n");
                    }
                } catch (@NonNull IllegalArgumentException e) {
                    Log.w(LOG_TAG, "Error : ", e);
                } catch (@NonNull IllegalAccessException e) {
                    Log.w(LOG_TAG, "Error : ", e);
                }
            }
        }

        return result.toString();
    }

    @NonNull
    public String collectGlobalSettings() {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.JELLY_BEAN_MR1) {
            return "";
        }
        final StringBuilder result = new StringBuilder();
        try {
            final Class<?> globalClass = Class.forName("android.provider,Settings$Global");
            final Field[] keys = globalClass.getFields();
            final Method getString = globalClass.getMethod("getString", ContentResolver.class, String.class);
            for (final Field key : keys) {
                if (!key.isAnnotationPresent(Deprecated.class) && key.getType() == String.class && isAuthorized(key)) {
                    final Object value = getString.invoke(null, mContext.getContentResolver(), key.get(null));
                    if (value != null) {
                        result.append(key.getName()).append("=").append(value).append("\n");
                    }
                }
            }
        } catch (@NonNull IllegalArgumentException e) {
            Log.w(LOG_TAG, "Error : ", e);
        } catch (@NonNull InvocationTargetException e) {
            Log.w(LOG_TAG, "Error : ", e);
        } catch (@NonNull NoSuchMethodException e) {
            Log.w(LOG_TAG, "Error : ", e);
        } catch (@NonNull SecurityException e) {
            Log.w(LOG_TAG, "Error : ", e);
        } catch (@NonNull ClassNotFoundException e) {
            Log.w(LOG_TAG, "Error : ", e);
        } catch (@NonNull IllegalAccessException e) {
            Log.w(LOG_TAG, "Error : ", e);
        }
        return result.toString();
    }

    private boolean isAuthorized(@Nullable Field key) {
        if (key == null || key.getName().startsWith("WIFI_AP")) {
            return false;
        }
        return true;
    }

}
