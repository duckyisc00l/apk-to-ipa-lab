#!/usr/bin/env python3
"""What an Android app needs from Google Play services, and what it gets on iPhone (Apple's services, or nothing):
     python3 ci/droid/gmsreport.py <app.jar> <bundle>/res.json  ->  Markdown section on stdout (empty if it uses none)
Reads the app's class names and its manifest; it doesn't run anything."""
import json, sys, zipfile

# (class-name prefix, feature, what happens on iPhone, what the developer sets up)
MAP = [
    ("com/google/android/gms/location/", "Fused location", "works: Core Location", "nothing (the location prompt sentence is added)"),
    ("com/google/android/gms/auth/api/signin/", "Google Sign-In", "works as Sign in with Apple: the account's ID token is Apple's",
     "Sign in with Apple capability; your server checks the token with Apple (audience = bundle id), not Google"),
    ("com/google/android/gms/auth/api/identity/", "One Tap / Identity sign-in", "not mapped: fails cleanly", "use the Google Sign-In client, which becomes Sign in with Apple"),
    ("androidx/credentials/", "Credential Manager", "not mapped: fails cleanly", "passwords and passkeys need iPhone's own APIs"),
    ("com/google/firebase/messaging/", "Firebase Cloud Messaging", "works on APNs: the token the app gets is the APNs device token",
     "an APNs key in your Apple developer account, the aps-environment entitlement, and your server sending through APNs"),
    ("com/google/firebase/auth/", "Firebase Auth", "email and password work over the network; Google sign-in gives Apple's token",
     "turn on the Apple provider in Firebase Auth for accounts made with Sign in with Apple"),
    ("com/android/billingclient/", "Play Billing", "works on StoreKit: same product ids, App Store prices and payment sheet",
     "the products in App Store Connect with the same ids; your server checks purchases with Apple (no Google signature)"),
    ("com/android/installreferrer/", "Install Referrer", "answers as an organic App Store install", "nothing"),
    ("com/google/android/play/core/integrity/", "Play Integrity", "not available: the call fails (no faking Google's verdict)", "App Attest on iPhone, checked by your server"),
    ("com/google/android/play/integrity/", "Play Integrity", "not available: the call fails (no faking Google's verdict)", "App Attest on iPhone, checked by your server"),
    ("com/google/android/gms/safetynet/", "SafetyNet", "not available: the call fails", "App Attest / DeviceCheck on iPhone"),
    ("com/google/android/gms/maps/", "Google Maps", "works on Apple Maps (MapKit): camera, markers, lines, polygons, circles, taps, drags and my location; "
     "Street View, tile and ground overlays, JSON map styles and custom info windows aren't drawn", "nothing: no Google Maps API key or Maps billing (MapKit is free with the app)"),
    ("com/google/android/gms/ads/", "Google Mobile Ads", "not available (it loads code from Play services)", "the Google Mobile Ads iOS SDK in a native app"),
    ("com/google/android/gms/wearable/", "Wear OS", "not available", ""),
    ("com/google/android/gms/cast/", "Google Cast", "not available", "AirPlay"),
    ("com/google/android/gms/fitness/", "Google Fit", "not available", "HealthKit"),
    ("com/google/android/gms/nearby/", "Nearby", "not available", "Multipeer Connectivity"),
    ("com/google/android/gms/wallet/", "Google Pay", "not available", "Apple Pay"),
    ("com/google/mlkit/", "ML Kit", "only the parts bundled in the app work", "Vision framework"),
    ("com/google/android/play/core/review/", "In-app review", "works as Apple's rating prompt (SKStoreReviewController); iPhone decides when it shows", "nothing"),
    ("com/google/android/play/core/appupdate/", "In-app updates", "not available: updates come from the App Store", ""),
]

def main():
    names = set()
    try:
        for n in zipfile.ZipFile(sys.argv[1]).namelist():
            if n.endswith(".class"): names.add(n)
    except Exception: pass
    seen, rows = set(), []
    for pre, feat, ios, dev in MAP:
        if feat in seen or not any(n.startswith(pre) for n in names): continue
        seen.add(feat); rows.append((feat, ios, dev))
    if not rows: return
    print("\n## Google Play services on iPhone\n")
    print("Google's own server checks (sign-in tokens, Play Integrity, purchase signatures) are never faked: they fail, and the developer checks with Apple instead.\n")
    print("| Feature | On iPhone | Developer setup |\n|---|---|---|")
    for f, i, d in rows: print(f"| {f} | {i} | {d or '-'} |")
