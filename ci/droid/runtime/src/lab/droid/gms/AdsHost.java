package lab.droid.gms;

/**
 * Google's ads kit on the platform: the iPhone's Google Mobile Ads SDK (lab.droid.ios.IosAds), or a stand-in on the
 * Linux test bench (lab.droid.headless.HeadlessAds). The runtime's own copies of the Android ads classes
 * (runtime/ads, built in only when an app uses Google's ads) talk to it through lab.droid.gms.Ads.
 * Everything that comes back goes to the sink as (id, event, text, a, b), on the main thread:
 * 1 started (id 0; text = adapters), 2 consent message problem (id 0), 3 no consent to show ads (id 0), 4 ad inspector closed,
 * 10 loaded (banner: a, b = width, height in points; full-screen: text = reward type, a = reward amount),
 * 11 failed to load (text = message, a = the iPhone kit's error code), 12 impression, 13 click, 14 opened, 15 closed,
 * 16 failed to show (text, a = code), 17 reward earned (text = type, a = amount), 18 paid (text = currency, a = micros, b = precision),
 * 30 consent info updated, 31 consent info update failed (text, a = code), 32 consent form dismissed (text = error or null),
 * 33 consent form loaded, 34 consent form failed to load (text, a = code)
 */
public interface AdsHost {
    interface Sink { void event(int id, int what, String text, double a, double b); }
    void sink(Sink s);
    /** set up the kit; childTag / underAgeTag: -1 unset, 0 no, 1 yes; rating "G" "PG" "T" "MA" or ""; consent: ask
     *  Google's consent message first; att: ask App Tracking Transparency first */
    void start(String testDevices, int childTag, int underAgeTag, String rating, boolean consent, boolean att);
    /** a banner inside owner (an android.view.View): kind 0 fixed w x h, 1 anchored adaptive, 2 inline adaptive, 3 fluid */
    void banner(Object owner, int id, String unit, int kind, float wDp, float hDp);
    /** the owner view moved or changed size */
    void place(int id);
    /** full-screen ad: kind 0 interstitial, 1 rewarded, 2 rewarded interstitial, 3 app open */
    void load(int id, int kind, String unit);
    void show(int id);
    void free(int id);
    /** volume 0..1 or -1 to leave; muted 0/1 or -1 to leave */
    void volume(float v, int muted);
    void inspector();
    /** the app's own consent calls: op 0 update, 1 load and show if required, 2 privacy options form, 3 reset, 4 load, 5 show */
    void consent(int id, int op, boolean underAge, int geography, String testDevices);
    /** 0 consent status (iPhone numbering: 0 unknown, 1 required, 2 not required, 3 obtained), 1 can request ads,
     *  2 privacy options (0 unknown, 1 required, 2 not required), 3 form available */
    int state(int what);

    final class Holder { public static AdsHost host; private Holder() {} }
}
