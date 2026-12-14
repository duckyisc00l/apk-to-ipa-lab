package android.text.style;

import android.text.TextPaint;

public class UnderlineSpan extends CharacterStyle implements UpdateAppearance, android.text.ParcelableSpan {

    public UnderlineSpan() {}
    public UnderlineSpan(android.os.Parcel p) {}
    public void updateDrawState(TextPaint tp) { tp.setUnderlineText(true); }
    public int getSpanTypeId() { return 6; }
    public int describeContents() { return 0; }
    public void writeToParcel(android.os.Parcel d, int f) {}
}
