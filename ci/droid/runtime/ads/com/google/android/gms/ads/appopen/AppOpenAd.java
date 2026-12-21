package com.google.android.gms.ads.appopen;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.ads.*;
import com.google.android.gms.ads.admanager.AdManagerAdRequest;
import lab.droid.gms.Ads;
import lab.droid.gms.FullScreen;

/** Google's app open ad, loaded and shown by Google's iPhone ads kit */
public abstract class AppOpenAd {
    FullScreen f;
    public AppOpenAd() {}
    static final class Impl extends AppOpenAd {}
    public abstract static class AppOpenAdLoadCallback extends AdLoadCallback<AppOpenAd> { public AppOpenAdLoadCallback() {} }
    public static void load(Context c, String unit, AdRequest r, AppOpenAdLoadCallback cb) { go(unit, cb); }
    public static void load(Context c, String unit, AdManagerAdRequest r, AppOpenAdLoadCallback cb) { go(unit, cb); }
    /** before 20.4 the orientation was passed too */
    public static void load(Context c, String unit, AdRequest r, int orientation, AppOpenAdLoadCallback cb) { go(unit, cb); }
    public static void load(Context c, String unit, AdManagerAdRequest r, int orientation, AppOpenAdLoadCallback cb) { go(unit, cb); }
    static void go(String unit, final AppOpenAdLoadCallback cb) {
        FullScreen.load(Ads.APP_OPEN, unit, new FullScreen.Loaded() {
            public void loaded(FullScreen f) { Impl a = new Impl(); a.f = f; if (cb != null) cb.onAdLoaded(a); }
            public void failed(LoadAdError e, int code, String msg) { if (cb != null) cb.onAdFailedToLoad(e); }
        });
    }
    public static boolean isAdAvailable(Context c, String unit) { return false; }
    public static AppOpenAd pollAd(Context c, String unit) { return null; }
    public String getAdUnitId() { return f.androidUnit; }
    public FullScreenContentCallback getFullScreenContentCallback() { return f.callback; }
    public void setFullScreenContentCallback(FullScreenContentCallback c) { f.callback = c; }
    public void setImmersiveMode(boolean on) { f.immersive = on; }
    public ResponseInfo getResponseInfo() { return null; }
    public void show(Activity a) { f.show(null); }
    public void setOnPaidEventListener(OnPaidEventListener l) { f.paid = l; }
    public OnPaidEventListener getOnPaidEventListener() { return f.paid; }
    public long getPlacementId() { return f.placement; }
    public void setPlacementId(long p) { f.placement = p; }
}
