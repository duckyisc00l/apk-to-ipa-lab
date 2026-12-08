package android.text.style;

import android.text.TextPaint;

public class TypefaceSpan extends MetricAffectingSpan implements android.text.ParcelableSpan {
    private final String family; private final android.graphics.Typeface typeface;
    public TypefaceSpan(String family) { this.family = family; typeface = null; }
    public TypefaceSpan(android.graphics.Typeface tf) { family = null; typeface = tf; }
    public String getFamily() { return family; }
    public android.graphics.Typeface getTypeface() { return typeface; }
    public void updateDrawState(TextPaint tp) { apply(tp); }
    public void updateMeasureState(TextPaint tp) { apply(tp); }
    private void apply(TextPaint tp) {
        android.graphics.Typeface old = tp.getTypeface(); int style = old == null ? 0 : old.getStyle();
        tp.setTypeface(typeface != null ? typeface : android.graphics.Typeface.create(family, style));
    }
    public int getSpanTypeId() { return 13; }
    public int describeContents() { return 0; }
    public void writeToParcel(android.os.Parcel d, int f) {}
}
