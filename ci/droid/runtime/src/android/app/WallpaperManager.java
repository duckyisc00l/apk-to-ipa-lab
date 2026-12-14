package android.app;

import android.content.ComponentName;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import java.io.IOException;
import java.io.InputStream;
import lab.droid.Droid;

/** The home-screen wallpaper. An iPhone app can neither read nor set it, so reads give a plain dark picture whose
 *  colours follow the app's accent (as Android themes follow the wallpaper), and setting it is refused quietly, as on
 *  an Android device where the user doesn't allow it. */
public class WallpaperManager {
    public static final int FLAG_SYSTEM = 1, FLAG_LOCK = 2;
    public static final String ACTION_CHANGE_LIVE_WALLPAPER = "android.service.wallpaper.CHANGE_LIVE_WALLPAPER";
    public static final String ACTION_CROP_AND_SET_WALLPAPER = "android.service.wallpaper.CROP_AND_SET_WALLPAPER";
    public static final String ACTION_LIVE_WALLPAPER_CHOOSER = "android.service.wallpaper.LIVE_WALLPAPER_CHOOSER";
    public static final String EXTRA_LIVE_WALLPAPER_COMPONENT = "android.service.wallpaper.extra.LIVE_WALLPAPER_COMPONENT";
    public static final String COMMAND_TAP = "android.wallpaper.tap", COMMAND_DROP = "android.home.drop", COMMAND_SECONDARY_TAP = "android.wallpaper.secondaryTap";
    public static final String WALLPAPER_PREVIEW_META_DATA = "android.wallpaper.preview";

    public interface OnColorsChangedListener { void onColorsChanged(WallpaperColors colors, int which); }

    private static WallpaperManager sInstance;
    private final Context mContext;
    WallpaperManager(Context c) { mContext = c; }
    public static synchronized WallpaperManager getInstance(Context context) {
        if (sInstance == null) sInstance = new WallpaperManager(context == null ? null : context.getApplicationContext() != null ? context.getApplicationContext() : context);
        return sInstance;
    }

    public WallpaperColors getWallpaperColors(int which) { return WallpaperColors.lab$fromApp(); }
    public void addOnColorsChangedListener(OnColorsChangedListener l, Handler h) { }
    public void removeOnColorsChangedListener(OnColorsChangedListener l) { }
    public int getWallpaperId(int which) { return 1; }
    public WallpaperInfo getWallpaperInfo() { return null; }
    public WallpaperInfo getWallpaperInfo(int which) { return null; }
    public boolean isWallpaperSupported() { return true; }
    public boolean isSetWallpaperAllowed() { return false; }
    public boolean isWallpaperBackupEligible(int which) { return false; }

    /** a BitmapDrawable, as Android's is (launchers cast it to read the picture's colours: Lawnchair). The picture is the
     *  plain colour the app's screens sit on, small, since it is stretched to whatever bounds it gets. */
    private static Drawable picture() {
        android.graphics.Bitmap b = android.graphics.Bitmap.createBitmap(16, 16, android.graphics.Bitmap.Config.ARGB_8888);
        b.eraseColor(0xFF202124);
        return new android.graphics.drawable.BitmapDrawable(null, b);
    }
    public Drawable getDrawable() { return picture(); }
    public Drawable getDrawable(int which) { return picture(); }
    public Drawable peekDrawable() { return picture(); }
    public Drawable peekDrawable(int which) { return picture(); }
    public Drawable getFastDrawable() { return picture(); }
    public Drawable getFastDrawable(int which) { return picture(); }
    public Drawable peekFastDrawable() { return picture(); }
    public Drawable peekFastDrawable(int which) { return picture(); }
    public Drawable getBuiltInDrawable() { return picture(); }
    public Drawable getBuiltInDrawable(int which) { return picture(); }
    public Drawable getBuiltInDrawable(int w, int h, boolean scaleToFit, float ha, float va) { return picture(); }
    public android.os.ParcelFileDescriptor getWallpaperFile(int which) { return null; }

    private static int refused(String what) { Droid.missing("WallpaperManager." + what + ": an iPhone app can't change the wallpaper"); return 0; }
    public void setBitmap(Bitmap b) throws IOException { refused("setBitmap"); }
    public int setBitmap(Bitmap b, Rect crop, boolean allowBackup) throws IOException { return refused("setBitmap"); }
    public int setBitmap(Bitmap b, Rect crop, boolean allowBackup, int which) throws IOException { return refused("setBitmap"); }
    public void setResource(int resid) throws IOException { refused("setResource"); }
    public int setResource(int resid, int which) throws IOException { return refused("setResource"); }
    public void setStream(InputStream s) throws IOException { refused("setStream"); }
    public int setStream(InputStream s, Rect crop, boolean allowBackup) throws IOException { return refused("setStream"); }
    public int setStream(InputStream s, Rect crop, boolean allowBackup, int which) throws IOException { return refused("setStream"); }
    public void clear() throws IOException { }
    public void clear(int which) throws IOException { }
    public void clearWallpaper() { }
    public void forgetLoadedWallpaper() { }
    public android.content.Intent getCropAndSetWallpaperIntent(android.net.Uri imageUri) {
        throw new IllegalArgumentException("Cannot use passed URI to set wallpaper; check that the type returned by ContentProvider matches image/*");
    }

    public int getDesiredMinimumWidth() { return mContext == null ? 0 : mContext.getResources().getDisplayMetrics().widthPixels; }
    public int getDesiredMinimumHeight() { return mContext == null ? 0 : mContext.getResources().getDisplayMetrics().heightPixels; }
    public void suggestDesiredDimensions(int w, int h) { }
    public void setDisplayPadding(Rect padding) { }
    public void setWallpaperOffsets(android.os.IBinder token, float x, float y) { }
    public void setWallpaperOffsetSteps(float x, float y) { }
    public void clearWallpaperOffsets(android.os.IBinder token) { }
    public void sendWallpaperCommand(android.os.IBinder token, String action, int x, int y, int z, android.os.Bundle extras) { }
    public boolean setWallpaperComponent(ComponentName name) { return false; }
}
