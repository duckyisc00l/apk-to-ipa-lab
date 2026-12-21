package com.google.android.ump;

/** compile-time stand-in only (never built into an app): the app's own copy of Google's class is used */
public interface ConsentForm {
    interface OnConsentFormDismissedListener { void onConsentFormDismissed(FormError e); }
    void show(android.app.Activity a, OnConsentFormDismissedListener l);
}
