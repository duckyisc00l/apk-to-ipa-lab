package com.google.android.gms.ads;

/** compile-time stand-in only (never built into an app): the app's own copy of Google's class is used */
public class AdError {
    public AdError(int code, String message, String domain) {}
    public AdError(int code, String message, String domain, AdError cause) {}
    public int getCode() { return 0; } public String getMessage() { return null; } public String getDomain() { return null; }
}
