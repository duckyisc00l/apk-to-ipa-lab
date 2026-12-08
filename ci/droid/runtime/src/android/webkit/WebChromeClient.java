package android.webkit;

import android.graphics.Bitmap;

/** Browser-chrome events a WebView reports to the app (progress, title, console). */
public class WebChromeClient {
    public WebChromeClient() {}
    public void onProgressChanged(WebView view, int newProgress) {}
    public void onReceivedTitle(WebView view, String title) {}
    public void onReceivedIcon(WebView view, Bitmap icon) {}
    public void onCloseWindow(WebView window) {}
    public Bitmap getDefaultVideoPoster() { return null; }
}
