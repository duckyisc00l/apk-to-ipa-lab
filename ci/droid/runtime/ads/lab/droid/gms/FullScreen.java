package lab.droid.gms;

import com.google.android.gms.ads.*;
import com.google.android.gms.ads.rewarded.RewardItem;
import lab.droid.Droid;

/** one full-screen ad (interstitial, rewarded, rewarded interstitial, app open) from Google's iPhone ads kit */
public final class FullScreen {
    public interface Loaded { void loaded(FullScreen f); void failed(LoadAdError e, int code, String msg); }
    static final int[] HOST_KIND = { -1, 0, 1, 2, 3, -1 };   // Ads format -> AdsHost.load kind

    public final int id, format; public final String androidUnit;
    public FullScreenContentCallback callback; public OnPaidEventListener paid; public OnUserEarnedRewardListener reward;
    public String rewardType = ""; public double rewardAmount; public long placement; public boolean immersive;
    /** before 20.0 a full-screen ad reported to an AdListener */
    public AdListener legacy;
    private Loaded loaded; private boolean done, shown;

    private FullScreen(int format, String unit) {
        this.format = format; this.androidUnit = unit;
        this.id = Ads.listen(new Ads.Listener() { public void event(int what, String text, double a, double b) { FullScreen.this.event(what, text, a, b); } });
    }
    public static void load(final int format, final String unit, final Loaded l) {
        final FullScreen f = new FullScreen(format, unit); f.loaded = l;
        Ads.start(new Runnable() { public void run() {
            AdsHost h = Ads.host(); String ios = Ads.unit(unit, format);
            if (h == null || ios == null) { f.fail(AdRequest.ERROR_CODE_NO_FILL, h == null ? "Google's iPhone ads kit isn't in this build" : "No iPhone ad unit for " + unit); return; }
            Droid.log("droid-ads: " + Ads.FORMAT[format] + " " + unit + " -> " + ios);
            h.load(f.id, HOST_KIND[format], ios);
        } });
    }
    void fail(int code, String msg) {
        Ads.forget(id); Loaded l = loaded; loaded = null;
        Droid.log("droid-ads: " + Ads.FORMAT[format] + " failed: " + msg);
        if (l != null) l.failed(Ads.loadError(code, msg), code, msg);
    }
    public void show(OnUserEarnedRewardListener r) {
        reward = r;
        AdsHost h = Ads.host();
        if (shown || h == null) {
            AdError e = Ads.adError(shown ? 1 : 0, shown ? "The ad has already been shown." : "Google's iPhone ads kit isn't in this build");
            if (callback != null && e != null) callback.onAdFailedToShowFullScreenContent(e);
            return;
        }
        shown = true; h.show(id);
    }

    void event(int what, String text, double a, double b) {
        FullScreenContentCallback c = callback;
        if (legacy != null && what >= 12 && what <= 15) {
            AdListener l = legacy;
            if (what == 13) l.onAdClicked(); else if (what == 14) l.onAdOpened(); else if (what == 15) { finish(); l.onAdClosed(); } else try { l.onAdImpression(); } catch (Throwable t) { /* old */ }
            return;
        }
        switch (what) {
            case 10:
                rewardType = text == null ? "" : text; rewardAmount = a;
                Loaded l = loaded; loaded = null; Droid.log("droid-ads: " + Ads.FORMAT[format] + " loaded");
                if (l != null) l.loaded(this); break;
            case 11: fail(Ads.androidCode(a), text); break;
            case 12: if (c != null) try { c.onAdImpression(); } catch (AbstractMethodError e) { /* old */ } break;
            case 13: if (c != null) try { c.onAdClicked(); } catch (AbstractMethodError e) { /* old */ } break;
            case 14: if (c != null) c.onAdShowedFullScreenContent(); break;
            case 15: finish(); if (c != null) c.onAdDismissedFullScreenContent(); break;
            case 16: { finish(); AdError e = Ads.adError(a == 19 ? 1 : 0, text); if (c != null && e != null) c.onAdFailedToShowFullScreenContent(e); break; }
            case 17: { OnUserEarnedRewardListener r = reward; if (r != null) { RewardItem it = Ads.reward(text, a); r.onUserEarnedReward(it); } break; }
            case 18: Ads.paid(paid, text, a, b); break;
        }
    }
    private void finish() { if (done) return; done = true; AdsHost h = Ads.host(); if (h != null) h.free(id); Ads.forget(id); }
}
