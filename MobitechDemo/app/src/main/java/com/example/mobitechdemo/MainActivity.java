package com.example.mobitechdemo;

import android.os.Bundle;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;import androidx.appcompat.app.AppCompatActivity;

import java.io.IOException;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

public class MainActivity extends AppCompatActivity {

    // 1. 创建一个可重用的 OkHttpClient 实例
    // OkHttpClient 实例应该被共享，因为它管理着连接池和线程池
    private final OkHttpClient client = new OkHttpClient();

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        findViewById(R.id.btn_click).setOnClickListener(v -> getVIdeos());
    }

    private void getVIdeos() {
        // 2. 创建一个 Request 对象，用于描述你的 HTTP 请求
        Request request = new Request.Builder()
                .url("https://api.news-headlines.co/v1.1/BTR1016NT01/document/get?type=mix_video&layout_type=1&limit=2&user_id=123456&c=US&user_ip=69.167.20.232")
                .build(); // 默认就是 GET 请求，所以不需要再调用 .get()

        // 3. 将请求放入队列中异步执行
        // OkHttp 会在后台线程中执行网络请求
        client.newCall(request).enqueue(new Callback() {
            @Override
            public void onFailure(@NonNull Call call, @NonNull IOException e) {
                // 请求失败时的处理
                // 注意：这个回调仍然在后台线程！
                e.printStackTrace();
                // 如果需要更新UI，你需要切换到主线程
                runOnUiThread(() -> {
                    // 例如：Toast.makeText(MainActivity.this, "请求失败", Toast.LENGTH_SHORT).show();
                    Log.e("OkHttp-Failure", "请求失败: " + e.getMessage());
                });
            }

            @Override
            public void onResponse(@NonNull Call call, @NonNull Response response) throws IOException {
                // 请求成功时的处理
                // 注意：这个回调仍然在后台线程！
                if (response.isSuccessful()) {
                    // response.body().string() 只能被调用一次！
                    final String responseData = response.body().string();

                    // 切换到主线程来处理响应数据或更新UI
                    runOnUiThread(() -> {
                        // 在这里可以安全地更新UI，比如将数据显示在TextView上
                        Log.e("OkHttp-Success", responseData);
                    });
                } else {
                    // 处理服务器返回的错误状态码，如 404, 500
                    Log.e("OkHttp-Error", "请求出错: " + response.code());
                }
            }
        });
    }
}
