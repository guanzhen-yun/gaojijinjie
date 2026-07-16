package com.test.yibuhandlejishu;

public class ThreadTest {

    public void startThread() {
        MyThread myThread = new MyThread();
        myThread.start();
    }

    class MyThread extends Thread {
        @Override
        public void run() {

        }
    }

    class MyRunnable implements Runnable {
        @Override
        public void run() {

        }
    }

    public void startThread2() {
        MyRunnable runnable = new MyRunnable();
        Thread thread = new Thread(runnable);
        thread.start();
    }
}
