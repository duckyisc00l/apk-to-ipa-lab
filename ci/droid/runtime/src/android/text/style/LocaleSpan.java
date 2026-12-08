package android.text.style;

import android.text.TextPaint;

public class LocaleSpan extends MetricAffectingSpan implements android.text.ParcelableSpan {
    private final java.util.Locale locale;
    public LocaleSpan(java.util.Locale l) { locale = l; }
    public LocaleSpan(android.os.LocaleList l) { locale = l == null || l.isEmpty() ? null : l.get(0); }
    public java.util.Locale getLocale() { return locale; }
    public android.os.LocaleList getLocales() { return locale == null ? android.os.LocaleList.getEmptyLocaleList() : new android.os.LocaleList(locale); }
    public void updateDrawState(TextPaint ds) {}
    public void updateMeasureState(TextPaint p) {}
    public int getSpanTypeId() { return 23; }
    public int describeContents() { return 0; }
    public void writeToParcel(android.os.Parcel d, int f) {}
}
