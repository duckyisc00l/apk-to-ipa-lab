package android.text.style;

import android.text.TextPaint;

public class ScaleXSpan extends MetricAffectingSpan implements android.text.ParcelableSpan {
    private final float scale;
    public ScaleXSpan(float s) { scale = s; }
    public float getScaleX() { return scale; }
    public void updateDrawState(TextPaint tp) { tp.setTextScaleX(tp.getTextScaleX() * scale); }
    public void updateMeasureState(TextPaint tp) { updateDrawState(tp); }
    public int getSpanTypeId() { return 4; }
    public int describeContents() { return 0; }
    public void writeToParcel(android.os.Parcel d, int f) {}
}
