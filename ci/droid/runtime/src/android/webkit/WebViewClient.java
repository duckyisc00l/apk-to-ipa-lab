package android.webkit;

import android.graphics.Bitmap;

/** Page events a WebView reports to the app. */
public class WebViewClient {
    public static final int ERROR_UNKNOWN = -1, ERROR_HOST_LOOKUP = -2, ERROR_CONNECT = -6, ERROR_TIMEOUT = -8, ERROR_UNSUPPORTED_SCHEME = -10, ERROR_FILE_NOT_FOUND = -14;
    public WebViewClient() {}
    @Deprecated public boolean shouldOverrideUrlLoading(WebView view, String url) { return false; }
    public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) { return shouldOverrideUrlLoading(view, request.getUrl().toString()); }
    public void onReceivedError(WebView view, WebResourceRequest request, WebResourceError error) { if (request.isForMainFrame()) onReceivedError(view, error.getErrorCode(), String.valueOf(error.getDescription()), request.getUrl().toString()); }
    public void onReceivedHttpError(WebView view, WebResourceRequest request, WebResourceResponse response) {}
    @Deprecated public WebResourceResponse shouldInterceptRequest(WebView view, String url) { return null; }
    public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest request) { return shouldInterceptRequest(view, request.getUrl().toString()); }
    public void onPageStarted(WebView view, String url, Bitmap favicon) {}
    public void onPageFinished(WebView view, String url) {}
    public void onLoadResource(WebView view, String url) {}
    public void onPageCommitVisible(WebView view, String url) {}
    @Deprecated public void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {}
    public void onScaleChanged(WebView view, float oldScale, float newScale) {}
    public void doUpdateVisitedHistory(WebView view, String url, boolean isReload) {}
}
