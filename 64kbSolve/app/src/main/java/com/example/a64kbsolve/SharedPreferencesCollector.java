package com.example.a64kbsolve;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;

import androidx.annotation.NonNull;

import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;

public class SharedPreferencesCollector {

    private final Context mContext;

    private String[] mSharedPrefIds;

    public SharedPreferencesCollector(Context context, String[] sharedPrefIds) {
        mContext = context;
        mSharedPrefIds = sharedPrefIds;
    }

    @NonNull
    public String collect() {
        final StringBuilder result = new StringBuilder();
        final Map<String, SharedPreferences> sharedPrefs = new TreeMap<>();
        sharedPrefs.put("default", PreferenceManager.getDefaultSharedPreferences(mContext));
        if (mSharedPrefIds != null) {
            for (final String sharedPrefId : mSharedPrefIds) {
                sharedPrefs.put(sharedPrefId, mContext.getSharedPreferences(sharedPrefId, Context.MODE_PRIVATE));
            }
        }

        for (Map.Entry<String, SharedPreferences> entry : sharedPrefs.entrySet()) {
            final String sharedPrefId = entry.getKey();
            final SharedPreferences prefs = entry.getValue();

            final Map<String, ?> prefEntries = prefs.getAll();
            if (prefEntries.isEmpty()) {
                result.append(sharedPrefId).append('=').append("empty\n");
                continue;
            }
            for (final Map.Entry<String, ?> prefEntry : prefEntries.entrySet()) {
                final Object prefValue = prefEntry.getValue();
                result.append(sharedPrefId).append('.').append(prefEntry.getKey()).append("=");
                result.append(prefValue == null ? "null" : prefValue.toString());
                result.append("\n");
            }
            result.append('\n');
        }
        return result.toString();
    }
}
