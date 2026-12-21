package com.google.android.gms.ads;

/** compile-time stand-in only (never built into an app): the app's own copy of Google's class is used */
public abstract class AdLoadCallback<T> {
    public AdLoadCallback() {}
    public void onAdLoaded(T ad) {} public void onAdFailedToLoad(LoadAdError e) {}
}
