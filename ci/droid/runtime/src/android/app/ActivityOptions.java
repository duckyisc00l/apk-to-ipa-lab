package android.app;

import android.content.Context;
import android.os.Bundle;
import android.view.View;

/** Options for starting an activity. Screen transitions are the iPhone's own, so the options only carry what an app
 *  reads back from them. */
public class ActivityOptions {
    public static final String KEY_SPLASH_SCREEN_STYLE = "android.activity.splashScreenStyle";
    public static final int MODE_BACKGROUND_ACTIVITY_START_ALLOWED = 1, MODE_BACKGROUND_ACTIVITY_START_DENIED = 2, MODE_BACKGROUND_ACTIVITY_START_SYSTEM_DEFINED = 0;
    private int mDisplayId = -1, mSplashStyle, mBgMode;
    private boolean mLockTask, mShareIdentity, mPending;
    private android.graphics.Rect mBounds;
    ActivityOptions() {}
    public static ActivityOptions makeBasic() { return new ActivityOptions(); }
    public static ActivityOptions makeCustomAnimation(Context c, int enterResId, int exitResId) { return new ActivityOptions(); }
    public static ActivityOptions makeCustomAnimation(Context c, int enterResId, int exitResId, int bg) { return new ActivityOptions(); }
    public static ActivityOptions makeScaleUpAnimation(View source, int x, int y, int w, int h) { return new ActivityOptions(); }
    public static ActivityOptions makeClipRevealAnimation(View source, int x, int y, int w, int h) { return new ActivityOptions(); }
    public static ActivityOptions makeThumbnailScaleUpAnimation(View source, android.graphics.Bitmap b, int x, int y) { return new ActivityOptions(); }
    public static ActivityOptions makeSceneTransitionAnimation(Activity a, View shared, String name) { return new ActivityOptions(); }
    @SafeVarargs public static ActivityOptions makeSceneTransitionAnimation(Activity a, android.util.Pair<View, String>... shared) { return new ActivityOptions(); }
    public static ActivityOptions makeTaskLaunchBehind() { return new ActivityOptions(); }
    public Bundle toBundle() { Bundle b = new Bundle(); if (mSplashStyle != 0) b.putInt(KEY_SPLASH_SCREEN_STYLE, mSplashStyle); return b; }
    public void update(ActivityOptions o) {}
    public void requestUsageTimeReport(PendingIntent p) {}
    public ActivityOptions setLaunchDisplayId(int id) { mDisplayId = id; return this; }
    public int getLaunchDisplayId() { return mDisplayId; }
    public ActivityOptions setLaunchBounds(android.graphics.Rect r) { mBounds = r == null ? null : new android.graphics.Rect(r); return this; }
    public android.graphics.Rect getLaunchBounds() { return mBounds; }
    public ActivityOptions setLockTaskEnabled(boolean b) { mLockTask = b; return this; }
    public boolean getLockTaskMode() { return mLockTask; }
    public ActivityOptions setSplashScreenStyle(int s) { mSplashStyle = s; return this; }
    public int getSplashScreenStyle() { return mSplashStyle; }
    public ActivityOptions setShareIdentityEnabled(boolean b) { mShareIdentity = b; return this; }
    public boolean isShareIdentityEnabled() { return mShareIdentity; }
    public ActivityOptions setPendingIntentBackgroundActivityStartMode(int m) { mBgMode = m; return this; }
    public int getPendingIntentBackgroundActivityStartMode() { return mBgMode; }
    public ActivityOptions setPendingIntentCreatorBackgroundActivityStartMode(int m) { mBgMode = m; return this; }
    public int getPendingIntentCreatorBackgroundActivityStartMode() { return mBgMode; }
    @Deprecated public ActivityOptions setPendingIntentBackgroundActivityLaunchAllowed(boolean b) { mPending = b; return this; }
    @Deprecated public boolean isPendingIntentBackgroundActivityLaunchAllowed() { return mPending; }
    public ActivityOptions setAppVerificationBundle(Bundle b) { return this; }
    @Override public String toString() { return "ActivityOptions(" + hashCode() + ")"; }
}
