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
    ("com/google/android/gms/ads/", "Google Mobile Ads", "ADS", "ADS"),
    ("com/google/android/gms/wearable/", "Wear OS", "not available", ""),
    ("com/google/android/gms/cast/", "Google Cast", "not available", "AirPlay"),
    ("com/google/android/gms/fitness/", "Google Fit", "not available", "HealthKit"),
    ("com/google/android/gms/nearby/", "Nearby", "not available", "Multipeer Connectivity"),
    ("com/google/android/gms/wallet/", "Google Pay", "not available", "Apple Pay"),
    ("com/google/mlkit/", "ML Kit", "only the parts bundled in the app work", "Vision framework"),
    ("com/google/android/play/core/review/", "In-app review", "works as Apple's rating prompt (SKStoreReviewController); iPhone decides when it shows", "nothing"),
    ("com/google/android/play/core/appupdate/", "In-app updates", "not available: updates come from the App Store", ""),
]

def ads_row(resjson):
    """Google's ads: swapped for Google's iPhone ads kit when build.sh wrote lab-ads.properties beside res.json"""
    import os
    p = {}
    try:
        for l in open(os.path.join(os.path.dirname(resjson), "lab-ads.properties")):
            if "=" in l: k, v = l.strip().split("=", 1); p[k] = v
    except OSError:
        return ("not swapped: the app's shrinker renamed Google's ads classes, so its ads don't show",
                "keep com.google.android.gms.ads.** in the app's ProGuard rules and convert again")
    if p.get("shrunk") == "1":
        return ("not swapped: the app was shrunk (R8) and most of Google's ads classes were renamed, so its ads don't show",
                "convert a build that keeps them: -keep class com.google.android.gms.ads.** { *; } in the app's ProGuard rules")
    ios = "works on Google's iPhone ads kit: banners, interstitials, rewarded, app open and the consent message; native ads report no ad for now"
    if p.get("test") == "1":
        return (ios + ". Google's test ads show now (they earn nothing)",
                "make an iOS app in AdMob and give its app ID and ad unit IDs in the converter's ads setting (TUTORIAL.md)")
    return (ios, f"nothing more: the iPhone app {p.get('app', '')} and its ad units are built in; add the ads to the App Store privacy answers")

def main():
    names = set()
    try:
        for n in zipfile.ZipFile(sys.argv[1]).namelist():
            if n.endswith(".class"): names.add(n)
    except Exception: pass
    seen, rows = set(), []
    for pre, feat, ios, dev in MAP:
        if feat in seen or not any(n.startswith(pre) for n in names): continue
        seen.add(feat)
        if ios == "ADS": ios, dev = ads_row(sys.argv[2])
        rows.append((feat, ios, dev))
    # entitlements the developer turns on when signing (an unsigned IPA carries none)
    ent = []
    if any(n.startswith("com/google/firebase/messaging/") for n in names):
        ent.append(("aps-environment", "<string>production</string>", "push (APNs); use development for Xcode test builds"))
    if any(n.startswith("com/google/android/gms/auth/api/signin/") for n in names):
        ent.append(("com.apple.developer.applesignin", "<array><string>Default</string></array>", "Sign in with Apple"))
    hosts = []
    try:
        man = json.load(open(sys.argv[2])).get("manifest") or {}
        for l in man.get("links") or []:
            for d in l.get("data") or []:
                h = (d.get("host") or "").strip()
                if (d.get("scheme") or "").lower() in ("http", "https") and h and not h.startswith("@") and h not in hosts: hosts.append(h)
    except Exception: pass
    if hosts:
        ent.append(("com.apple.developer.associated-domains", "<array>" + "".join(f"<string>applinks:{h}</string>" for h in hosts) + "</array>",
                    "web links open the app (Universal Links): each site also serves /.well-known/apple-app-site-association naming the app"))
    if not rows and not ent: return
    if not rows:
        print_ent(ent); return
    print("\n## Google Play services on iPhone\n")
    print("Google's own server checks (sign-in tokens, Play Integrity, purchase signatures) are never faked: they fail, and the developer checks with Apple instead.\n")
    print("| Feature | On iPhone | Developer setup |\n|---|---|---|")
    for f, i, d in rows: print(f"| {f} | {i} | {d or '-'} |")
    print_ent(ent)

def print_ent(ent):
    if not ent: return
    print("\n### Entitlements to turn on when signing\n")
    print("The IPA is unsigned. In your Apple developer account turn these capabilities on for the bundle id, and sign with this entitlements file:\n")
    for k, v, why in ent: print(f"- `{k}`: {why}")
    print("\n```xml\n<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n<!DOCTYPE plist PUBLIC \"-//Apple//DTD PLIST 1.0//EN\" \"http://www.apple.com/DTDs/PropertyList-1.0.dtd\">\n<plist version=\"1.0\"><dict>")
    for k, v, why in ent: print(f"  <key>{k}</key>{v}")
    print("</dict></plist>\n```")

if __name__ == "__main__":
    main()
