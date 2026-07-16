package com.test.yibuhandlejishu;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.Process;

import androidx.annotation.NonNull;

public class HandlerThreadTest {
    HandlerThread handlerThread = new HandlerThread("HandlerThread");

    public void startHandlerThread() {
        handlerThread.start();
    }

    Handler mHandler = new Handler(handlerThread.getLooper()) {
        @Override
        public void handleMessage(@NonNull Message msg) {
            super.handleMessage(msg);

        }
    };

    class MyHandlerThread extends HandlerThread {
        private Handler mHandler;

        public MyHandlerThread() {
            super("MyHandlerThread", Process.THREAD_PRIORITY_BACKGROUND);
        }

        @Override
        protected void onLooperPrepared() {
            super.onLooperPrepared();
            mHandler = new Handler(getLooper()) {
                @Override
                public void handleMessage(@NonNull Message msg) {
                    super.handleMessage(msg);
                    switch (msg.what) {
                        case 1:
                            break;
                        case 2:
                            break;
                    }
                }
            };
        }

        public void publishMethod1() {
            mHandler.sendEmptyMessage(1);
        }

        public void publishMethod2() {
            mHandler.sendEmptyMessage(2);
        }
    }
}
