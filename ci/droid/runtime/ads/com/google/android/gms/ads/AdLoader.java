package com.google.android.gms.ads;

import android.content.Context;
import com.google.android.gms.ads.admanager.AdManagerAdRequest;
import com.google.android.gms.ads.formats.*;
import com.google.android.gms.ads.nativead.*;
import lab.droid.Droid;
import lab.droid.gms.Ads;

/**
 * Native ads: not swapped yet. The app's own layout for a native ad can't be filled from Google's iPhone kit without
 * rebuilding it, so every native ad reports "no fill" (as when no ad is available) and the run's notes say so.
 */
public class AdLoader {
    final String unit; final AdListener listener; boolean loading;
    AdLoader(String unit, AdListener l) { this.unit = unit; this.listener = l; }
    public boolean isLoading() { return loading; }
    public void loadAd(AdRequest r) { fail(); }
    public void loadAd(AdManagerAdRequest r) { fail(); }
    public void loadAds(AdRequest r, int n) { fail(); }
    void fail() {
        Ads.flag("native ads aren't swapped to the iPhone kit yet: they report no ad (unit " + unit + ")");
        Ads.onMain(new Runnable() { public void run() { Ads.failed(listener, AdRequest.ERROR_CODE_NO_FILL, "No native ads on iPhone yet"); } });
    }
    public static class Builder {
        final String unit; AdListener listener;
        public Builder(Context c, String unit) { this.unit = unit; }
        public Builder forNativeAd(NativeAd.OnNativeAdLoadedListener l) { return this; }
        public Builder forCustomFormatAd(String id, NativeCustomFormatAd.OnCustomFormatAdLoadedListener l, NativeCustomFormatAd.OnCustomClickListener c) { return this; }
        public Builder forAdManagerAdView(OnAdManagerAdViewLoadedListener l, AdSize... s) { return this; }
        public Builder forUnifiedNativeAd(UnifiedNativeAd.OnUnifiedNativeAdLoadedListener l) { return this; }
        public Builder withAdListener(AdListener l) { listener = l; return this; }
        public Builder withNativeAdOptions(com.google.android.gms.ads.nativead.NativeAdOptions o) { return this; }
        public Builder withNativeAdOptions(com.google.android.gms.ads.formats.NativeAdOptions o) { return this; }
        public Builder withAdManagerAdViewOptions(AdManagerAdViewOptions o) { return this; }
        public AdLoader build() { return new AdLoader(unit, listener); }
    }
}
