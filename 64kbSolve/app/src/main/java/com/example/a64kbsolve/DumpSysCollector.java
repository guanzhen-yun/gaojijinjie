package com.example.a64kbsolve;

import android.util.Log;

import androidx.annotation.NonNull;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class DumpSysCollector {

    private static final String LOG_CAT = "DumpSysCollector";

    private static final int DEFAULT_BUFFER_SIZE_IN_BYTES = 8192;

    @NonNull
    public static String collectMemInfo() {

        final StringBuilder meminfo = new StringBuilder();
        BufferedReader bufferedReader = null;
        try {
            final List<String> commandLine = new ArrayList<>();
            commandLine.add("dumpsys");
            commandLine.add("meminfo");
            commandLine.add(Integer.toString(android.os.Process.myPid()));

            final Process process = Runtime.getRuntime().exec(commandLine.toArray(new String[commandLine.size()]));
            bufferedReader = new BufferedReader(new InputStreamReader(process.getInputStream()), DEFAULT_BUFFER_SIZE_IN_BYTES);

            while (true) {
                final String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                meminfo.append(line);
                meminfo.append("\n");
            }
        } catch (IOException e) {
            Log.e(LOG_CAT, "DumpSysCollector.meminfo could not retrieve data", e);
        }

        try {
            if (null != bufferedReader) {
                bufferedReader.close();
            }
        } catch (IOException e) {

        }
        return meminfo.toString();
    }
}
