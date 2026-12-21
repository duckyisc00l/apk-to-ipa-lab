package com.google.android.gms.ads.admanager;

import android.content.Context;
import com.google.android.gms.ads.*;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import lab.droid.gms.Ads;
import lab.droid.gms.FullScreen;

/** Google Ad Manager's interstitial, loaded and shown by Google's iPhone ads kit */
public abstract class AdManagerInterstitialAd extends InterstitialAd {
    AppEventListener events;
    public AdManagerInterstitialAd() {}
    static final class Impl extends AdManagerInterstitialAd {}
    public static void load(Context c, String unit, AdManagerAdRequest r, final AdManagerInterstitialAdLoadCallback cb) {
        FullScreen.load(Ads.INTERSTITIAL, unit, new FullScreen.Loaded() {
            public void loaded(FullScreen f) { Impl a = new Impl(); a.attach(f); if (cb != null) cb.onAdLoaded(a); }
            public void failed(LoadAdError e, int code, String msg) { if (cb != null) cb.onAdFailedToLoad(e); }
        });
    }
    void attach(FullScreen fs) { f = fs; }
    public AppEventListener getAppEventListener() { return events; }
    public void setAppEventListener(AppEventListener l) { events = l; }
}
