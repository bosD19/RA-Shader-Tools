package com.ra.shader

import android.Manifest
import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.provider.Settings
import android.webkit.JavascriptInterface
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.webkit.WebViewClient
import android.graphics.Color

class MainActivity : Activity() {
    private lateinit var web: WebView
    private var askedWritePermission = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = Color.rgb(16, 9, 11)
        window.navigationBarColor = Color.BLACK

        web = WebView(this)
        web.setBackgroundColor(Color.rgb(9, 9, 9))
        web.settings.javaScriptEnabled = true
        web.settings.domStorageEnabled = true
        web.webViewClient = WebViewClient()
        web.webChromeClient = WebChromeClient()
        web.addJavascriptInterface(RaBridge(), "Android")
        web.loadUrl("file:///android_asset/index.html")
        setContentView(web)
    }

    inner class RaBridge {
        @JavascriptInterface
        fun enableFloatingControls() {
            runOnUiThread {
                if (!Settings.canDrawOverlays(this@MainActivity)) {
                    val intent = Intent(
                        Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                        Uri.parse("package:$packageName")
                    )
                    startActivity(intent)
                } else {
                    requestBrightnessPermissionAndStart()
                }
            }
        }

        @JavascriptInterface
        fun setBrightness(value: Int) {
            runOnUiThread {
                if (Settings.System.canWrite(this@MainActivity)) {
                    RaOverlayService.setScreenBrightness(this@MainActivity, value)
                }
            }
        }
    }

    private fun requestBrightnessPermissionAndStart() {
        if (!Settings.System.canWrite(this)) {
            val intent = Intent(
                Settings.ACTION_MANAGE_WRITE_SETTINGS,
                Uri.parse("package:$packageName")
            )
            askedWritePermission = true
            startActivity(intent)
            return
        }
        startRaOverlay()
    }

    private fun startRaOverlay() {
        val intent = Intent(this, RaOverlayService::class.java)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            startForegroundService(intent)
        } else {
            startService(intent)
        }
        web.evaluateJavascript(
            "document.getElementById('floatingStatus').textContent='Floating control enabled. You can open NBA 2K20 now.';",
            null
        )
    }

    override fun onResume() {
        super.onResume()
        if (!::web.isInitialized || !Settings.canDrawOverlays(this)) return
        if (Settings.System.canWrite(this)) {
            startRaOverlay()
        } else if (!askedWritePermission) {
            requestBrightnessPermissionAndStart()
        }
    }

    @Deprecated("Deprecated in Java")
    override fun onBackPressed() {
        if (::web.isInitialized && web.canGoBack()) web.goBack() else super.onBackPressed()
    }
}
