"""Does a converted app use Google's ads (play-services-ads), and which iPhone ad codes go with it?

python3 config.py APP_JAR MANIFEST "ADS SETTING" OUT_PROPERTIES

The ADS setting is the developer's own iPhone codes from their AdMob account, separated by spaces, e.g.
  app=ca-app-pub-1234567890123456~1111111111 banner=ca-app-pub-1234567890123456/2222222222
  interstitial=... rewarded=... rewardedinterstitial=... appopen=... native=...
  ca-app-pub-1234567890123456/3333333333=ca-app-pub-1234567890123456/4444444444   (one Android unit -> its iPhone unit)
  consent=auto|off (Google's consent message, when the app doesn't ask itself)  att=ask|off (Apple's tracking prompt)
  devices=ID1+ID2 (test devices, from the iPhone kit's log)
With no app code, Google's iPhone test ads are used (they earn nothing) and the report says so. The app's Android
codes are never sent to the iPhone kit: Google ties each ad unit to one app on one platform.
Writes OUT_PROPERTIES only when the app uses Google's ads and its ads classes kept their names.
"""
import re, sys, zipfile

TEST_APP = "ca-app-pub-3940256099942544~1458002511"   # Google's iPhone test app ID
UNIT = re.compile(r"^ca-app-pub-\d{16}/\d{8,12}$")
APP = re.compile(r"^ca-app-pub-\d{16}~\d{8,12}$")
FORMATS = ("banner", "interstitial", "rewarded", "rewardedinterstitial", "appopen", "native")
USES = ("com/google/android/gms/ads/MobileAds.class", "com/google/android/gms/ads/AdView.class", "com/google/android/gms/ads/BaseAdView.class",
        "com/google/android/gms/ads/interstitial/InterstitialAd.class", "com/google/android/gms/ads/rewarded/RewardedAd.class",
        "com/google/android/gms/ads/InterstitialAd.class", "com/google/android/gms/ads/appopen/AppOpenAd.class")

def main():
    jar, manifest, setting, out = sys.argv[1:5]
    names = set(zipfile.ZipFile(jar).namelist())
    uses = [n for n in USES if n in names]
    inside = any(n.startswith(("com/google/android/gms/internal/ads/", "com/google/android/gms/ads/internal/")) for n in names)
    if not uses:
        if inside:
            print("ads: Google's ads kit is in the app but its classes were renamed by the app's shrinker (R8), so it can't be "
                  "swapped for the iPhone kit: the app's ads won't show. Keep com.google.android.gms.ads.** in the app's ProGuard rules to fix this.")
        return
    # a shrunk app (R8) keeps a few names (classes in layouts and the manifest) and renames the rest: its calls to the
    # renamed ones can't be pointed at the iPhone kit
    shrunk = inside and "com/google/android/gms/ads/AdRequest.class" not in names and "com/google/android/gms/ads/AdRequest$Builder.class" not in names
    android_app = ""
    try:
        m = open(manifest, encoding="utf-8", errors="replace").read()
        g = re.search(r'android:name="com\.google\.android\.gms\.ads\.APPLICATION_ID"\s+android:value="([^"]+)"', m) or \
            re.search(r'android:value="([^"]+)"\s+android:name="com\.google\.android\.gms\.ads\.APPLICATION_ID"', m)
        android_app = g.group(1) if g else ""
    except OSError:
        pass
    p = {"consent": "auto", "att": "off"}
    bad = []
    for tok in re.split(r"[\s,;]+", setting.strip()):
        if not tok:
            continue
        if "=" not in tok:
            bad.append(tok); continue
        k, v = tok.split("=", 1); k = k.strip(); v = v.strip()
        kl = k.lower()
        if kl == "app" and APP.match(v): p["app"] = v
        elif kl in FORMATS and UNIT.match(v): p[kl] = v
        elif kl == "consent" and v in ("auto", "off"): p["consent"] = v
        elif kl == "att" and v in ("ask", "off"): p["att"] = v
        elif kl == "devices" and re.match(r"^[A-Za-z0-9+_-]+$", v): p["devices"] = v.replace("+", ",")
        elif UNIT.match(k) and UNIT.match(v): p["map." + k] = v
        else: bad.append(tok)
    if android_app and p.get("app") == android_app:
        print("ads: the app code given is the Android app's own: iPhone ads need the iPhone app's code from AdMob, so Google's test ads are used")
        del p["app"]
    for k in list(p):
        v = p[k]
        if k.startswith("map.") or k in FORMATS:
            pub = v.split("/")[0]
            if p.get("app") and pub != p["app"].split("~")[0]:
                bad.append(f"{k}={v} (not the same AdMob account as the app code)"); del p[k]
    if "app" not in p:
        p["app"] = TEST_APP; p["test"] = "1"
        for k in [k for k in p if k.startswith("map.") or k in FORMATS]:
            del p[k]
    if any(n.startswith("com/google/android/ump/") for n in names):
        p["ump"] = "1"
    if shrunk:
        p["shrunk"] = "1"
    with open(out, "w") as f:
        for k in sorted(p):
            f.write(f"{k}={p[k]}\n")
    what = [n.rsplit("/", 1)[1][:-6] for n in uses]
    print(f"ads: the app uses Google's ads ({', '.join(what)}): swapped for Google's iPhone ads kit")
    if p.get("test"):
        print("ads: no iPhone ad codes were given (the converter's ads setting), so Google's test ads show; they earn nothing. "
              "Add the iPhone app's codes from AdMob: app=ca-app-pub-...~... banner=ca-app-pub-.../... (see TUTORIAL.md)")
    else:
        have = [k for k in FORMATS if k in p] + [f"{sum(k.startswith('map.') for k in p)} unit pairs"]
        print(f"ads: iPhone app {p['app']}, ad units: {', '.join(have)}")
    if android_app:
        print(f"ads: the Android app's AdMob code is {android_app} (not used on iPhone)")
    if bad:
        print("ads: parts of the ads setting not understood, left out: " + " ".join(bad))
    if shrunk:
        print("ads: the app was shrunk (R8), which renamed most of Google's ads classes, so its ad calls can't reach the iPhone kit and "
              "its ads won't show. Convert a build whose ProGuard rules keep them: -keep class com.google.android.gms.ads.** { *; }")
    if p.get("ump"):
        print("ads: the app asks for consent itself (Google's consent kit): that goes to the iPhone consent kit too")

main()
