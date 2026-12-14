package android.app;

import android.graphics.Color;
import android.os.Parcel;
import android.os.Parcelable;

/** The main colours of the home-screen wallpaper (Android picks themes from them). An iPhone app can't see the
 *  wallpaper, so the colours come from the app's own accent colour. */
public final class WallpaperColors implements Parcelable {
    public static final int HINT_SUPPORTS_DARK_TEXT = 1, HINT_SUPPORTS_DARK_THEME = 2;
    private final Color mPrimary, mSecondary, mTertiary; private final int mHints;
    public WallpaperColors(Color primary, Color secondary, Color tertiary) { this(primary, secondary, tertiary, 0); }
    public WallpaperColors(Color primary, Color secondary, Color tertiary, int hints) {
        if (primary == null) throw new IllegalArgumentException("Primary color should never be null.");
        mPrimary = primary; mSecondary = secondary; mTertiary = tertiary; mHints = hints;
    }
    public static WallpaperColors fromBitmap(android.graphics.Bitmap b) { return lab$fromApp(); }
    public static WallpaperColors fromDrawable(android.graphics.drawable.Drawable d) {
        if (d instanceof android.graphics.drawable.ColorDrawable) return new WallpaperColors(Color.valueOf(((android.graphics.drawable.ColorDrawable) d).getColor()), null, null);
        return lab$fromApp();
    }
    static WallpaperColors lab$fromApp() {
        int a = lab.droid.Droid.accent();
        int r = Color.red(a), g = Color.green(a), b = Color.blue(a);
        boolean light = (r * 299 + g * 587 + b * 114) / 1000 > 160;
        return new WallpaperColors(Color.valueOf(a), null, null, light ? HINT_SUPPORTS_DARK_TEXT : 0);
    }
    public Color getPrimaryColor() { return mPrimary; }
    public Color getSecondaryColor() { return mSecondary; }
    public Color getTertiaryColor() { return mTertiary; }
    public java.util.List<Color> getMainColors() {
        java.util.List<Color> l = new java.util.ArrayList<Color>(); l.add(mPrimary); if (mSecondary != null) l.add(mSecondary); if (mTertiary != null) l.add(mTertiary); return l;
    }
    public int getColorHints() { return mHints; }
    @Override public boolean equals(Object o) {
        if (!(o instanceof WallpaperColors)) return false; WallpaperColors w = (WallpaperColors) o;
        return getMainColors().equals(w.getMainColors()) && mHints == w.mHints;
    }
    @Override public int hashCode() { return getMainColors().hashCode() * 31 + mHints; }
    @Override public String toString() { return "WallpaperColors{primary=" + mPrimary + ", hints=" + mHints + "}"; }
    public int describeContents() { return 0; }
    public void writeToParcel(Parcel p, int flags) { p.lab$put(this); }
    public static final Creator<WallpaperColors> CREATOR = new Creator<WallpaperColors>() {
        public WallpaperColors createFromParcel(Parcel p) { Object o = p.lab$take(); return o instanceof WallpaperColors ? (WallpaperColors) o : lab$fromApp(); }
        public WallpaperColors[] newArray(int n) { return new WallpaperColors[n]; }
    };
}
