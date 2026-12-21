package com.google.android.gms.ads;

import android.content.Context;
import android.webkit.WebView;
import com.google.android.gms.ads.initialization.*;
import java.util.*;
import lab.droid.gms.Ads;
import lab.droid.gms.AdsHost;

/** Google's ads kit setup, done by Google's iPhone ads kit (lab.droid.gms.Ads) */
public class MobileAds {
    public static final String ERROR_DOMAIN = "com.google.android.gms.ads";
    private static RequestConfiguration config;
    private static volatile boolean ready;
    private MobileAds() {}

    static final InitializationStatus STATUS = new InitializationStatus() {
        public Map<String, AdapterStatus> getAdapterStatusMap() {
            Map<String, AdapterStatus> m = new HashMap<String, AdapterStatus>();
            m.put("com.google.android.gms.ads.MobileAds", new AdapterStatus() {
                public AdapterStatus.State getInitializationState() { return ready ? AdapterStatus.State.READY : AdapterStatus.State.NOT_READY; }
                public String getDescription() { return ready ? "Google's iPhone ads kit" : "starting"; }
                public int getLatency() { return 0; }
            });
            return m;
        }
    };
    public static void initialize(Context c) { initialize(c, (OnInitializationCompleteListener) null); }
    public static void initialize(Context c, final OnInitializationCompleteListener l) {
        Ads.start(new Runnable() { public void run() { ready = true; if (l != null) l.onInitializationComplete(STATUS); } });
    }
    /** before 20.0 */
    public static void initialize(Context c, String appId) { initialize(c, (OnInitializationCompleteListener) null); }
    public static InitializationStatus getInitializationStatus() { return STATUS; }
    public static RequestConfiguration getRequestConfiguration() {
        if (config == null) try { config = new RequestConfiguration.Builder().build(); } catch (Throwable t) { /* stays null */ }
        return config;
    }
    public static void setRequestConfiguration(RequestConfiguration c) { config = c; }
    public static void setAppVolume(float v) { AdsHost h = Ads.host(); if (h != null) h.volume(v, -1); }
    public static void setAppMuted(boolean m) { AdsHost h = Ads.host(); if (h != null) h.volume(-1, m ? 1 : 0); }
    public static void openDebugMenu(Context c, String unit) { openAdInspector(c, null); }
    public static void openAdInspector(Context c, final OnAdInspectorClosedListener l) {
        AdsHost h = Ads.host(); if (h == null) return;
        if (l != null) Ads.flag("the ad inspector's closing isn't reported to the app");
        h.inspector();
    }
    public static void disableMediationAdapterInitialization(Context c) {}
    public static void registerRtbAdapter(Class<?> c) { Ads.flag("mediation adapters (" + c.getName() + ") don't run on iPhone: only Google's own ads show"); }
    public static void registerWebView(WebView w) {}
    public static void registerCustomTabsSession(Context c, Object session, String origin, Object cb) {}
    public static boolean putPublisherFirstPartyIdEnabled(boolean on) { return true; }
    public static VersionInfo getVersion() { return new VersionInfo(25, 6, 0); }
    public static String getVersionString() { return "25.6.0"; }
    public static void enableSameAppKey(boolean on) {}
}
