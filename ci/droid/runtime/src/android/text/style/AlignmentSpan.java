package android.text.style;

import android.text.Layout;

public interface AlignmentSpan extends ParagraphStyle {
    Layout.Alignment getAlignment();
    class Standard implements AlignmentSpan, android.text.ParcelableSpan {
        private final Layout.Alignment align;
        public Standard(Layout.Alignment a) { align = a; }
        public Layout.Alignment getAlignment() { return align; }
        public int getSpanTypeId() { return 1; }
        public int describeContents() { return 0; }
        public void writeToParcel(android.os.Parcel d, int f) {}
    }
}
