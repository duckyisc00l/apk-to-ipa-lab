package android.webkit;

import android.content.Context;
import android.text.Html;
import android.util.AttributeSet;
import android.view.*;
import android.widget.*;
import java.io.*;
import java.util.*;
import lab.droid.Droid;

/**
 * Android's WebView. For now it shows a page's text (HTML through Html.fromHtml, scrollable) instead of running a
 * browser engine, so apps that build their screens around one (Markdown previews, help pages) start and show content.
 * Settings, clients, history and JavaScript interfaces behave as an app expects; scripts don't run.
 */
public class WebView extends AbsoluteLayout {
    public static final String SCHEME_TEL = "tel:", SCHEME_MAILTO = "mailto:", SCHEME_GEO = "geo:0,0?q=";
    public static final int RENDERER_PRIORITY_WAIVED = 0, RENDERER_PRIORITY_BOUND = 1, RENDERER_PRIORITY_IMPORTANT = 2;
    public interface FindListener { void onFindResultReceived(int activeMatchOrdinal, int numberOfMatches, boolean isDoneCounting); }
    public interface PictureListener { void onNewPicture(WebView view, android.graphics.Picture picture); }
    public static class HitTestResult {
        public static final int UNKNOWN_TYPE = 0, ANCHOR_TYPE = 1, PHONE_TYPE = 2, GEO_TYPE = 3, EMAIL_TYPE = 4, IMAGE_TYPE = 5, IMAGE_ANCHOR_TYPE = 6, SRC_ANCHOR_TYPE = 7, SRC_IMAGE_ANCHOR_TYPE = 8, EDIT_TEXT_TYPE = 9;
        public int getType() { return UNKNOWN_TYPE; }
        public String getExtra() { return null; }
    }
    public class WebViewTransport { private WebView mWebview; public synchronized void setWebView(WebView w) { mWebview = w; } public synchronized WebView getWebView() { return mWebview; } }

    private final WebSettings mSettings = new WebSettings();
    private final ScrollView mScroll;
    private final TextView mText;
    private WebViewClient mClient;
    private WebChromeClient mChrome;
    private final Map<String, Object> mJs = new HashMap<String, Object>();
    private final List<String> mHistory = new ArrayList<String>();
    private int mIndex = -1;
    private String mTitle;
    private DownloadListener mDownload;

    public WebView(Context c) { this(c, null); }
    public WebView(Context c, AttributeSet a) { this(c, a, 0); }
    public WebView(Context c, AttributeSet a, int s) { this(c, a, s, 0); }
    public WebView(Context c, AttributeSet a, int s, int r) {
        super(c, a, s, r);
        mScroll = new ScrollView(c);
        mText = new TextView(c);
        float d = c.getResources().getDisplayMetrics().density;
        mText.setPadding(Math.round(8 * d), Math.round(8 * d), Math.round(8 * d), Math.round(8 * d));
        mText.setTextSize(16);
        mScroll.addView(mText, new FrameLayout.LayoutParams(-1, -2));
        super.addView(mScroll, -1, new AbsoluteLayout.LayoutParams(-1, -1, 0, 0));
    }
    @Deprecated public WebView(Context c, AttributeSet a, int s, boolean privateBrowsing) { this(c, a, s, 0); }

    // the page view fills the WebView
    @Override protected void onMeasure(int widthSpec, int heightSpec) {
        int w = MeasureSpec.getMode(widthSpec) == MeasureSpec.UNSPECIFIED ? 0 : MeasureSpec.getSize(widthSpec);
        int h = MeasureSpec.getMode(heightSpec) == MeasureSpec.UNSPECIFIED ? 0 : MeasureSpec.getSize(heightSpec);
        mScroll.measure(MeasureSpec.makeMeasureSpec(w, MeasureSpec.EXACTLY), MeasureSpec.makeMeasureSpec(h, MeasureSpec.EXACTLY));
        setMeasuredDimension(resolveSize(Math.max(w, getSuggestedMinimumWidth()), widthSpec), resolveSize(Math.max(h, getSuggestedMinimumHeight()), heightSpec));
    }
    @Override protected void onLayout(boolean changed, int l, int t, int r, int b) { mScroll.layout(0, 0, r - l, b - t); }

    public WebSettings getSettings() { return mSettings; }
    public void setWebViewClient(WebViewClient c) { mClient = c; }
    public WebViewClient getWebViewClient() { return mClient; }
    public void setWebChromeClient(WebChromeClient c) { mChrome = c; }
    public WebChromeClient getWebChromeClient() { return mChrome; }
    public void setDownloadListener(DownloadListener l) { mDownload = l; }
    public void addJavascriptInterface(Object o, String name) { mJs.put(name, o); }
    public void removeJavascriptInterface(String name) { mJs.remove(name); }
    public static void setWebContentsDebuggingEnabled(boolean e) {}
    public static String getDefaultUserAgent(Context c) { return WebSettings.UA; }

    public void loadUrl(String url) { loadUrl(url, null); }
    public void loadUrl(String url, Map<String, String> headers) {
        if (url == null) return;
        if (url.startsWith("javascript:")) { Droid.missing("WebView JavaScript"); return; }
        String html = null;
        try {
            if (url.startsWith("file:///android_asset/")) html = read(getContext().getAssets().open(strip(url.substring(22))));
            else if (url.startsWith("file://")) html = read(new FileInputStream(strip(url.substring(7))));
        } catch (IOException e) { html = null; }
        if (html == null) { Droid.missing("WebView web page (shown as its address)"); html = "<p>" + Html.escapeHtml(url) + "</p>"; }
        show(url, html, true);
    }
    public void loadData(String data, String mime, String encoding) {
        String s = data == null ? "" : data;
        if ("base64".equalsIgnoreCase(encoding)) try { s = new String(android.util.Base64.decode(s, 0), "UTF-8"); } catch (Exception e) {}
        show("data:" + (mime == null ? "text/html" : mime), plain(mime) ? "<pre>" + Html.escapeHtml(s) + "</pre>" : s, true);
    }
    public void loadDataWithBaseURL(String base, String data, String mime, String encoding, String historyUrl) {
        show(historyUrl != null ? historyUrl : base != null ? base : "about:blank", plain(mime) ? "<pre>" + Html.escapeHtml(data == null ? "" : data) + "</pre>" : data == null ? "" : data, true);
    }
    public void postUrl(String url, byte[] postData) { loadUrl(url); }
    public void evaluateJavascript(String script, ValueCallback<String> cb) { Droid.missing("WebView JavaScript"); if (cb != null) cb.onReceiveValue("null"); }
    public void reload() { if (mIndex >= 0) show(mHistory.get(mIndex), mPage, false); }
    public void stopLoading() {}
    public boolean canGoBack() { return mIndex > 0; }
    public boolean canGoForward() { return mIndex >= 0 && mIndex < mHistory.size() - 1; }
    public boolean canGoBackOrForward(int steps) { int i = mIndex + steps; return i >= 0 && i < mHistory.size(); }
    public void goBack() { if (canGoBack()) { mIndex--; reloadUrl(); } }
    public void goForward() { if (canGoForward()) { mIndex++; reloadUrl(); } }
    public void goBackOrForward(int steps) { if (canGoBackOrForward(steps)) { mIndex += steps; reloadUrl(); } }
    private void reloadUrl() { String u = mHistory.get(mIndex); if (u.startsWith("file:")) { mHistory.remove(mIndex); mIndex--; loadUrl(u); } }
    public void clearHistory() { if (mIndex >= 0) { String u = mHistory.get(mIndex); mHistory.clear(); mHistory.add(u); mIndex = 0; } }
    public void clearCache(boolean includeDiskFiles) {}
    public void clearFormData() {}
    public void clearMatches() {}
    public void clearSslPreferences() {}
    public String getUrl() { return mIndex >= 0 ? mHistory.get(mIndex) : null; }
    public String getOriginalUrl() { return getUrl(); }
    public String getTitle() { return mTitle; }
    public int getProgress() { return 100; }
    public int getContentHeight() { return Math.round(mText.getMeasuredHeight() / getContext().getResources().getDisplayMetrics().density); }
    public float getScale() { return getContext().getResources().getDisplayMetrics().density; }
    public void setInitialScale(int percent) {}
    public boolean zoomIn() { return false; }
    public boolean zoomOut() { return false; }
    public void zoomBy(float f) {}
    public boolean pageUp(boolean top) { mScroll.fullScroll(View.FOCUS_UP); return true; }
    public boolean pageDown(boolean bottom) { mScroll.fullScroll(View.FOCUS_DOWN); return true; }
    public void flingScroll(int vx, int vy) {}
    public void findAllAsync(String find) {}
    public void findNext(boolean forward) {}
    public void setFindListener(FindListener l) {}
    public HitTestResult getHitTestResult() { return new HitTestResult(); }
    public void onPause() {}
    public void onResume() {}
    public void pauseTimers() {}
    public void resumeTimers() {}
    public void destroy() { mJs.clear(); }
    public void freeMemory() {}
    public void setNetworkAvailable(boolean up) {}
    public void setRendererPriorityPolicy(int p, boolean waivedWhenNotVisible) {}
    public android.os.Bundle saveState(android.os.Bundle out) { if (out != null) out.putString("lab.webview.url", getUrl()); return out; }
    public android.os.Bundle restoreState(android.os.Bundle in) { return in; }
    public void requestFocusNodeHref(android.os.Message m) {}
    public void requestImageRef(android.os.Message m) {}

    private String mPage = "";
    private void show(final String url, String html, boolean history) {
        if (mClient != null && history && !url.startsWith("data:") && !url.equals("about:blank") && mClient.shouldOverrideUrlLoading(this, url)) return;
        mPage = html == null ? "" : html;
        if (history) { while (mHistory.size() > mIndex + 1) mHistory.remove(mHistory.size() - 1); mHistory.add(url); mIndex = mHistory.size() - 1; }
        String body = mPage.replaceAll("(?is)<(script|style|head)[^>]*>.*?</\\1>", "");
        java.util.regex.Matcher t = java.util.regex.Pattern.compile("(?is)<title[^>]*>(.*?)</title>").matcher(mPage);
        mTitle = t.find() ? t.group(1).trim() : url;
        mText.setText(Html.fromHtml(body));
        mScroll.scrollTo(0, 0);
        final WebView self = this;
        post(new Runnable() { public void run() {
            if (mClient != null) { mClient.onPageStarted(self, url, null); mClient.onPageFinished(self, url); }
            if (mChrome != null) { mChrome.onProgressChanged(self, 100); mChrome.onReceivedTitle(self, mTitle); }
        }});
    }
    private static boolean plain(String mime) { return mime != null && mime.startsWith("text/plain"); }
    private static String strip(String path) { int q = path.indexOf('?'); if (q >= 0) path = path.substring(0, q); int h = path.indexOf('#'); if (h >= 0) path = path.substring(0, h); try { return java.net.URLDecoder.decode(path, "UTF-8"); } catch (Exception e) { return path; } }
    private static String read(InputStream in) throws IOException {
        ByteArrayOutputStream o = new ByteArrayOutputStream(); byte[] b = new byte[8192]; int n;
        try { while ((n = in.read(b)) > 0) o.write(b, 0, n); } finally { in.close(); }
        return o.toString("UTF-8");
    }
}
