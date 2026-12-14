package android.text.style;

import android.text.TextPaint;

public class SuperscriptSpan extends MetricAffectingSpan implements android.text.ParcelableSpan {

    public SuperscriptSpan() {}
    public void updateDrawState(TextPaint tp) { tp.baselineShift += (int) (tp.ascent() / 2); }
    public void updateMeasureState(TextPaint tp) { updateDrawState(tp); }
    public int getSpanTypeId() { return 14; }
    public int describeContents() { return 0; }
    public void writeToParcel(android.os.Parcel d, int f) {}
}
