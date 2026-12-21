package com.google.android.gms.ads;

/** compile-time stand-in only (never built into an app): the app's own copy of Google's class is used */
public final class LoadAdError extends AdError {
    public LoadAdError(int code, String message, String domain, AdError cause, ResponseInfo info) { super(code, message, domain); }
}
