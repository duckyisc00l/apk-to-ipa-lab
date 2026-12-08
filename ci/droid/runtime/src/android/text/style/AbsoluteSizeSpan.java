package android.text.style;

import android.text.TextPaint;

public class AbsoluteSizeSpan extends MetricAffectingSpan implements android.text.ParcelableSpan {
    private final int size; private final boolean dip;
    public AbsoluteSizeSpan(int size) { this(size, false); }
    public AbsoluteSizeSpan(int size, boolean dip) { this.size = size; this.dip = dip; }
    public int getSize() { return size; }
    public boolean getDip() { return dip; }
    public void updateDrawState(TextPaint tp) { tp.setTextSize(dip ? size * tp.density : size); }
    public void updateMeasureState(TextPaint tp) { updateDrawState(tp); }
    public int getSpanTypeId() { return 16; }
    public int describeContents() { return 0; }
    public void writeToParcel(android.os.Parcel d, int f) {}
}
