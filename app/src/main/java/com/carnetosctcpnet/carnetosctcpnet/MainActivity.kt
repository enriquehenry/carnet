package com.carnetosctcpnet.carnetosctcpnet

import android.os.Bundle
import android.view.KeyEvent
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val visor = findViewById<WebView>(R.id.OSLOG)

        visor.webChromeClient = object : WebChromeClient(){

        }

        visor.webViewClient = object : WebViewClient(){

        }
/*comentario para instarlar version 2*/
visor.loadUrl("https://osctcpnet.org.ar/PHP/carnet/index.php")
    }
    override fun onKeyDown(keyCode: Int, event: KeyEvent?): Boolean {
        if (keyCode == KeyEvent.KEYCODE_BACK) {
            super.finish()
        }
        return super.onKeyDown(keyCode, event)
    }

}