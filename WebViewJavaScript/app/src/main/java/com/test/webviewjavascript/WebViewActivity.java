package com.test.webviewjavascript;

import android.app.Activity;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.util.Log;
import android.view.View;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;

import java.io.File;

public class WebViewActivity extends Activity {
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_web);
        WebView mWebView = findViewById(R.id.webview);
        WebSettings webSettings = mWebView.getSettings();
        webSettings.setAllowFileAccess(true);  // Deprecated but works
        webSettings.setAllowFileAccessFromFileURLs(true);  // For API 16+
        webSettings.setAllowUniversalAccessFromFileURLs(true);  // For API 16+
        webSettings.setJavaScriptEnabled(true);
        webSettings.setDomStorageEnabled(true);
        mWebView.addJavascriptInterface(new JavaObject(this), "javaObject");
        requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 100);
        File file = new File(Environment.getExternalStorageDirectory(), "my.html");
        UriTest.Companion.loadContentUriInWebView(this, mWebView, file);
        findViewById(R.id.btn_click).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mWebView.loadUrl("javascript:toast()");

//                mWebView.loadUrl("javascript:Android.showToast('Loaded!')");
            }
        });

        mWebView.setWebViewClient(new WebViewClient() {
            @Override
            public void onPageFinished(WebView view, String url) {
                super.onPageFinished(view, url);
                // 调用 HTML 中的 toast() 方法
                view.loadUrl("javascript:toast()");
            }
        });

        mWebView.setWebChromeClient(new WebChromeClient() {
            @Override
            public boolean onJsAlert(WebView view, String url, String message, JsResult result) {//alert
                // 使用 Android 的 AlertDialog 替代浏览器的 alert
                new AlertDialog.Builder(WebViewActivity.this)
                        .setTitle("JS Alert")
                        .setMessage(message)
                        .setPositiveButton(android.R.string.ok, (dialog, which) -> result.confirm())
                        .setCancelable(false)
                        .create()
                        .show();
                return true; // 表示已处理
            }

            @Override
            public boolean onJsConfirm(WebView view, String url, String message, JsResult result) {//confirm
                return false;
            }

            @Override
            public boolean onJsPrompt(WebView view, String url, String message, String defaultValue, JsPromptResult result) {//prompt
                return false;
            }
        });
    }
}
