package android.text.style;

import android.text.TextPaint;

public class RelativeSizeSpan extends MetricAffectingSpan implements android.text.ParcelableSpan {
    private final float proportion;
    public RelativeSizeSpan(float p) { proportion = p; }
    public float getSizeChange() { return proportion; }
    public void updateDrawState(TextPaint tp) { tp.setTextSize(tp.getTextSize() * proportion); }
    public void updateMeasureState(TextPaint tp) { updateDrawState(tp); }
    public int getSpanTypeId() { return 3; }
    public int describeContents() { return 0; }
    public void writeToParcel(android.os.Parcel d, int f) {}
}
