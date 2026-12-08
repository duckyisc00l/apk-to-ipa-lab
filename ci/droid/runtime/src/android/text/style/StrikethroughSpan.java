package android.text.style;

import android.text.TextPaint;

public class StrikethroughSpan extends CharacterStyle implements UpdateAppearance, android.text.ParcelableSpan {

    public StrikethroughSpan() {}
    public StrikethroughSpan(android.os.Parcel p) {}
    public void updateDrawState(TextPaint tp) { tp.setStrikeThruText(true); }
    public int getSpanTypeId() { return 5; }
    public int describeContents() { return 0; }
    public void writeToParcel(android.os.Parcel d, int f) {}
}
