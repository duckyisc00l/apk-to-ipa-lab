package android.text.style;

public interface LineBackgroundSpan extends ParagraphStyle {
    void drawBackground(android.graphics.Canvas c, android.graphics.Paint p, int left, int right, int top, int baseline, int bottom, CharSequence text, int start, int end, int lineNumber);
    class Standard implements LineBackgroundSpan, android.text.ParcelableSpan {
        private final int color;
        public Standard(int color) { this.color = color; }
        public int getColor() { return color; }
        public void drawBackground(android.graphics.Canvas c, android.graphics.Paint p, int left, int right, int top, int baseline, int bottom, CharSequence text, int start, int end, int lineNumber) {
            int old = p.getColor(); p.setColor(color); c.drawRect(left, top, right, bottom, p); p.setColor(old);
        }
        public int getSpanTypeId() { return 27; }
        public int describeContents() { return 0; }
        public void writeToParcel(android.os.Parcel d, int f) {}
    }
}
