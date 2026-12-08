package lab.droid.ios;

import java.io.File;
import java.util.Map;
import lab.droid.*;
import org.robovm.apple.coregraphics.*;
import org.robovm.apple.foundation.*;
import org.robovm.apple.uikit.*;
import org.robovm.apple.webkit.*;
import org.robovm.objc.block.*;

/**
 * WKWebView behind android.webkit.WebView: real pages, JavaScript, links, the page's dialogs and console, and the app's
 * JavaScript interfaces. A call to an interface goes through prompt(), the one synchronous way out of a WKWebView page,
 * so it returns the Java method's result the way Android's does.
 */
final class IWeb implements NWeb {
    private final IosBackend be;
    final WKWebView web;
    private Sink sink;
    private boolean appLoad;   // the next navigation is the app's own loadUrl/loadData, which Android doesn't offer to shouldOverrideUrlLoading
    private int progress = 100;
    private final WKUserContentController ucc;
    private final java.util.Set<String> bridged = new java.util.HashSet<String>();

    IWeb(IosBackend be, UIView host) {
        this.be = be;
        WKWebViewConfiguration cfg = new WKWebViewConfiguration();
        ucc = new WKUserContentController();
        ucc.addScriptMessageHandler(new WKScriptMessageHandlerAdapter() {
            @Override public void didReceiveScriptMessage(WKUserContentController c, WKScriptMessage m) {
                if (sink == null || m.getBody() == null) return;
                try {
                    org.json.JSONObject o = new org.json.JSONObject(m.getBody().toString());
                    sink.console(o.optInt("l"), o.optString("m"));
                } catch (Throwable t) { Droid.log("web console: " + m.getBody()); }
            }
        }, "lab");
        // console.log and friends reach the app's WebChromeClient (or the log), as on Android
        ucc.addUserScript(new WKUserScript("(function(){var L={log:0,info:0,warn:1,error:2,debug:3};Object.keys(L).forEach(function(k){var f=console[k];console[k]=function(){try{window.webkit.messageHandlers.lab.postMessage(JSON.stringify({l:L[k],m:Array.prototype.map.call(arguments,function(x){try{return typeof x==='object'?JSON.stringify(x):String(x);}catch(e){return String(x);}}).join(' ')}));}catch(e){}if(f)f.apply(console,arguments);};});})();", WKUserScriptInjectionTime.AtDocumentStart, false));
        cfg.setUserContentController(ucc);
        web = new WKWebView(host.getBounds(), cfg);
        web.setAutoresizingMask(UIViewAutoresizing.with(UIViewAutoresizing.FlexibleWidth, UIViewAutoresizing.FlexibleHeight));
        web.setAllowsLinkPreview(false);
        web.setNavigationDelegate(new WKNavigationDelegateAdapter() {
            @Override public void decidePolicyForNavigationAction(WKWebView w, WKNavigationAction a, VoidBlock1<WKNavigationActionPolicy> decide) {
                NSURL u = a.getRequest() == null ? null : a.getRequest().getURL();
                String url = u == null ? "" : u.getAbsoluteString(), scheme = u == null || u.getScheme() == null ? "" : u.getScheme().toLowerCase();
                boolean mine = appLoad; appLoad = false;
                boolean web = scheme.equals("http") || scheme.equals("https") || scheme.equals("file") || scheme.equals("about") || scheme.equals("data") || scheme.equals("blob");
                if (!mine && sink != null && sink.override(url, a.getNavigationType() == WKNavigationType.LinkActivated)) { decide.invoke(WKNavigationActionPolicy.Cancel); return; }
                // mailto:, tel:, market: and the like leave the page, as Android's WebView would hand them to the system
                if (!web) { be.openUrl(url); decide.invoke(WKNavigationActionPolicy.Cancel); return; }
                decide.invoke(WKNavigationActionPolicy.Allow);
            }
            @Override public void didStartProvisionalNavigation(WKWebView w, WKNavigation n) { progress = 10; if (sink != null) { sink.started(url()); sink.progress(10); } }
            @Override public void didFinishNavigation(WKWebView w, WKNavigation n) {
                progress = 100;
                if (sink != null) { sink.progress(100); String t = w.getTitle(); if (t != null && t.length() > 0) sink.title(t); sink.finished(url()); }
            }
            @Override public void didFailProvisionalNavigation(WKWebView w, WKNavigation n, NSError e) { fail(e); }
            @Override public void didFailNavigation(WKWebView w, WKNavigation n, NSError e) { fail(e); }
        });
        web.setUIDelegate(new WKUIDelegateAdapter() {
            @Override public void runJavaScriptAlertPanel(WKWebView w, String msg, WKFrameInfo f, final Runnable done) {
                if (sink != null && sink.dialog(0, url(), msg, null, new Answer() { public void answer(boolean ok, String t) { done.run(); } })) return;
                ask(msg, false, null, new Answer() { public void answer(boolean ok, String t) { done.run(); } });
            }
            @Override public void runJavaScriptConfirmPanel(WKWebView w, String msg, WKFrameInfo f, final VoidBooleanBlock done) {
                Answer a = new Answer() { public void answer(boolean ok, String t) { done.invoke(ok); } };
                if (sink != null && sink.dialog(1, url(), msg, null, a)) return;
                ask(msg, true, null, a);
            }
            @Override public void runJavaScriptTextInputPanel(WKWebView w, String msg, String def, WKFrameInfo f, final VoidBlock1<NSString> done) {
                if (msg != null && msg.startsWith(BRIDGE)) {
                    String r = null;
                    try {
                        org.json.JSONObject o = new org.json.JSONObject(msg.substring(BRIDGE.length()));
                        if (sink != null) r = sink.bridge(o.optString("o"), o.optString("m"), o.optJSONArray("a") == null ? "[]" : o.optJSONArray("a").toString());
                    } catch (Throwable t) { Droid.report("JavaScript interface call", t); }
                    done.invoke(r == null ? null : new NSString(r));
                    return;
                }
                Answer a = new Answer() { public void answer(boolean ok, String t) { done.invoke(ok ? new NSString(t == null ? "" : t) : null); } };
                if (sink != null && sink.dialog(2, url(), msg, def, a)) return;
                ask(msg, true, def == null ? "" : def, a);
            }
        });
        host.addSubview(web);
    }
    private static final String BRIDGE = "lab:bridge:";

    /** the page's own alert, confirm or prompt, when the app doesn't show one itself */
    private void ask(String msg, boolean cancel, String field, final Answer a) {
        final UIAlertController c = new UIAlertController(null, msg, UIAlertControllerStyle.Alert);
        if (field != null) { final String def = field; c.addTextField(new VoidBlock1<UITextField>() { public void invoke(UITextField t) { t.setText(def); } }); }
        c.addAction(new UIAlertAction("OK", UIAlertActionStyle.Default, new VoidBlock1<UIAlertAction>() {
            public void invoke(UIAlertAction x) { a.answer(true, c.getTextFields() == null || c.getTextFields().isEmpty() ? null : c.getTextFields().get(0).getText()); } }));
        if (cancel) c.addAction(new UIAlertAction("Cancel", UIAlertActionStyle.Cancel, new VoidBlock1<UIAlertAction>() { public void invoke(UIAlertAction x) { a.answer(false, null); } }));
        UIViewController top = be.vc; while (top.getPresentedViewController() != null) top = top.getPresentedViewController();
        top.presentViewController(c, true, null);
    }
    private void fail(NSError e) {
        progress = 100;
        if (sink == null || e == null || e.getCode() == -999) return;   // -999: cancelled by a newer load or by override
        sink.failed(url(), (int) e.getCode(), e.getLocalizedDescription());
    }

    /** file:///android_asset/x is the app's assets folder in the bundle */
    private NSURL nsurl(String url) {
        if (url == null) return null;
        if (url.startsWith("file:///android_asset/")) return new NSURL(new File(new File(be.bundleDir(), "assets"), url.substring(22)));
        if (url.startsWith("file:///android_res/")) return new NSURL(new File(new File(be.bundleDir(), "res"), url.substring(20)));
        return new NSURL(url);
    }
    public void webSink(Sink s) { sink = s; }
    public void loadHtml(String html, String baseUrl) { appLoad = true; web.loadHTMLString(html == null ? "" : html, baseUrl == null ? null : nsurl(baseUrl)); }
    public void loadUrl(String url, Map<String, String> headers) {
        NSURL u = nsurl(url); if (u == null) return;
        appLoad = true;
        if (u.isFileURL()) { NSURL dir = u.getAbsoluteString().contains("/assets/") ? new NSURL(new File(be.bundleDir(), "assets")) : new NSURL(new File(u.getPath()).getParentFile()); web.loadFileURL(u, dir); return; }
        NSMutableURLRequest r = new NSMutableURLRequest(u);
        if (headers != null) for (Map.Entry<String, String> e : headers.entrySet()) r.setHTTPHeaderField(e.getKey(), e.getValue());
        web.loadRequest(r);
    }
    public void evaluate(String js, final Value cb) {
        // Android hands back the result as JSON; ask the page for exactly that
        String wrapped = "(function(){try{var r=eval(" + org.json.JSONObject.quote(js == null ? "" : js) + ");return r===undefined?'null':JSON.stringify(r);}catch(e){return 'null';}})()";
        web.evaluateJavaScript(wrapped, new VoidBlock2<NSObject, NSError>() {
            public void invoke(NSObject r, NSError e) { if (cb != null) cb.value(r == null ? "null" : r.toString()); }
        });
    }
    public void bridgeObject(String name) {
        if (!bridged.add(name)) return;
        String n = org.json.JSONObject.quote(name);
        String js = "(function(n){window[n]=new Proxy({},{get:function(t,m){if(typeof m!=='string'||m==='then')return undefined;if(m==='toString')return function(){return '[object '+n+']';};return function(){var r=prompt('" + BRIDGE + "'+JSON.stringify({o:n,m:String(m),a:Array.prototype.slice.call(arguments)}));return r==null?undefined:JSON.parse(r);};}});})(" + n + ");";
        ucc.addUserScript(new WKUserScript(js, WKUserScriptInjectionTime.AtDocumentStart, false));
    }
    public void setJavaScript(boolean on) { web.getConfiguration().getPreferences().setJavaScriptEnabled(on); }
    public void setUserAgent(String ua) { web.setCustomUserAgent(ua); }
    public void goBack() { web.goBack(); }
    public void goForward() { web.goForward(); }
    public boolean canGoBack() { return web.canGoBack(); }
    public boolean canGoForward() { return web.canGoForward(); }
    public void reload() { web.reload(); }
    public void stop() { web.stopLoading(); }
    public String url() { NSURL u = web.getURL(); return u == null ? null : u.getAbsoluteString(); }
    public String title() { return web.getTitle(); }
    public int progress() { return progress; }
    public int contentHeight() { return (int) Math.round(web.getScrollView().getContentSize().getHeight()); }
    public void scrollBy(int dx, int dy) {
        UIScrollView s = web.getScrollView(); CGPoint o = s.getContentOffset(); float d = be.density();
        s.setContentOffset(new CGPoint(o.getX() + dx / d, Math.max(0, o.getY() + dy / d)), true);
    }
}
