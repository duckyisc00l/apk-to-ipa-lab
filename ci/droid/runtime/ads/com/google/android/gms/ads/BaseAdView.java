package com.google.android.gms.ads;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import lab.droid.Droid;
import lab.droid.gms.Ads;
import lab.droid.gms.AdsHost;

/**
 * The runtime's banner (replaces the app's copy of Google's): the ad itself is a GADBannerView from Google's iPhone ads
 * kit, placed inside this view. Sizes are Android's (dp, which are iPhone points); the iPhone ad unit comes from the
 * converter's ads setting (lab.droid.gms.Ads.unit), never the app's Android one.
 */
public abstract class BaseAdView extends ViewGroup {
    AdSize size; String unitId; AdListener listener; OnPaidEventListener paid; ResponseInfo info; long placement;
    final int id; boolean loading, shown; float loadedW, loadedH;
    private VideoController video;   // made when asked: a shrunk app may not have the class at all

    protected BaseAdView(Context c) { this(c, null, 0); }
    protected BaseAdView(Context c, AttributeSet a) { this(c, a, 0); }
    protected BaseAdView(Context c, AttributeSet a, int style) {
        super(c, a, style);
        id = Ads.listen(new Ads.Listener() { public void event(int what, String text, double x, double y) { BaseAdView.this.event(what, text, x, y); } });
        if (a != null) {
            String s = attr(a, "adSize"), u = attr(a, "adUnitId"), ss = attr(a, "adSizes");
            if (s == null && ss != null) s = ss.split(",")[0];
            if (s != null) size = parse(s.trim());
            if (u != null) unitId = u;
        }
        setWillNotDraw(true);
    }
    static String attr(AttributeSet a, String name) {
        String v = null;
        try { v = a.getAttributeValue("http://schemas.android.com/apk/res-auto", name); } catch (Throwable t) { /* below */ }
        if (v != null) return v;
        try { for (int i = 0; i < a.getAttributeCount(); i++) { String n = a.getAttributeName(i); if (n != null && (n.equals(name) || n.endsWith(":" + name))) return a.getAttributeValue(i); } }
        catch (Throwable t) { /* none */ }
        return null;
    }
    static AdSize parse(String s) {
        if (s.equals("BANNER")) return AdSize.BANNER;
        if (s.equals("LARGE_BANNER")) return AdSize.LARGE_BANNER;
        if (s.equals("MEDIUM_RECTANGLE")) return AdSize.MEDIUM_RECTANGLE;
        if (s.equals("FULL_BANNER")) return AdSize.FULL_BANNER;
        if (s.equals("LEADERBOARD")) return AdSize.LEADERBOARD;
        if (s.equals("WIDE_SKYSCRAPER")) return AdSize.WIDE_SKYSCRAPER;
        if (s.equals("SMART_BANNER")) return AdSize.SMART_BANNER;
        if (s.equals("FLUID")) return AdSize.FLUID;
        int x = s.indexOf('x');
        if (x > 0) {
            String w = s.substring(0, x).trim(), h = s.substring(x + 1).trim();
            try { return new AdSize(w.equals("FULL_WIDTH") ? -1 : Integer.parseInt(w), h.equals("AUTO_HEIGHT") ? -2 : Integer.parseInt(h)); } catch (Throwable t) { /* below */ }
        }
        Ads.flag("banner size not understood: " + s + " (a standard banner is used)");
        return AdSize.BANNER;
    }

    public AdListener getAdListener() { return listener; }
    public void setAdListener(AdListener l) { listener = l; }
    public AdSize getAdSize() { return size; }
    public void setAdSize(AdSize s) { size = s; requestLayout(); }
    public String getAdUnitId() { return unitId; }
    public void setAdUnitId(String u) { unitId = u; }
    public boolean isLoading() { return loading; }
    public ResponseInfo getResponseInfo() { return info; }
    public void setOnPaidEventListener(OnPaidEventListener l) { paid = l; }
    public OnPaidEventListener getOnPaidEventListener() { return paid; }
    public boolean isCollapsible() { return false; }
    public long getPlacementId() { return placement; }
    public void setPlacementId(long p) { placement = p; }
    public VideoController getVideoController() { if (video == null) video = new VideoController(); return video; }
    public void pause() {}
    public void resume() {}
    public void destroy() { AdsHost h = Ads.host(); if (h != null) h.free(id); Ads.forget(id); }

    public void loadAd(AdRequest r) {
        if (size == null) throw new IllegalStateException("The ad size must be set before loadAd is called.");
        if (unitId == null) throw new IllegalStateException("The ad unit ID must be set before loadAd is called.");
        loading = true;
        Ads.start(new Runnable() { public void run() { request(); } });
    }
    void request() {
        AdsHost h = Ads.host();
        String unit = Ads.unit(unitId, Ads.BANNER);
        if (h == null || unit == null) { loading = false; Ads.failed(listener, AdRequest.ERROR_CODE_NO_FILL, h == null ? "Google's iPhone ads kit isn't in this build" : "No iPhone ad unit for " + unitId); return; }
        float[] wh = dp(); int kind = 0;
        String f = String.valueOf(size);
        if (size == AdSize.FLUID || safeFluid()) kind = 3;
        else if (f.endsWith("_as") || f.contains("_as")) kind = 1;
        else if (f.contains("_ias") || f.contains("_inline")) kind = 2;
        if (kind == 1 && unit.equals(Ads.IOS_TEST[0])) unit = Ads.IOS_TEST_ADAPTIVE_BANNER;
        Droid.log("droid-ads: banner " + unitId + " -> " + unit + " (" + f + ", " + wh[0] + "x" + wh[1] + ")");
        h.banner(this, id, unit, kind, wh[0], wh[1]);
    }
    boolean safeFluid() { try { return size.isFluid(); } catch (Throwable t) { return false; } }
    /** the ad's size in dp (= iPhone points) */
    float[] dp() {
        float d = getResources().getDisplayMetrics().density;
        int w = size.getWidth(), h = size.getHeight();
        boolean fullW = w < 0, autoH = h < 0;
        try { fullW |= size.isFullWidth(); autoH |= size.isAutoHeight(); } catch (Throwable t) { /* old kit */ }
        float pw = getWidth() > 0 ? getWidth() / d : (getParent() instanceof View && ((View) getParent()).getWidth() > 0 ? ((View) getParent()).getWidth() / d : getResources().getDisplayMetrics().widthPixels / d);
        float W = fullW ? pw : w, H = h;
        if (autoH) { float sh = getResources().getDisplayMetrics().heightPixels / d; H = sh <= 400 ? 32 : sh <= 720 ? 50 : 90; }
        return new float[] { W, H };
    }

    void event(int what, String text, double a, double b) {
        AdListener l = listener;
        switch (what) {
            case 10:
                loading = false; loadedW = (float) a; loadedH = (float) b; requestLayout();
                if (!shown) { shown = true; Droid.log("droid-ads: banner loaded (" + (int) a + "x" + (int) b + ")"); }
                if (l != null) l.onAdLoaded(); break;
            case 11:
                loading = false; Droid.log("droid-ads: banner failed: " + text);
                Ads.failed(l, Ads.androidCode(a), text); break;
            case 12: if (l != null) try { l.onAdImpression(); } catch (AbstractMethodError e) { /* old */ } break;
            case 13: if (l != null) try { l.onAdClicked(); } catch (AbstractMethodError e) { /* old */ } break;
            case 14: if (l != null) l.onAdOpened(); break;
            case 15: if (l != null) l.onAdClosed(); break;
            case 18: Ads.paid(paid, text, a, b); break;
        }
    }

    @Override protected void onMeasure(int ws, int hs) {
        float d = getResources().getDisplayMetrics().density;
        int w = 0, h = 0;
        if (size != null) {
            float[] wh = dp(); w = Math.round(wh[0] * d); h = Math.round(wh[1] * d);
            if (loadedH > 0 && wh[1] <= 0) h = Math.round(loadedH * d);
        }
        setMeasuredDimension(resolveSize(Math.max(w, getSuggestedMinimumWidth()), ws), resolveSize(Math.max(h, getSuggestedMinimumHeight()), hs));
    }
    @Override protected void onLayout(boolean changed, int l, int t, int r, int b) {
        for (int i = 0; i < getChildCount(); i++) { View c = getChildAt(i); if (c.getVisibility() != GONE) c.layout(0, 0, c.getMeasuredWidth(), c.getMeasuredHeight()); }
        if (changed && shown) { AdsHost h = Ads.host(); if (h != null) h.place(id); }
    }
}
