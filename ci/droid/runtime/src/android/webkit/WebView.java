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
 * Android's WebView. Where the platform has a browser engine (WKWebView on iPhone, through {@link lab.droid.NWeb}) pages
 * load and run for real: scripts, evaluateJavascript, addJavascriptInterface (calls from the page reach the app's
 * object), WebViewClient and WebChromeClient callbacks, back and forward. Where it has none (the Linux bench) it shows
 * the page's text (HTML through Html.fromHtml, scrollable), so screens built around one still start and show content.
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
    private ScrollView mScroll;
    private TextView mText;
    /** the real engine, or null where the platform has none */
    private final lab.droid.NWeb mWeb;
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
        lab.droid.NView nv = nv();
        mWeb = nv instanceof lab.droid.Node ? ((lab.droid.Node) nv).lab$web() : null;
        if (mWeb != null) { mWeb.webSink(new Sink()); mSettings.lab$attach(mWeb); return; }
        mScroll = new ScrollView(c);
        mText = new TextView(c);
        float d = c.getResources().getDisplayMetrics().density;
        mText.setPadding(Math.round(8 * d), Math.round(8 * d), Math.round(8 * d), Math.round(8 * d));
        mText.setTextSize(16);
        mScroll.addView(mText, new FrameLayout.LayoutParams(-1, -2));
        super.addView(mScroll, -1, new AbsoluteLayout.LayoutParams(-1, -1, 0, 0));
    }
    @Deprecated public WebView(Context c, AttributeSet a, int s, boolean privateBrowsing) { this(c, a, s, 0); }

    @Override protected String lab$kind() { return "web"; }

    // the page view fills the WebView
    @Override protected void onMeasure(int widthSpec, int heightSpec) {
        if (mWeb != null) { setMeasuredDimension(getDefaultSize(getSuggestedMinimumWidth(), widthSpec), getDefaultSize(getSuggestedMinimumHeight(), heightSpec)); return; }
        int w = MeasureSpec.getMode(widthSpec) == MeasureSpec.UNSPECIFIED ? 0 : MeasureSpec.getSize(widthSpec);
        int h = MeasureSpec.getMode(heightSpec) == MeasureSpec.UNSPECIFIED ? 0 : MeasureSpec.getSize(heightSpec);
        mScroll.measure(MeasureSpec.makeMeasureSpec(w, MeasureSpec.EXACTLY), MeasureSpec.makeMeasureSpec(h, MeasureSpec.EXACTLY));
        setMeasuredDimension(resolveSize(Math.max(w, getSuggestedMinimumWidth()), widthSpec), resolveSize(Math.max(h, getSuggestedMinimumHeight()), heightSpec));
    }
    @Override protected void onLayout(boolean changed, int l, int t, int r, int b) { if (mScroll != null) mScroll.layout(0, 0, r - l, b - t); }

    public WebSettings getSettings() { return mSettings; }
    public void setWebViewClient(WebViewClient c) { mClient = c; }
    public WebViewClient getWebViewClient() { return mClient; }
    public void setWebChromeClient(WebChromeClient c) { mChrome = c; }
    public WebChromeClient getWebChromeClient() { return mChrome; }
    public void setDownloadListener(DownloadListener l) { mDownload = l; }
    public void addJavascriptInterface(Object o, String name) { synchronized (lab$all) { lab$all.add(new java.lang.ref.WeakReference<WebView>(this)); } mJs.put(name, o); if (mWeb != null) mWeb.bridgeObject(name); }
    public void removeJavascriptInterface(String name) { mJs.remove(name); }
    public static void setWebContentsDebuggingEnabled(boolean e) {}
    /** Pages are shown by the iPhone's WebKit, which keeps up with current web features; apps that check the WebView
     *  version (to refuse an outdated one) are told a current one */
    /** the class loader of the web view's code: here that is the runtime's own */
    public static ClassLoader getWebViewClassLoader() { return WebView.class.getClassLoader(); }
    public static android.content.pm.PackageInfo getCurrentWebViewPackage() {
        android.content.pm.PackageInfo p = new android.content.pm.PackageInfo();
        p.packageName = "com.android.webview"; p.versionName = "130.0.6723.58"; p.versionCode = 672305800;
        p.applicationInfo = new android.content.pm.ApplicationInfo(); p.applicationInfo.packageName = p.packageName;
        return p;
    }
    public static String getDefaultUserAgent(Context c) { return WebSettings.UA; }

    public void loadUrl(String url) { loadUrl(url, null); }
    public void loadUrl(String url, Map<String, String> headers) {
        if (url == null) return;
        if (offline(url)) return;
        if (mWeb != null) {
            if (url.startsWith("javascript:")) { String js = url.substring(11); try { js = java.net.URLDecoder.decode(js.replace("+", "%2B"), "UTF-8"); } catch (Exception e) {} mWeb.evaluate(js, null); }
            else mWeb.loadUrl(url, headers);
            return;
        }
        if (url.startsWith("javascript:")) { Droid.missing("WebView JavaScript"); return; }
        String html = null;
        try {
            if (url.startsWith("file:///android_asset/")) html = read(getContext().getAssets().open(strip(url.substring(22))));
            else if (url.startsWith("file://")) html = read(new FileInputStream(strip(url.substring(7))));
        } catch (IOException e) { html = null; }
        if (html == null) { Droid.missing("WebView web page (shown as its address)"); html = "<p>" + Html.escapeHtml(url) + "</p>"; }
        show(url, html, true);
    }
    /** the converter's offline setting (lab.droid.Offline): a page from the internet fails as Android's WebView does
     *  with no network (ERROR_HOST_LOOKUP, net::ERR_INTERNET_DISCONNECTED) and a short notice shows in its place */
    private boolean offline(final String url) {
        if (!lab.droid.Offline.on() || !(url.startsWith("http://") || url.startsWith("https://"))) return false;
        String h = android.net.Uri.parse(url).getHost();
        if (h != null && (h.equals("localhost") || h.startsWith("127."))) return false;
        String page = "<html><head><meta name='viewport' content='width=device-width'></head><body style='font-family:-apple-system,sans-serif;"
            + "color:#555;text-align:center;padding-top:30vh'><p style='font-size:20px'>No internet</p><p>" + Html.escapeHtml(url) + "</p></body></html>";
        if (mWeb != null) mWeb.loadHtml(page, null); else show(url, page, true);
        post(new Runnable() { public void run() {
            if (mClient != null) mClient.onReceivedError(WebView.this, new Request(url, false), new WebResourceError() {
                public int getErrorCode() { return WebViewClient.ERROR_HOST_LOOKUP; } public CharSequence getDescription() { return "net::ERR_INTERNET_DISCONNECTED"; } });
        }});
        return true;
    }
    public void loadData(String data, String mime, String encoding) {
        String s = data == null ? "" : data;
        if ("base64".equalsIgnoreCase(encoding)) try { s = new String(android.util.Base64.decode(s, 0), "UTF-8"); } catch (Exception e) {}
        if (mWeb != null) { mWeb.loadHtml(plain(mime) ? "<pre>" + Html.escapeHtml(s) + "</pre>" : s, null); return; }
        show("data:" + (mime == null ? "text/html" : mime), plain(mime) ? "<pre>" + Html.escapeHtml(s) + "</pre>" : s, true);
    }
    public void loadDataWithBaseURL(String base, String data, String mime, String encoding, String historyUrl) {
        if (mWeb != null) { String d = data == null ? "" : data; mWeb.loadHtml(plain(mime) ? "<pre>" + Html.escapeHtml(d) + "</pre>" : d, base); return; }
        show(historyUrl != null ? historyUrl : base != null ? base : "about:blank", plain(mime) ? "<pre>" + Html.escapeHtml(data == null ? "" : data) + "</pre>" : data == null ? "" : data, true);
    }
    public void postUrl(String url, byte[] postData) { loadUrl(url); }
    public void evaluateJavascript(String script, final ValueCallback<String> cb) {
        if (mWeb != null) { mWeb.evaluate(script, cb == null ? null : new lab.droid.NWeb.Value() { public void value(String json) { cb.onReceiveValue(json == null ? "null" : json); } }); return; }
        Droid.missing("WebView JavaScript"); if (cb != null) cb.onReceiveValue("null"); }
    public void reload() { if (mWeb != null) { mWeb.reload(); return; } if (mIndex >= 0) show(mHistory.get(mIndex), mPage, false); }
    public void stopLoading() { if (mWeb != null) mWeb.stop(); }
    public boolean canGoBack() { return mWeb != null ? mWeb.canGoBack() : mIndex > 0; }
    public boolean canGoForward() { return mWeb != null ? mWeb.canGoForward() : mIndex >= 0 && mIndex < mHistory.size() - 1; }
    public boolean canGoBackOrForward(int steps) { int i = mIndex + steps; return i >= 0 && i < mHistory.size(); }
    public void goBack() { if (mWeb != null) { mWeb.goBack(); return; } if (canGoBack()) { mIndex--; reloadUrl(); } }
    public void goForward() { if (mWeb != null) { mWeb.goForward(); return; } if (canGoForward()) { mIndex++; reloadUrl(); } }
    public void goBackOrForward(int steps) { if (mWeb != null) { for (int i = 0; i < Math.abs(steps); i++) if (steps < 0) mWeb.goBack(); else mWeb.goForward(); return; } if (canGoBackOrForward(steps)) { mIndex += steps; reloadUrl(); } }
    private void reloadUrl() { String u = mHistory.get(mIndex); if (u.startsWith("file:")) { mHistory.remove(mIndex); mIndex--; loadUrl(u); } }
    public void clearHistory() { if (mIndex >= 0) { String u = mHistory.get(mIndex); mHistory.clear(); mHistory.add(u); mIndex = 0; } }
    public void clearCache(boolean includeDiskFiles) {}
    public void clearFormData() {}
    public void clearMatches() {}
    public void clearSslPreferences() {}
    public String getUrl() { if (mWeb != null) return mWeb.url(); return mIndex >= 0 ? mHistory.get(mIndex) : null; }
    public String getOriginalUrl() { return getUrl(); }
    public String getTitle() { return mWeb != null ? mWeb.title() : mTitle; }
    public int getProgress() { return mWeb != null ? mWeb.progress() : 100; }
    public int getContentHeight() { if (mWeb != null) return mWeb.contentHeight(); return Math.round(mText.getMeasuredHeight() / getContext().getResources().getDisplayMetrics().density); }
    public float getScale() { return getContext().getResources().getDisplayMetrics().density; }
    public void setInitialScale(int percent) {}
    public boolean zoomIn() { return false; }
    public boolean zoomOut() { return false; }
    public void zoomBy(float f) {}
    public boolean pageUp(boolean top) { if (mWeb != null) { mWeb.scrollBy(0, -getHeight()); return true; } mScroll.fullScroll(View.FOCUS_UP); return true; }
    public boolean pageDown(boolean bottom) { if (mWeb != null) { mWeb.scrollBy(0, getHeight()); return true; } mScroll.fullScroll(View.FOCUS_DOWN); return true; }
    public void flingScroll(int vx, int vy) { if (mWeb != null) mWeb.scrollBy(vx / 4, vy / 4); }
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
    // as Android: the state goes into the bundle and the call answers with the history list (null when there is nothing to save)
    public WebBackForwardList saveState(android.os.Bundle out) {
        if (out == null) throw new NullPointerException();
        String u = getUrl(); if (u == null) return null;
        out.putString("lab.webview.url", u); return copyBackForwardList();
    }
    public WebBackForwardList restoreState(android.os.Bundle in) {
        if (in == null) throw new NullPointerException();
        String u = in.getString("lab.webview.url"); if (u == null) return null;
        loadUrl(u); return copyBackForwardList();
    }
    public WebBackForwardList copyBackForwardList() {
        List<WebHistoryItem> items = new ArrayList<WebHistoryItem>(); int current;
        if (mWeb != null) { String u = mWeb.url(); if (u != null) items.add(new WebHistoryItem(u, mWeb.title())); current = items.size() - 1; }
        else { for (int i = 0; i < mHistory.size(); i++) items.add(new WebHistoryItem(mHistory.get(i), i == mIndex ? mTitle : null)); current = mIndex; }
        return new WebBackForwardList(items, current);
    }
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
    /** the engine's events, turned into the app's WebViewClient and WebChromeClient calls */
    private final class Sink implements lab.droid.NWeb.Sink {
        public boolean override(final String url, final boolean gesture) {
            if (url != null && lab.droid.Offline.on()) {   // the app may handle the link itself; else no page from the internet
                if (mClient != null && mClient.shouldOverrideUrlLoading(WebView.this, new Request(url, gesture))) return true;
                return offline(url);
            }
            if (mClient == null) return false;
            return mClient.shouldOverrideUrlLoading(WebView.this, new Request(url, gesture));
        }
        public void started(String url) { if (mClient != null) mClient.onPageStarted(WebView.this, url, null); }
        public void finished(String url) { if (mClient != null) mClient.onPageFinished(WebView.this, url); }
        public void failed(final String url, final int code, final String desc) {
            if (mClient != null) mClient.onReceivedError(WebView.this, new Request(url, false), new WebResourceError() {
                public int getErrorCode() { return code; } public CharSequence getDescription() { return desc; } });
        }
        public void progress(int p) { if (mChrome != null) mChrome.onProgressChanged(WebView.this, p); }
        public void title(String t) { if (mChrome != null) mChrome.onReceivedTitle(WebView.this, t); }
        public boolean dialog(int kind, String url, String message, String def, final lab.droid.NWeb.Answer answer) {
            if (mChrome == null) return false;
            if (kind == 2) {
                final JsPromptResult r = new JsPromptResult(new JsResult.ResultReceiver() { public void onJsResultComplete(JsResult res) { answer.answer(res.getResult(), ((JsPromptResult) res).getStringResult()); } });
                return mChrome.onJsPrompt(WebView.this, url, message, def, r);
            }
            final JsResult r = new JsResult(new JsResult.ResultReceiver() { public void onJsResultComplete(JsResult res) { answer.answer(res.getResult(), null); } });
            return kind == 0 ? mChrome.onJsAlert(WebView.this, url, message, r) : mChrome.onJsConfirm(WebView.this, url, message, r);
        }
        public void console(int level, String message) {
            ConsoleMessage.MessageLevel l = level == 1 ? ConsoleMessage.MessageLevel.WARNING : level == 2 ? ConsoleMessage.MessageLevel.ERROR : level == 3 ? ConsoleMessage.MessageLevel.DEBUG : ConsoleMessage.MessageLevel.LOG;
            if (mChrome == null || !mChrome.onConsoleMessage(new ConsoleMessage(message, getUrl(), 0, l))) Droid.log("web console: " + message);
        }
        public String bridge(String object, String method, String argsJson) { return lab$bridge(object, method, argsJson); }
    }
    /** the lab's bench (step jsbridge): a page's call to a JavaScript interface, on the newest web view that has it */
    private static final List<java.lang.ref.WeakReference<WebView>> lab$all = new ArrayList<java.lang.ref.WeakReference<WebView>>();
    public static String lab$bridgeNewest(String object, String method, String argsJson) {
        synchronized (lab$all) { for (int i = lab$all.size() - 1; i >= 0; i--) { WebView w = lab$all.get(i).get(); if (w != null && w.mJs.containsKey(object)) return w.lab$bridge(object, method, argsJson); } }
        return "no web view has " + object;
    }
    private String lab$bridge(String object, String method, String argsJson) {
        {
            Object o = mJs.get(object);
            boolean tr = System.getenv("LAB_THREADS") != null;   // the lab's Simulator runs
            if (o == null) { if (tr) Droid.log("droid-web: no interface " + object + " on this web view (it has " + mJs.keySet() + ")"); return null; }
            List<Object> args = Json.array(argsJson);
            java.lang.reflect.Method best = null;
            for (java.lang.reflect.Method m : o.getClass().getMethods()) {
                if (!m.getName().equals(method) || m.getParameterTypes().length != args.size()) continue;
                if (best == null || m.isAnnotationPresent(JavascriptInterface.class)) best = m;
            }
            if (best == null) { Droid.missing("WebView JavaScript call " + object + "." + method); return null; }
            Class<?>[] types = best.getParameterTypes();
            Object[] a = new Object[types.length];
            for (int i = 0; i < a.length; i++) a[i] = Json.as(args.get(i), types[i]);
            if (tr) Droid.log("droid-web: " + object + "." + method + " is " + best + " on " + o.getClass().getName());
            if (tr) {   // shortcut: Unity Ads diagnosis (Dec 30); take out once Capybara's ads start
                StackTraceElement[] st = Thread.currentThread().getStackTrace();
                Droid.log("droid-web: stack here " + st.length + " frames, top " + (st.length > 0 ? st[0] : null) + ", " + (st.length > 1 ? st[1] : null));
                try {
                    Class<?> wb = Class.forName("com.unity3d.services.core.webview.bridge.WebViewBridge");
                    java.lang.reflect.Field f = wb.getDeclaredField("_classTable"); f.setAccessible(true); Object t = f.get(null);
                    Droid.log("droid-web: Unity class table " + (t == null ? "null" : ((Map<?, ?>) t).keySet() + " Sdk=" + ((Map<?, ?>) t).get("com.unity3d.services.core.api.Sdk")));
                    Class<?> sdk = Class.forName("com.unity3d.services.core.api.Sdk"); Class<?> ex = Class.forName("com.unity3d.services.core.webview.bridge.WebViewExposed");
                    int n = 0, k = 0; for (java.lang.reflect.Method m : sdk.getMethods()) { n++; if (m.getAnnotation((Class) ex) != null) k++; }
                    Droid.log("droid-web: Sdk has " + n + " public methods, " + k + " marked WebViewExposed; package " + sdk.getPackage());
                } catch (Throwable x) { Droid.log("droid-web: Unity look failed: " + x); }
            }
            try { Object rv = best.invoke(o, a); if (tr) Droid.log("droid-web: " + method + " returned " + rv); return Json.of(best.getReturnType() == void.class ? null : rv, best.getReturnType() == void.class); }
            catch (java.lang.reflect.InvocationTargetException e) { Droid.report("WebView JavaScript interface " + object + "." + method, e.getCause()); }
            catch (Exception e) { Droid.report("WebView JavaScript interface " + object + "." + method, e); }
            return null;
        }
    }
    private static final class Request implements WebResourceRequest {
        private final String url; private final boolean gesture;
        Request(String url, boolean gesture) { this.url = url; this.gesture = gesture; }
        public android.net.Uri getUrl() { return android.net.Uri.parse(url); }
        public boolean isForMainFrame() { return true; }
        public boolean isRedirect() { return false; }
        public boolean hasGesture() { return gesture; }
        public String getMethod() { return "GET"; }
        public Map<String, String> getRequestHeaders() { return Collections.emptyMap(); }
    }
    /** just enough JSON for the arguments of a call from the page: strings, numbers, booleans, null, nested arrays and objects as text */
    static final class Json {
        private final String s; private int i;
        private Json(String s) { this.s = s; }
        static List<Object> array(String s) {
            List<Object> out = new ArrayList<Object>();
            if (s == null) return out;
            Json j = new Json(s); j.ws();
            if (j.i >= s.length() || s.charAt(j.i) != '[') return out;
            j.i++; j.ws();
            if (j.i < s.length() && s.charAt(j.i) == ']') return out;
            while (j.i < s.length()) { out.add(j.value()); j.ws(); if (j.i < s.length() && s.charAt(j.i) == ',') { j.i++; j.ws(); } else break; }
            return out;
        }
        private void ws() { while (i < s.length() && s.charAt(i) <= ' ') i++; }
        private Object value() {
            char c = s.charAt(i);
            if (c == '"') return str();
            if (c == '[' || c == '{') { int start = i; skip(); return s.substring(start, i); }
            int start = i; while (i < s.length() && ",]} \t\r\n".indexOf(s.charAt(i)) < 0) i++;
            String t = s.substring(start, i);
            if (t.equals("null")) return null; if (t.equals("true")) return Boolean.TRUE; if (t.equals("false")) return Boolean.FALSE;
            try { return Double.valueOf(t); } catch (NumberFormatException e) { return t; }
        }
        private String str() {
            StringBuilder b = new StringBuilder(); i++;
            while (i < s.length()) {
                char c = s.charAt(i++);
                if (c == '"') break;
                if (c != '\\' || i >= s.length()) { b.append(c); continue; }
                char e = s.charAt(i++);
                switch (e) {
                    case 'n': b.append('\n'); break; case 't': b.append('\t'); break; case 'r': b.append('\r'); break;
                    case 'b': b.append('\b'); break; case 'f': b.append('\f'); break;
                    case 'u': if (i + 4 <= s.length()) { b.append((char) Integer.parseInt(s.substring(i, i + 4), 16)); i += 4; } break;
                    default: b.append(e);
                }
            }
            return b.toString();
        }
        private void skip() {
            int depth = 0;
            while (i < s.length()) {
                char c = s.charAt(i);
                if (c == '"') { str(); continue; }
                i++;
                if (c == '[' || c == '{') depth++;
                else if ((c == ']' || c == '}') && --depth == 0) return;
            }
        }
        static Object as(Object v, Class<?> t) {
            if (t == String.class) return v == null ? null : v instanceof Double && ((Double) v) == Math.rint((Double) v) && !Double.isInfinite((Double) v) ? String.valueOf(((Double) v).longValue()) : String.valueOf(v);
            double d = v instanceof Double ? (Double) v : v instanceof Boolean ? (((Boolean) v) ? 1 : 0) : v instanceof String ? parse((String) v) : 0;
            if (t == int.class || t == Integer.class) return (int) d;
            if (t == long.class || t == Long.class) return (long) d;
            if (t == double.class || t == Double.class) return d;
            if (t == float.class || t == Float.class) return (float) d;
            if (t == short.class || t == Short.class) return (short) d;
            if (t == byte.class || t == Byte.class) return (byte) d;
            if (t == boolean.class || t == Boolean.class) return v instanceof Boolean ? v : d != 0 || "true".equals(v);
            if (t == char.class || t == Character.class) return v instanceof String && ((String) v).length() > 0 ? ((String) v).charAt(0) : (char) d;
            return t.isInstance(v) ? v : null;
        }
        /** a method's result for the page: JSON text, or null for undefined */
        static String of(Object v, boolean isVoid) {
            if (isVoid || v == null) return null;
            if (v instanceof Boolean) return v.toString();
            if (v instanceof Number) { double d = ((Number) v).doubleValue(); return Double.isNaN(d) || Double.isInfinite(d) ? "null" : v instanceof Double || v instanceof Float ? String.valueOf(d) : v.toString(); }
            String t = String.valueOf(v); StringBuilder b = new StringBuilder(t.length() + 2).append('"');
            for (int i = 0; i < t.length(); i++) {
                char c = t.charAt(i);
                switch (c) {
                    case '"': b.append("\\\""); break; case '\\': b.append("\\\\"); break;
                    case '\n': b.append("\\n"); break; case '\r': b.append("\\r"); break; case '\t': b.append("\\t"); break;
                    default: if (c < 0x20 || c == 0x2028 || c == 0x2029) b.append(String.format("\\u%04x", (int) c)); else b.append(c);
                }
            }
            return b.append('"').toString();
        }
        private static double parse(String s) { try { return Double.parseDouble(s); } catch (NumberFormatException e) { return 0; } }
    }
    private static boolean plain(String mime) { return mime != null && mime.startsWith("text/plain"); }
    private static String strip(String path) { int q = path.indexOf('?'); if (q >= 0) path = path.substring(0, q); int h = path.indexOf('#'); if (h >= 0) path = path.substring(0, h); try { return java.net.URLDecoder.decode(path, "UTF-8"); } catch (Exception e) { return path; } }
    private static String read(InputStream in) throws IOException {
        ByteArrayOutputStream o = new ByteArrayOutputStream(); byte[] b = new byte[8192]; int n;
        try { while ((n = in.read(b)) > 0) o.write(b, 0, n); } finally { in.close(); }
        return o.toString("UTF-8");
    }
    /** printing the page: the platform's web view prints itself (its own print layout), else nothing to print */
    public android.print.PrintDocumentAdapter createPrintDocumentAdapter(String name) { return new LabPrintAdapter(this); }
    public android.print.PrintDocumentAdapter createPrintDocumentAdapter() { return createPrintDocumentAdapter("Document"); }
    public static final class LabPrintAdapter extends android.print.PrintDocumentAdapter {
        private final WebView w; LabPrintAdapter(WebView w) { this.w = w; }
        public boolean print(String name) { return w.mWeb != null && w.mWeb.print(name); }
        public void onLayout(android.print.PrintAttributes o, android.print.PrintAttributes n, android.os.CancellationSignal c, LayoutResultCallback cb, android.os.Bundle e) { cb.onLayoutFailed("This page prints from iPhone's print sheet"); }
        public void onWrite(android.print.PageRange[] p, android.os.ParcelFileDescriptor d, android.os.CancellationSignal c, WriteResultCallback cb) { cb.onWriteFailed("This page prints from iPhone's print sheet"); }
    }
}
