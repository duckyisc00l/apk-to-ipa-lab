package android.text.style;

import android.content.Context;
import android.content.res.ColorStateList;
import android.text.TextPaint;

/** A text appearance style applied to a range. Size, colour, style and family come from the style's attributes. */
public class TextAppearanceSpan extends MetricAffectingSpan implements android.text.ParcelableSpan {
    private final String family; private final int style, size; private final ColorStateList color, linkColor;
    public TextAppearanceSpan(Context c, int appearance) { this(c, appearance, -1); }
    public TextAppearanceSpan(Context c, int appearance, int colorList) {
        String fam = null; int st = 0, sz = -1; ColorStateList col = null, link = null;
        try {
            lab.droid.Res r = lab.droid.Droid.res; String[] n = r.name(appearance);
            if (n != null) {
                java.util.Map<String, Object> items = new java.util.LinkedHashMap<String, Object>(); r.styleItems(n[1], items, 0); Object v;
                if ((v = items.get("android:textSize")) != null) sz = Math.round(r.dimen(v));
                if ((v = items.get("android:textStyle")) != null) { String s1 = v.toString(); st = (s1.contains("bold") ? 1 : 0) | (s1.contains("italic") ? 2 : 0); }
                if ((v = items.get("android:textColor")) != null) col = ColorStateList.valueOf(r.colorOf(v));
                if ((v = items.get("android:textColorLink")) != null) link = ColorStateList.valueOf(r.colorOf(v));
                if ((v = items.get("android:fontFamily")) != null) fam = v.toString();
                else if ((v = items.get("android:typeface")) != null) fam = v.toString();
            }
        } catch (Throwable t) {}
        family = fam; style = st; size = sz; color = col; linkColor = link;
    }
    public TextAppearanceSpan(String family, int style, int size, ColorStateList color, ColorStateList linkColor) { this.family = family; this.style = style; this.size = size; this.color = color; this.linkColor = linkColor; }
    public String getFamily() { return family; }
    public ColorStateList getTextColor() { return color; }
    public ColorStateList getLinkTextColor() { return linkColor; }
    public int getTextSize() { return size; }
    public int getTextStyle() { return style; }
    public int getTextFontWeight() { return -1; }
    public java.util.Locale getTextLocale() { return null; }
    public android.os.LocaleList getTextLocales() { return null; }
    public android.graphics.Typeface getTypeface() { return null; }
    public int getShadowColor() { return 0; } public float getShadowDx() { return 0; } public float getShadowDy() { return 0; } public float getShadowRadius() { return 0; }
    public String getFontFeatureSettings() { return null; } public String getFontVariationSettings() { return null; }
    public boolean isElegantTextHeight() { return false; } public float getLetterSpacing() { return 0; }
    public void updateDrawState(TextPaint ds) {
        updateMeasureState(ds);
        if (color != null) ds.setColor(color.getColorForState(ds.drawableState, 0));
        if (linkColor != null) ds.linkColor = linkColor.getColorForState(ds.drawableState, 0);
    }
    public void updateMeasureState(TextPaint ds) {
        if (family != null || style != 0) { android.graphics.Typeface old = ds.getTypeface(); int s = (old == null ? 0 : old.getStyle()) | style;
            ds.setTypeface(family != null ? android.graphics.Typeface.create(family, s) : android.graphics.Typeface.create(old, s)); }
        if (size > 0) ds.setTextSize(size);
    }
    public int getSpanTypeId() { return 17; }
    public int describeContents() { return 0; }
    public void writeToParcel(android.os.Parcel d, int f) {}
}
