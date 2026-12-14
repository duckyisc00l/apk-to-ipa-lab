package android.text.style;

import android.graphics.Paint;

public interface LineHeightSpan extends ParagraphStyle, WrapTogetherSpan {
    void chooseHeight(CharSequence text, int start, int end, int spanstartv, int lineHeight, Paint.FontMetricsInt fm);
    interface WithDensity extends LineHeightSpan { void chooseHeight(CharSequence text, int start, int end, int spanstartv, int lineHeight, Paint.FontMetricsInt fm, android.text.TextPaint paint); }
    class Standard implements LineHeightSpan, android.text.ParcelableSpan {
        private final int height;
        public Standard(int height) { this.height = height; }
        public int getHeight() { return height; }
        public void chooseHeight(CharSequence text, int start, int end, int spanstartv, int lineHeight, Paint.FontMetricsInt fm) {
            int h = fm.descent - fm.ascent; if (h <= 0) return;
            float ratio = height / (float) h; fm.descent = Math.round(fm.descent * ratio); fm.ascent = fm.descent - height;
        }
        public int getSpanTypeId() { return 28; }
        public int describeContents() { return 0; }
        public void writeToParcel(android.os.Parcel d, int f) {}
    }
}
