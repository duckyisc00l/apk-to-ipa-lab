package com.google.android.gms.ads.rewarded;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.ads.*;
import com.google.android.gms.ads.admanager.AdManagerAdRequest;
import com.google.android.gms.ads.rewarded.*;
import lab.droid.gms.Ads;
import lab.droid.gms.FullScreen;

/** Google's RewardedAd, loaded and shown by Google's iPhone ads kit; the reward is the one set up for the iPhone ad unit */
public abstract class RewardedAd {
    FullScreen f; ServerSideVerificationOptions ssv; OnAdMetadataChangedListener meta;
    public RewardedAd() {}
    static final class Impl extends RewardedAd {}
    public static void load(Context c, String unit, AdRequest r, final RewardedAdLoadCallback cb) { go(unit, cb); }
    public static void load(Context c, String unit, AdManagerAdRequest r, final RewardedAdLoadCallback cb) { go(unit, cb); }
    static void go(String unit, final RewardedAdLoadCallback cb) {
        FullScreen.load(Ads.REWARDED, unit, new FullScreen.Loaded() {
            public void loaded(FullScreen f) { Impl a = new Impl(); a.f = f; if (cb != null) cb.onAdLoaded(a); }
            public void failed(LoadAdError e, int code, String msg) { if (cb != null) cb.onAdFailedToLoad(e); }
        });
    }
    public static boolean isAdAvailable(Context c, String unit) { return false; }
    public static RewardedAd pollAd(Context c, String unit) { return null; }
    public String getAdUnitId() { return f.androidUnit; }
    public FullScreenContentCallback getFullScreenContentCallback() { return f.callback; }
    public void setFullScreenContentCallback(FullScreenContentCallback c) { f.callback = c; }
    public void setImmersiveMode(boolean on) { f.immersive = on; }
    public ResponseInfo getResponseInfo() { return null; }
    public RewardItem getRewardItem() { return Ads.reward(f.rewardType, f.rewardAmount); }
    public Bundle getAdMetadata() { return new Bundle(); }
    public void setOnAdMetadataChangedListener(OnAdMetadataChangedListener l) { meta = l; }
    public OnAdMetadataChangedListener getOnAdMetadataChangedListener() { return meta; }
    public void setServerSideVerificationOptions(ServerSideVerificationOptions o) {
        ssv = o; if (o != null) Ads.flag("server-side reward checks: the iPhone kit's own options aren't set from the app's yet");
    }
    public void show(Activity a, OnUserEarnedRewardListener l) { f.show(l); }
    public void setOnPaidEventListener(OnPaidEventListener l) { f.paid = l; }
    public OnPaidEventListener getOnPaidEventListener() { return f.paid; }
    public long getPlacementId() { return f.placement; }
    public void setPlacementId(long p) { f.placement = p; }
}
