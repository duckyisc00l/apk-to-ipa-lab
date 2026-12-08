package lab.droid;

import java.util.Map;

/**
 * A real browser engine behind android.webkit.WebView, where the platform has one (WKWebView on iPhone). A backend's
 * node for kind "web" hands one out through {@link Node#lab$web()}; where none is offered (the Linux bench) WebView
 * shows the page's text instead. Calls and callbacks run on the main thread.
 */
public interface NWeb {
    interface Sink {
        /** true: the app handles this link itself (WebViewClient.shouldOverrideUrlLoading) and the page doesn't move */
        boolean override(String url, boolean userGesture);
        void started(String url);
        void finished(String url);
        void failed(String url, int code, String description);
        void progress(int percent);
        void title(String title);
        /** a call from page JavaScript to an object the app added with addJavascriptInterface: method and JSON array of
         *  arguments in, the method's result as JSON out (null for none), synchronously as on Android */
        String bridge(String object, String method, String argsJson);
        /** the page's alert (0), confirm (1) or prompt (2); false: the app left it to the engine, which shows its own */
        boolean dialog(int kind, String url, String message, String defaultText, Answer answer);
        /** console.log and friends: level 0 log, 1 warning, 2 error, 3 debug */
        void console(int level, String message);
    }
    interface Answer { void answer(boolean ok, String text);
    }
    interface Value { void value(String json); }
    void webSink(Sink s);
    void loadHtml(String html, String baseUrl);
    void loadUrl(String url, Map<String, String> headers);
    void evaluate(String js, Value cb);
    /** make window.<name> forward method calls to the app's Java object, returning its result, from the next page on */
    void bridgeObject(String name);
    void setJavaScript(boolean on);
    void setUserAgent(String ua);
    void goBack();
    void goForward();
    boolean canGoBack();
    boolean canGoForward();
    void reload();
    void stop();
    String url();
    String title();
    int progress();
    int contentHeight();
    void scrollBy(int dx, int dy);
}
