package android.text.style;

import android.text.TextPaint;

public class StyleSpan extends MetricAffectingSpan implements android.text.ParcelableSpan {
    private final int style; private final int weightAdjustment;
    public StyleSpan(int style) { this(style, 0); }
    public StyleSpan(int style, int fontWeightAdjustment) { this.style = style; weightAdjustment = fontWeightAdjustment; }
    public int getStyle() { return style; }
    public int getFontWeightAdjustment() { return weightAdjustment; }
    public void updateDrawState(TextPaint tp) { apply(tp, style); }
    public void updateMeasureState(TextPaint tp) { apply(tp, style); }
    static void apply(android.graphics.Paint p, int style) {
        android.graphics.Typeface old = p.getTypeface(); int have = old == null ? 0 : old.getStyle(); int want = have | style;
        android.graphics.Typeface tf = old == null ? android.graphics.Typeface.defaultFromStyle(want) : android.graphics.Typeface.create(old, want);
        int fake = want & ~tf.getStyle();
        if ((fake & android.graphics.Typeface.BOLD) != 0) p.setFakeBoldText(true);
        if ((fake & android.graphics.Typeface.ITALIC) != 0) p.setTextSkewX(-0.25f);
        p.setTypeface(tf);
    }
    public int getSpanTypeId() { return 7; }
    public int describeContents() { return 0; }
    public void writeToParcel(android.os.Parcel d, int f) {}
}
