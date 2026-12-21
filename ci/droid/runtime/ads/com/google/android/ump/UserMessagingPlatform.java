package com.google.android.ump;

import android.app.Activity;
import android.content.Context;
import lab.droid.gms.Ads;
import lab.droid.gms.AdsHost;

/**
 * Google's consent messages (GDPR, US states), shown by Google's iPhone consent kit (UserMessagingPlatform for iOS),
 * with the message the developer set up in their AdMob account for the iPhone app.
 */
public final class UserMessagingPlatform {
    private UserMessagingPlatform() {}
    public interface OnConsentFormLoadSuccessListener { void onConsentFormLoadSuccess(ConsentForm form); }
    public interface OnConsentFormLoadFailureListener { void onConsentFormLoadFailure(FormError error); }

    static FormError error(String text, double code) {
        // FormError codes: 1 internal, 2 internet, 3 invalid operation, 4 time out
        int c = text != null && text.toLowerCase().contains("internet") ? 2 : 1;
        return new FormError(c, text == null ? "consent form error" : text);
    }
    static void once(final int[] holder, final Ads.Listener l) { holder[0] = Ads.listen(l); }

    static final ConsentInformation INFO = new ConsentInformation() {
        public int getConsentStatus() {
            AdsHost h = Ads.host(); if (h == null) return 0;
            switch (h.state(0)) { case 1: return 2; case 2: return 1; case 3: return 3; default: return 0; }   // iPhone -> Android numbering
        }
        public ConsentInformation.PrivacyOptionsRequirementStatus getPrivacyOptionsRequirementStatus() {
            AdsHost h = Ads.host(); int s = h == null ? 0 : h.state(2);
            return s == 1 ? ConsentInformation.PrivacyOptionsRequirementStatus.REQUIRED : s == 2 ? ConsentInformation.PrivacyOptionsRequirementStatus.NOT_REQUIRED : ConsentInformation.PrivacyOptionsRequirementStatus.UNKNOWN;
        }
        public void requestConsentInfoUpdate(Activity a, ConsentRequestParameters p, final ConsentInformation.OnConsentInfoUpdateSuccessListener ok, final ConsentInformation.OnConsentInfoUpdateFailureListener bad) {
            AdsHost h = Ads.host();
            if (h == null) { Ads.onMain(new Runnable() { public void run() { if (ok != null) ok.onConsentInfoUpdateSuccess(); } }); return; }
            boolean under = false; int geo = 0; String devices = Ads.cfg().getProperty("devices", "");
            try { if (p != null) { under = p.isTagForUnderAgeOfConsent(); ConsentDebugSettings d = p.getConsentDebugSettings(); if (d != null) geo = d.getDebugGeography(); } } catch (Throwable t) { /* older kit */ }
            final int[] id = new int[1];
            once(id, new Ads.Listener() { public void event(int what, String text, double x, double y) {
                Ads.forget(id[0]);
                if (what == 30) { if (ok != null) ok.onConsentInfoUpdateSuccess(); } else if (bad != null) bad.onConsentInfoUpdateFailure(error(text, x));
            } });
            h.consent(id[0], 0, under, geo, devices);
        }
        public void reset() { AdsHost h = Ads.host(); if (h != null) h.consent(0, 3, false, 0, ""); }
        public boolean canRequestAds() { AdsHost h = Ads.host(); return h == null || h.state(1) == 1; }
        public boolean isConsentFormAvailable() { AdsHost h = Ads.host(); return h != null && h.state(3) == 1; }
    };
    public static ConsentInformation getConsentInformation(Context c) { return INFO; }

    static void form(int op, final ConsentForm.OnConsentFormDismissedListener l) {
        AdsHost h = Ads.host();
        if (h == null) { Ads.onMain(new Runnable() { public void run() { if (l != null) l.onConsentFormDismissed(null); } }); return; }
        final int[] id = new int[1];
        once(id, new Ads.Listener() { public void event(int what, String text, double x, double y) {
            Ads.forget(id[0]); if (l != null) l.onConsentFormDismissed(text == null ? null : error(text, x));
        } });
        h.consent(id[0], op, false, 0, "");
    }
    public static void loadAndShowConsentFormIfRequired(Activity a, ConsentForm.OnConsentFormDismissedListener l) { form(1, l); }
    public static void showPrivacyOptionsForm(Activity a, ConsentForm.OnConsentFormDismissedListener l) { form(2, l); }
    public static void loadConsentForm(Context c, final OnConsentFormLoadSuccessListener ok, final OnConsentFormLoadFailureListener bad) {
        AdsHost h = Ads.host();
        if (h == null) { Ads.onMain(new Runnable() { public void run() { if (bad != null) bad.onConsentFormLoadFailure(new FormError(3, "no consent kit")); } }); return; }
        final int[] id = new int[1];
        once(id, new Ads.Listener() { public void event(int what, String text, double x, double y) {
            Ads.forget(id[0]);
            if (what == 33) { if (ok != null) ok.onConsentFormLoadSuccess(new ConsentForm() { public void show(Activity a, ConsentForm.OnConsentFormDismissedListener l) { form(5, l); } }); }
            else if (bad != null) bad.onConsentFormLoadFailure(error(text, x));
        } });
        h.consent(id[0], 4, false, 0, "");
    }
}
