package com.google.android.gms.ads;

/** compile-time stand-in only (never built into an app): the app's own copy of Google's class is used */
public abstract class AdListener {
    public AdListener() {}
    public void onAdClosed() {} public void onAdFailedToLoad(LoadAdError e) {} public void onAdOpened() {} public void onAdLoaded() {}
    public void onAdClicked() {} public void onAdImpression() {}
}
