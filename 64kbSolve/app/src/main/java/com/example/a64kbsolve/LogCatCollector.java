package com.example.a64kbsolve;

import android.os.Build;
import android.util.Log;

import androidx.annotation.Nullable;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

public class LogCatCollector {
    private static final String LOG_TAG = "LogCatCollector";

    private static final int DEFAULT_TAIL_COUNT = 100;
    private static final int DEFAULT_BUFFER_SIZE_IN_BYTES = 8192;

    public String collectLogCat(@Nullable String bufferName, boolean logcatFilterByPid, String[] logcatArguments) {
        final int myPid = android.os.Process.myPid();
        String myPidStr = null;
        if (logcatFilterByPid && myPid > 0) {
            myPidStr = Integer.toString(myPid) + " ):";
        }

        final List<String> commandLine = new ArrayList<>();
        commandLine.add("logcat");
        if (bufferName != null) {
            commandLine.add("-b");
            commandLine.add(bufferName);
        }

        final int tailCount;
        final List<String> logcatArgumentsList = new ArrayList<>(Arrays.asList(logcatArguments));

        final int tailIndex = logcatArgumentsList.indexOf("-t");
        if (tailIndex > -1 && tailIndex < logcatArgumentsList.size()) {
            tailCount = Integer.parseInt(logcatArgumentsList.get(tailIndex + 1));
            if (Build.VERSION.SDK_INT < Build.VERSION_CODES.FROYO) {
                logcatArgumentsList.remove(tailIndex + 1);
                logcatArgumentsList.remove(tailIndex);
                logcatArgumentsList.add("-d");
            }
        } else {
            tailCount = -1;
        }

        final LinkedList<String> logcatBuf = new BoundedLinkedList<String>(tailCount > 0 ? tailCount : DEFAULT_TAIL_COUNT);
        commandLine.addAll(logcatArgumentsList);

        BufferedReader bufferedReader = null;

        try {
            final Process process = Runtime.getRuntime().exec(commandLine.toArray(new String[commandLine.size()]));
            bufferedReader = new BufferedReader(new InputStreamReader(process.getInputStream()), DEFAULT_BUFFER_SIZE_IN_BYTES);

            new Thread(new Runnable() {
                @Override
                public void run() {
                    try {
                        InputStream stderr = process.getErrorStream();
                        byte[] dummy = new byte[DEFAULT_BUFFER_SIZE_IN_BYTES];

                        while (stderr.read(dummy) >= 0);
                    } catch (IOException ignored) {
                    }
                }
            }).start();

            while (true) {
                final String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                if (myPidStr == null || line.contains(myPidStr)) {
                    logcatBuf.add(line + "\n");
                }
            }
        } catch (IOException e) {
            Log.e(LOG_TAG, "LogCatCollector.collectLogCat could not retrieve data.", e);
        } finally {
            try {
                if (null != bufferedReader) {
                    bufferedReader.close();
                }
            } catch (IOException e) {

            }
        }

        return logcatBuf.toString();
    }

    public static class BoundedLinkedList<T> extends LinkedList<T> {
        private final int capacity;

        public BoundedLinkedList(int capacity) {
            super();
            this.capacity = capacity;
        }

        @Override
        public boolean add(T e) {
            if (size() == capacity) {
                removeFirst(); // 或者其他删除策略，比如移除最老的元素等
            }
            return super.add(e);
        }
    }
}
