package com.google.android.gms.ads;

import android.content.Context;
import lab.droid.gms.Ads;
import lab.droid.gms.FullScreen;

/** the interstitial of Google's ads kit before 20.0 (an AdListener, show() with no activity) */
public final class InterstitialAd {
    private String unit; private AdListener listener; private FullScreen f; private boolean loading;
    public InterstitialAd(Context c) {}
    public String getAdUnitId() { return unit; }
    public void setAdUnitId(String u) { unit = u; }
    public AdListener getAdListener() { return listener; }
    public void setAdListener(AdListener l) { listener = l; }
    public boolean isLoaded() { return f != null; }
    public boolean isLoading() { return loading; }
    public void loadAd(AdRequest r) {
        loading = true; f = null;
        FullScreen.load(Ads.INTERSTITIAL, unit, new FullScreen.Loaded() {
            public void loaded(FullScreen fs) {
                loading = false; f = fs;
                fs.legacy = listener;
                if (listener != null) listener.onAdLoaded();
            }
            public void failed(LoadAdError e, int code, String msg) { loading = false; Ads.failed(listener, code, msg); }
        });
    }
    public void show() { FullScreen s = f; f = null; if (s != null) s.show(null); }
    public void setImmersiveMode(boolean on) {}
}
