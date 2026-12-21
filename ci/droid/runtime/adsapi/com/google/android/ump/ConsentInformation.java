package com.google.android.ump;

/** compile-time stand-in only (never built into an app): the app's own copy of Google's class is used */
public interface ConsentInformation {
    interface OnConsentInfoUpdateSuccessListener { void onConsentInfoUpdateSuccess(); }
    interface OnConsentInfoUpdateFailureListener { void onConsentInfoUpdateFailure(FormError e); }
    enum PrivacyOptionsRequirementStatus { UNKNOWN, NOT_REQUIRED, REQUIRED }
    int getConsentStatus(); PrivacyOptionsRequirementStatus getPrivacyOptionsRequirementStatus();
    void requestConsentInfoUpdate(android.app.Activity a, ConsentRequestParameters p, OnConsentInfoUpdateSuccessListener s, OnConsentInfoUpdateFailureListener f);
    void reset(); boolean canRequestAds(); boolean isConsentFormAvailable();
}
