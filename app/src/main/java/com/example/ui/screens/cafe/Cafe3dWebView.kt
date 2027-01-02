package com.example.ui.screens.cafe

import android.annotation.SuppressLint
import android.os.Build
import android.os.Handler
import android.os.Looper
import android.util.Log
import android.view.ViewGroup
import android.webkit.ConsoleMessage
import android.webkit.JavascriptInterface
import android.webkit.RenderProcessGoneDetail
import android.webkit.WebChromeClient
import android.webkit.WebResourceError
import android.webkit.WebResourceRequest
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.AndroidView
import org.json.JSONObject

private const val TAG = "Cafe3dWebView"

class Cafe3dController {
    private var webView: WebView? = null
    private val mainHandler = Handler(Looper.getMainLooper())
    private var isReady = false
    private val pendingScripts = mutableListOf<String>()

    fun attach(wv: WebView) {
        webView = wv
    }

    fun markReady() {
        mainHandler.post {
            isReady = true
            pendingScripts.forEach { script ->
                runCatching { webView?.evaluateJavascript(script, null) }
            }
            pendingScripts.clear()
        }
    }

    fun detach() {
        mainHandler.removeCallbacksAndMessages(null)
        pendingScripts.clear()
        isReady = false
        webView = null
    }

    private fun runJs(js: String) {
        mainHandler.post {
            val wv = webView ?: return@post
            if (isReady) {
                runCatching { wv.evaluateJavascript(js, null) }
            } else {
                pendingScripts.add(js)
            }
        }
    }

    fun setTheme(themeId: String, customTitle: String? = null) {
        val titleArg = if (customTitle == null) "null" else JSONObject.quote(customTitle)
        runJs("window.Cafe3D && window.Cafe3D.setTheme(${JSONObject.quote(themeId)}, $titleArg);")
    }

    fun setCast(charIds: List<String>) {
        val csv = charIds.joinToString(",")
        runJs("window.Cafe3D && window.Cafe3D.setCast(${JSONObject.quote(csv)});")
    }

    fun setCharacterAnim(charId: String, anim: String) {
        runJs("window.Cafe3D && window.Cafe3D.setCharacterAnim(${JSONObject.quote(charId)}, ${JSONObject.quote(anim)});")
    }

    fun setTalking(charId: String?, isTalking: Boolean) {
        val idArg = if (charId == null) JSONObject.quote("none") else JSONObject.quote(charId)
        runJs("window.Cafe3D && window.Cafe3D.setTalking($idArg, $isTalking);")
    }

    fun highlightObject(objId: String?) {
        val arg = if (objId == null) "null" else JSONObject.quote(objId)
        runJs("window.Cafe3D && window.Cafe3D.highlightObject($arg);")
    }

    fun focusObject(objId: String) {
        runJs("window.Cafe3D && window.Cafe3D.focusObject(${JSONObject.quote(objId)});")
    }

    fun resetCamera() {
        runJs("window.Cafe3D && window.Cafe3D.resetCamera();")
    }
}

private class CafeJsBridge(
    private val onObjectTapped: (String) -> Unit,
    private val onCharacterTapped: (String) -> Unit,
    private val onSceneReady: () -> Unit,
    private val onWebGlError: (String) -> Unit
) {
    private val mainHandler = Handler(Looper.getMainLooper())

    @JavascriptInterface
    fun onObjectTapped(objectId: String) {
        mainHandler.post { onObjectTapped.invoke(objectId) }
    }

    @JavascriptInterface
    fun onCharacterTapped(charId: String) {
        mainHandler.post { onCharacterTapped.invoke(charId) }
    }

    @JavascriptInterface
    fun onSceneReady() {
        mainHandler.post { onSceneReady.invoke() }
    }

    @JavascriptInterface
    fun onWebGlError(message: String) {
        mainHandler.post { onWebGlError.invoke(message) }
    }
}

@SuppressLint("SetJavaScriptEnabled")
@Composable
fun Cafe3dWebView(
    controller: Cafe3dController,
    onObjectTapped: (String) -> Unit,
    onCharacterTapped: (String) -> Unit,
    onSceneReady: () -> Unit,
    onWebGlError: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val latestOnObjectTapped by rememberUpdatedState(onObjectTapped)
    val latestOnCharacterTapped by rememberUpdatedState(onCharacterTapped)
    val latestOnSceneReady by rememberUpdatedState(onSceneReady)
    val latestOnWebGlError by rememberUpdatedState(onWebGlError)

    val stateHolder = remember {
        object {
            var webView: WebView? = null
            var destroyed = false
        }
    }

    fun safeDestroyWebView() {
        if (stateHolder.destroyed) return
        stateHolder.destroyed = true
        controller.detach()
        val wv = stateHolder.webView
        stateHolder.webView = null
        if (wv != null) {
            runCatching {
                wv.stopLoading()
                wv.removeJavascriptInterface("AndroidBridge")
                (wv.parent as? ViewGroup)?.removeView(wv)
                wv.destroy()
            }
        }
    }

    DisposableEffect(Unit) {
        onDispose {
            safeDestroyWebView()
        }
    }

    AndroidView(
        modifier = modifier,
        factory = { context ->
            WebView(context).apply {
                layoutParams = ViewGroup.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.MATCH_PARENT
                )
                settings.apply {
                    javaScriptEnabled = true
                    domStorageEnabled = true
                    allowFileAccess = true
                    allowContentAccess = true
                    cacheMode = WebSettings.LOAD_DEFAULT
                    mediaPlaybackRequiresUserGesture = false
                    setSupportZoom(false)
                }
                webChromeClient = object : WebChromeClient() {
                    override fun onConsoleMessage(consoleMessage: ConsoleMessage?): Boolean {
                        if (consoleMessage != null && consoleMessage.messageLevel() == ConsoleMessage.MessageLevel.ERROR) {
                            Log.w(TAG, "JS error: ${consoleMessage.message()}")
                        }
                        return true
                    }
                }
                webViewClient = object : WebViewClient() {
                    override fun onPageFinished(view: WebView?, url: String?) {
                        super.onPageFinished(view, url)
                        if (!stateHolder.destroyed) {
                            controller.markReady()
                        }
                    }

                    override fun onReceivedError(
                        view: WebView?,
                        request: WebResourceRequest?,
                        error: WebResourceError?
                    ) {
                        super.onReceivedError(view, request, error)
                        if (request?.isForMainFrame == true) {
                            val desc = error?.description?.toString() ?: "Page load error"
                            Log.w(TAG, "WebView error: $desc")
                            latestOnWebGlError(desc)
                        }
                    }

                    override fun onRenderProcessGone(
                        view: WebView?,
                        detail: RenderProcessGoneDetail?
                    ): Boolean {
                        val didCrash = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                            detail?.didCrash() == true
                        } else {
                            true
                        }
                        Log.w(TAG, "WebView renderer gone (didCrash=$didCrash) — falling back to 2D")
                        safeDestroyWebView()
                        latestOnWebGlError(
                            if (didCrash) "3D renderer stopped — using 2D Mode"
                            else "Low memory — using 2D Mode"
                        )
                        // Returning true prevents Android from terminating the entire app process.
                        return true
                    }
                }
                addJavascriptInterface(
                    CafeJsBridge(
                        onObjectTapped = { latestOnObjectTapped(it) },
                        onCharacterTapped = { latestOnCharacterTapped(it) },
                        onSceneReady = {
                            controller.markReady()
                            latestOnSceneReady()
                        },
                        onWebGlError = { latestOnWebGlError(it) }
                    ),
                    "AndroidBridge"
                )
                controller.attach(this)
                stateHolder.webView = this
                loadUrl("file:///android_asset/three/cafe_scene.html")
            }
        }
    )
}
