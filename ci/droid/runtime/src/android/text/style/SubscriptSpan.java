package android.text.style;

import android.text.TextPaint;

public class SubscriptSpan extends MetricAffectingSpan implements android.text.ParcelableSpan {

    public SubscriptSpan() {}
    public void updateDrawState(TextPaint tp) { tp.baselineShift -= (int) (tp.ascent() / 2); }
    public void updateMeasureState(TextPaint tp) { updateDrawState(tp); }
    public int getSpanTypeId() { return 15; }
    public int describeContents() { return 0; }
    public void writeToParcel(android.os.Parcel d, int f) {}
}
