package com.google.android.gms.ads.initialization;

/** compile-time stand-in only (never built into an app): the app's own copy of Google's class is used */
public interface AdapterStatus {
    enum State { NOT_READY, READY }
    State getInitializationState(); String getDescription(); int getLatency();
}
