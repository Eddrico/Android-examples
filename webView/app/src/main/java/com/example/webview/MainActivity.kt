package com.example.webview

import android.graphics.Bitmap
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.webkit.*
import android.widget.SearchView

class MainActivity : AppCompatActivity() {
    private val BASE_URL = "https://google.com"
    private val SEARCH_PATH = "/search?q="
    val webView : WebView = findViewById(R.id.webView)
    val searchView :SearchView = findViewById(R.id.searchView)

        override fun onCreate(savedInstanceState: Bundle?) {
            super.onCreate(savedInstanceState)
            setContentView(R.layout.activity_main)

            webView.webViewClient = object : WebViewClient() { }
            webView.webChromeClient = object : WebChromeClient() { }
            webView.settings.javaScriptEnabled = true
            webView.loadUrl(BASE_URL)

            // Search
            searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {

                override fun onQueryTextChange(text: String?): Boolean {
                    return false
                }

                override fun onQueryTextSubmit(text: String?): Boolean {
                    text?.let {
                        if(URLUtil.isValidUrl(it)) { // Es una url
                            webView.loadUrl(it)
                        } else { // No es una url
                            webView.loadUrl("$BASE_URL$SEARCH_PATH$it")
                        }
                    }
                    return false
                }

            })
        }

    override fun onBackPressed() {
        if(webView.canGoBack()) {
            webView.goBack()
        } else {
            super.onBackPressed()
        }
    }
}
