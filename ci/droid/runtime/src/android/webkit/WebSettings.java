package android.webkit;

import android.content.Context;

/** A WebView's settings. Android's class is abstract; here it keeps the values an app sets and reads back. */
public class WebSettings {
    public enum LayoutAlgorithm { NORMAL, SINGLE_COLUMN, NARROW_COLUMNS, TEXT_AUTOSIZING }
    public enum ZoomDensity { FAR, MEDIUM, CLOSE }
    public enum RenderPriority { NORMAL, HIGH, LOW }
    public enum PluginState { ON, ON_DEMAND, OFF }
    public enum TextSize { SMALLEST, SMALLER, NORMAL, LARGER, LARGEST }
    public static final int LOAD_DEFAULT = -1, LOAD_NORMAL = 0, LOAD_CACHE_ELSE_NETWORK = 1, LOAD_NO_CACHE = 2, LOAD_CACHE_ONLY = 3;
    public static final int MIXED_CONTENT_ALWAYS_ALLOW = 0, MIXED_CONTENT_NEVER_ALLOW = 1, MIXED_CONTENT_COMPATIBILITY_MODE = 2;
    public static final int FORCE_DARK_OFF = 0, FORCE_DARK_AUTO = 1, FORCE_DARK_ON = 2;
    static final String UA = "Mozilla/5.0 (Linux; Android 14) AppleWebKit/537.36 (KHTML, like Gecko) Version/4.0 Chrome/120.0 Mobile Safari/537.36";

    private boolean js, dom, db, fileAccess = true, contentAccess = true, zoom = true, builtInZoom, displayZoom = true, wide, overview, images = true, blockImages, blockNet, multi, jsWindows, gesture = true, geo = true, safe = true, darkening;
    private int textZoom = 100, cacheMode = LOAD_DEFAULT, mixed = MIXED_CONTENT_NEVER_ALLOW, fontSize = 16, fixedFontSize = 13, minFontSize = 8, minLogicalFontSize = 8, forceDark = FORCE_DARK_AUTO;
    private String ua = UA, encoding = "UTF-8", standardFont = "sans-serif";
    private LayoutAlgorithm layout = LayoutAlgorithm.NARROW_COLUMNS;

    public WebSettings() {}
    public static String getDefaultUserAgent(Context c) { return UA; }

    /** the real engine, when the platform has one; settings that change how pages run are pushed to it */
    lab.droid.NWeb lab$engine;
    void lab$attach(lab.droid.NWeb w) { lab$engine = w; w.setJavaScript(js); if (ua != UA) w.setUserAgent(ua); }
    public void setJavaScriptEnabled(boolean f) { js = f; if (lab$engine != null) lab$engine.setJavaScript(f); } public boolean getJavaScriptEnabled() { return js; }
    public void setDomStorageEnabled(boolean f) { dom = f; } public boolean getDomStorageEnabled() { return dom; }
    public void setDatabaseEnabled(boolean f) { db = f; } public boolean getDatabaseEnabled() { return db; }
    /** does nothing since Android 4.4 (the web view keeps its own storage), and here too */
    @Deprecated public void setDatabasePath(String p) {}
    public void setAllowFileAccess(boolean f) { fileAccess = f; } public boolean getAllowFileAccess() { return fileAccess; }
    public void setAllowContentAccess(boolean f) { contentAccess = f; } public boolean getAllowContentAccess() { return contentAccess; }
    public void setAllowFileAccessFromFileURLs(boolean f) {} public void setAllowUniversalAccessFromFileURLs(boolean f) {}
    public void setSupportZoom(boolean f) { zoom = f; } public boolean supportZoom() { return zoom; }
    public void setBuiltInZoomControls(boolean f) { builtInZoom = f; } public boolean getBuiltInZoomControls() { return builtInZoom; }
    public void setDisplayZoomControls(boolean f) { displayZoom = f; } public boolean getDisplayZoomControls() { return displayZoom; }
    public void setUseWideViewPort(boolean f) { wide = f; } public boolean getUseWideViewPort() { return wide; }
    public void setLoadWithOverviewMode(boolean f) { overview = f; } public boolean getLoadWithOverviewMode() { return overview; }
    public void setLoadsImagesAutomatically(boolean f) { images = f; } public boolean getLoadsImagesAutomatically() { return images; }
    public void setBlockNetworkImage(boolean f) { blockImages = f; } public boolean getBlockNetworkImage() { return blockImages; }
    public void setBlockNetworkLoads(boolean f) { blockNet = f; } public boolean getBlockNetworkLoads() { return blockNet; }
    public void setSupportMultipleWindows(boolean f) { multi = f; } public boolean supportMultipleWindows() { return multi; }
    public void setJavaScriptCanOpenWindowsAutomatically(boolean f) { jsWindows = f; } public boolean getJavaScriptCanOpenWindowsAutomatically() { return jsWindows; }
    public void setMediaPlaybackRequiresUserGesture(boolean f) { gesture = f; } public boolean getMediaPlaybackRequiresUserGesture() { return gesture; }
    public void setGeolocationEnabled(boolean f) { geo = f; }
    public void setSafeBrowsingEnabled(boolean f) { safe = f; } public boolean getSafeBrowsingEnabled() { return safe; }
    public void setAlgorithmicDarkeningAllowed(boolean f) { darkening = f; } public boolean isAlgorithmicDarkeningAllowed() { return darkening; }
    public void setTextZoom(int z) { textZoom = z; } public int getTextZoom() { return textZoom; }
    public void setCacheMode(int m) { cacheMode = m; } public int getCacheMode() { return cacheMode; }
    public void setMixedContentMode(int m) { mixed = m; } public int getMixedContentMode() { return mixed; }
    public void setForceDark(int m) { forceDark = m; } public int getForceDark() { return forceDark; }
    public void setDefaultFontSize(int s) { fontSize = s; } public int getDefaultFontSize() { return fontSize; }
    public void setDefaultFixedFontSize(int s) { fixedFontSize = s; } public int getDefaultFixedFontSize() { return fixedFontSize; }
    public void setMinimumFontSize(int s) { minFontSize = s; } public int getMinimumFontSize() { return minFontSize; }
    public void setMinimumLogicalFontSize(int s) { minLogicalFontSize = s; } public int getMinimumLogicalFontSize() { return minLogicalFontSize; }
    public void setUserAgentString(String s) { ua = s == null ? UA : s; if (lab$engine != null) lab$engine.setUserAgent(ua); } public String getUserAgentString() { return ua; }
    public void setDefaultTextEncodingName(String s) { encoding = s; } public String getDefaultTextEncodingName() { return encoding; }
    public void setStandardFontFamily(String s) { standardFont = s; } public String getStandardFontFamily() { return standardFont; }
    public void setLayoutAlgorithm(LayoutAlgorithm l) { layout = l; } public LayoutAlgorithm getLayoutAlgorithm() { return layout; }
    @Deprecated public void setAppCacheEnabled(boolean f) {} @Deprecated public void setPluginState(PluginState s) {} @Deprecated public void setRenderPriority(RenderPriority p) {}
    @Deprecated public void setSaveFormData(boolean f) {} @Deprecated public void setSavePassword(boolean f) {} @Deprecated public void setEnableSmoothTransition(boolean f) {}
    public void setOffscreenPreRaster(boolean f) {} public void setNeedInitialFocus(boolean f) {}
}
