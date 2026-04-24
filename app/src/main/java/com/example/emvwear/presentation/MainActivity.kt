/* While this template provides a good starting point for using Wear Compose, you can always
 * take a look at https://github.com/android/wear-os-samples/tree/main/ComposeStarter to find the
 * most up to date changes to the libraries and their usages.
 */

package com.example.emvwear.presentation
import android.app.Activity
import android.os.Bundle
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import android.view.ViewGroup
import android.widget.LinearLayout

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 1. Layout erstellen
        val layout = LinearLayout(this)
        layout.layoutParams = LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.MATCH_PARENT
        )

        // 2. Die WebView (der Browser) erstellen
        val browser = WebView(this)
        browser.layoutParams = LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.MATCH_PARENT
        )

        // 3. Browser-Einstellungen (WICHTIG!)
        browser.settings.javaScriptEnabled = true // Discord braucht JavaScript
        browser.settings.domStorageEnabled = true // Erlaubt Login-Speicherung
        browser.settings.useWideViewPort = true
        browser.settings.loadWithOverviewMode = true
        browser.settings.userAgentString = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/119.0.0.0 Safari/537.36"

        // Verhindert, dass ein externer Browser (wie Chrome) geöffnet wird
        browser.webViewClient = WebViewClient()

        // 4. Discord laden
        browser.loadUrl("https://discord.com/login")

        // In die App einfügen
        layout.addView(browser)
        setContentView(layout)
    }
}