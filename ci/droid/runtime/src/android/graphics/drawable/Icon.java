package android.graphics.drawable;

import android.content.Context;
import android.graphics.Bitmap;

public final class Icon implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<Icon> CREATOR = new android.os.Parcel.lab$Ref<Icon>(Icon.class);
    private final int mRes; private final Bitmap mBitmap;
    private Icon(int res, Bitmap b) { mRes = res; mBitmap = b; }
    public static Icon createWithResource(Context c, int resId) { return new Icon(resId, null); }
    public static Icon createWithResource(String pkg, int resId) { return new Icon(resId, null); }
    public static Icon createWithBitmap(Bitmap b) { return new Icon(0, b); }
    public static Icon createWithAdaptiveBitmap(Bitmap b) { return new Icon(0, b); }
    public static Icon createWithData(byte[] d, int off, int len) { return new Icon(0, android.graphics.BitmapFactory.decodeByteArray(d, off, len)); }
    public static Icon createWithContentUri(String uri) { return new Icon(0, null); }
    public static Icon createWithContentUri(android.net.Uri uri) { return new Icon(0, null); }
    public static Icon createWithFilePath(String path) { return new Icon(0, android.graphics.BitmapFactory.decodeFile(path)); }
    public Icon setTint(int t) { return this; }
    public Icon setTintList(android.content.res.ColorStateList t) { return this; }
    public int getResId() { return mRes; }
    public int getType() { return mRes != 0 ? 2 : 1; }
    public Drawable loadDrawable(Context c) { return mRes != 0 ? c.getResources().getDrawable(mRes) : mBitmap != null ? new BitmapDrawable(null, mBitmap) : null; }
    public int describeContents() { return 0; }
    public void writeToParcel(android.os.Parcel p, int f) { p.lab$put(this); }
}
