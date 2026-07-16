package com.test.webviewjavascript

import android.content.Context
import android.webkit.WebView
import android.widget.Toast
import java.io.File

class UriTest {
    companion object {
        fun loadContentUriInWebView(context: Context, webView: WebView, contentUri: File) {
            try {
                webView.loadUrl("file://${contentUri.absolutePath}")
            } catch (e: Exception) {
                e.printStackTrace()
                Toast.makeText(context, "加载文件失败", Toast.LENGTH_SHORT).show()
            }
        }
    }

}
