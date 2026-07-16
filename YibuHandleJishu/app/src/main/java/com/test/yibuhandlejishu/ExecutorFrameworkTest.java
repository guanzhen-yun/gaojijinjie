package com.test.yibuhandlejishu;

import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class ExecutorFrameworkTest {

    class SimpleExecutor implements Executor {
        @Override
        public void execute(Runnable runnable) {
            new Thread(runnable).start();
        }
    }

    public static void main(String[] args) {
        ThreadPoolExecutor executor = new ThreadPoolExecutor(
                2, 4, 60, TimeUnit.SECONDS,
                new LinkedBlockingQueue<>(10),
                new ThreadPoolExecutor.AbortPolicy() // 默认拒绝策略
        );

        // 提交15个任务

        for (int i = 1; i <= 15; i++) {
            try {
                executor.execute(() -> {
                    System.out.println(Thread.currentThread().getName() + " is executing task.");
                    try { Thread.sleep(1000); } catch (InterruptedException e) {}
                });
            } catch (RejectedExecutionException e) {
                System.err.println("Task " + i + " was rejected!");
            }
        }
    }

}
