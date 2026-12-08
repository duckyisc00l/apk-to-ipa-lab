package android.text.style;

import android.text.TextPaint;

public class ForegroundColorSpan extends CharacterStyle implements UpdateAppearance, android.text.ParcelableSpan {
    private final int color;
    public ForegroundColorSpan(int color) { this.color = color; }
    public ForegroundColorSpan(android.os.Parcel p) { this(0); }
    public int getForegroundColor() { return color; }
    public void updateDrawState(TextPaint tp) { tp.setColor(color); }
    public int getSpanTypeId() { return 2; }
    public int describeContents() { return 0; }
    public void writeToParcel(android.os.Parcel d, int f) {}
}
