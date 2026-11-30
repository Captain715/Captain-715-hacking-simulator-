package com.captain715.simulator

import android.app.Activity
import android.os.Bundle
import android.webkit.JavascriptInterface
import android.webkit.WebView
import android.webkit.WebViewClient

class MainActivity : Activity() {
    private lateinit var view: WebView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = android.graphics.Color.rgb(4, 8, 10)
        window.navigationBarColor = android.graphics.Color.rgb(4, 8, 10)
        view = WebView(this)
        view.settings.javaScriptEnabled = true
        view.settings.domStorageEnabled = false
        view.settings.allowContentAccess = false
        view.webViewClient = WebViewClient()
        view.addJavascriptInterface(Bridge(), "CaptainApp")
        setContentView(view)
        view.loadUrl("file:///android_asset/index.html")
    }
    inner class Bridge {
        @JavascriptInterface fun exitApp() { runOnUiThread { finish() } }
    }
}
