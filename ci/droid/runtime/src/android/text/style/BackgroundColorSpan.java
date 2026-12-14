package android.text.style;

import android.text.TextPaint;

public class BackgroundColorSpan extends CharacterStyle implements UpdateAppearance, android.text.ParcelableSpan {
    private final int color;
    public BackgroundColorSpan(int color) { this.color = color; }
    public BackgroundColorSpan(android.os.Parcel p) { this(0); }
    public int getBackgroundColor() { return color; }
    public void updateDrawState(TextPaint tp) { tp.bgColor = color; }
    public int getSpanTypeId() { return 12; }
    public int describeContents() { return 0; }
    public void writeToParcel(android.os.Parcel d, int f) {}
}
