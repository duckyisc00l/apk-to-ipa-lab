package com.google.android.gms.ads.interstitial;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.ads.*;
import lab.droid.gms.Ads;
import lab.droid.gms.FullScreen;

/** Google's interstitial, loaded and shown by Google's iPhone ads kit */
public abstract class InterstitialAd {
    protected FullScreen f;
    public InterstitialAd() {}
    static final class Impl extends InterstitialAd {}
    public static void load(Context c, String unit, AdRequest r, final InterstitialAdLoadCallback cb) {
        FullScreen.load(Ads.INTERSTITIAL, unit, new FullScreen.Loaded() {
            public void loaded(FullScreen f) { Impl a = new Impl(); a.f = f; if (cb != null) cb.onAdLoaded(a); }
            public void failed(LoadAdError e, int code, String msg) { if (cb != null) cb.onAdFailedToLoad(e); }
        });
    }
    public static boolean isAdAvailable(Context c, String unit) { return false; }
    public static InterstitialAd pollAd(Context c, String unit) { return null; }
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
