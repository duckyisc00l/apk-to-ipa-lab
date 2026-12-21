package com.google.android.gms.ads.nativead;

/** compile-time stand-in only (never built into an app): the app's own copy of Google's class is used */
public interface NativeCustomFormatAd {
    interface OnCustomFormatAdLoadedListener { void onCustomFormatAdLoaded(NativeCustomFormatAd a); }
    interface OnCustomClickListener { void onCustomClick(NativeCustomFormatAd a, String s); }
}
