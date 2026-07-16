package com.example.mobilesafe;

import android.annotation.SuppressLint;
import android.net.http.SslError;
import android.os.Bundle;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import android.webkit.WebViewClient;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

//Android API Level16(Android4.2)及之前的系统 漏洞
//通过injectObject对象可以获得Android API的getRuntime方法，从而可以执行一系列shell命令

public class WebVIewActivity extends AppCompatActivity {
    WebView mWebView;

    @SuppressLint("JavascriptInterface")
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_webview);

        mWebView = new WebView(this);
        mWebView.getSettings().setJavaScriptEnabled(true);
//        mWebView.addJavascriptInterface(this, "injectedObject");
        mWebView.addJavascriptInterface(new JsNativeObject(), "injectedObject");
        mWebView.loadUrl("http://www.asce1885.com/index.html");

        mWebView.getSettings().setSavePassword(false);

        mWebView.setWebViewClient(new WebViewClient() {
            @Override
            public void onReceivedSslError(WebView view, SslErrorHandler handler, SslError error) {
                handler.proceed();  //错误  忽略该证书的错误 会导致中间人攻击
                handler.cancel();//正确调用  终止页面的加载
            }
        });
    }
}
