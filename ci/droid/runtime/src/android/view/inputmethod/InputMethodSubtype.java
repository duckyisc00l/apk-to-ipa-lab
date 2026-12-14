package android.view.inputmethod;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.*;

/** A keyboard's language and layout, as Android's: keyboard apps (HeliBoard, FlorisBoard) build their own list at start. */
public final class InputMethodSubtype implements Parcelable {
    private final int mNameResId, mIconResId, mId;
    private final String mLocale, mLanguageTag, mMode, mExtraValue;
    private final boolean mAuxiliary, mOverridesImplicitlyEnabled, mAsciiCapable, mHasId;
    private final CharSequence mNameOverride;
    private final String mPkLanguageTag, mPkLayoutType;

    @Deprecated public InputMethodSubtype(int nameId, int iconId, String locale, String mode, String extraValue, boolean isAuxiliary, boolean overridesImplicitlyEnabledSubtype) {
        this(nameId, iconId, locale, mode, extraValue, isAuxiliary, overridesImplicitlyEnabledSubtype, 0);
    }
    @Deprecated public InputMethodSubtype(int nameId, int iconId, String locale, String mode, String extraValue, boolean isAuxiliary, boolean overridesImplicitlyEnabledSubtype, int id) {
        this(nameId, iconId, locale, "", mode, extraValue, isAuxiliary, overridesImplicitlyEnabledSubtype, id, id != 0, false, null, null, null);
    }
    private InputMethodSubtype(int nameId, int iconId, String locale, String tag, String mode, String extra, boolean aux, boolean overrides,
            int id, boolean hasId, boolean ascii, CharSequence nameOverride, String pkTag, String pkLayout) {
        mNameResId = nameId; mIconResId = iconId; mLocale = locale != null ? locale : ""; mLanguageTag = tag != null ? tag : "";
        mMode = mode != null ? mode : ""; mExtraValue = extra != null ? extra : ""; mAuxiliary = aux; mOverridesImplicitlyEnabled = overrides;
        mHasId = hasId; mId = hasId ? id : Arrays.hashCode(new Object[] { mLocale, mMode, mExtraValue, aux, overrides, ascii });
        mAsciiCapable = ascii; mNameOverride = nameOverride != null ? nameOverride : ""; mPkLanguageTag = pkTag; mPkLayoutType = pkLayout;
    }
    public int getNameResId() { return mNameResId; }
    public CharSequence getNameOverride() { return mNameOverride; }
    public int getIconResId() { return mIconResId; }
    @Deprecated public String getLocale() { return mLocale; }
    public String getLanguageTag() { return mLanguageTag; }
    public String getMode() { return mMode; }
    public String getExtraValue() { return mExtraValue; }
    public boolean isAuxiliary() { return mAuxiliary; }
    public boolean overridesImplicitlyEnabledSubtype() { return mOverridesImplicitlyEnabled; }
    public boolean isAsciiCapable() { return mAsciiCapable; }
    public android.icu.util.ULocale getPhysicalKeyboardHintLanguageTag() { return mPkLanguageTag == null ? null : new android.icu.util.ULocale(mPkLanguageTag); }
    public String getPhysicalKeyboardHintLayoutType() { return mPkLayoutType != null ? mPkLayoutType : ""; }
    public CharSequence getDisplayName(android.content.Context context, String packageName, android.content.pm.ApplicationInfo appInfo) {
        if (mNameResId == 0) return mNameOverride.length() > 0 ? mNameOverride : localeName();
        try {
            String s = context.getResources().getString(mNameResId);
            return s.contains("%s") ? String.format(s, localeName()) : s;
        } catch (RuntimeException e) { return localeName(); }
    }
    private String localeName() {
        String t = mLanguageTag.length() > 0 ? mLanguageTag : mLocale.replace('_', '-');
        Locale l = t.isEmpty() ? Locale.ROOT : new Locale(t.split("-")[0], t.contains("-") ? t.substring(t.indexOf('-') + 1) : "");
        return l.getDisplayName(l);
    }
    private Map<String, String> extras() {
        Map<String, String> m = new HashMap<String, String>();
        for (String pair : mExtraValue.split(",")) {
            if (pair.isEmpty()) continue;
            int i = pair.indexOf('=');
            if (i < 0) m.put(pair, null); else m.put(pair.substring(0, i), pair.substring(i + 1));
        }
        return m;
    }
    public boolean containsExtraValueKey(String key) { return extras().containsKey(key); }
    public String getExtraValueOf(String key) { return extras().get(key); }
    @Override public int hashCode() { return mId; }
    @Override public boolean equals(Object o) {
        if (!(o instanceof InputMethodSubtype)) return false;
        InputMethodSubtype s = (InputMethodSubtype) o;
        if (s.mHasId || mHasId) return s.mId == mId;
        return s.mNameResId == mNameResId && s.mMode.equals(mMode) && s.mIconResId == mIconResId && s.mLocale.equals(mLocale)
            && s.mLanguageTag.equals(mLanguageTag) && s.mExtraValue.equals(mExtraValue) && s.mAuxiliary == mAuxiliary
            && s.mOverridesImplicitlyEnabled == mOverridesImplicitlyEnabled && s.mAsciiCapable == mAsciiCapable;
    }
    @Override public String toString() { return "InputMethodSubtype{" + mLocale + " " + mMode + " " + mExtraValue + "}"; }
    public int describeContents() { return 0; }
    public void writeToParcel(Parcel d, int flags) {
        d.writeInt(mNameResId); d.writeInt(mIconResId); d.writeString(mLocale); d.writeString(mLanguageTag); d.writeString(mMode);
        d.writeString(mExtraValue); d.writeInt(mAuxiliary ? 1 : 0); d.writeInt(mOverridesImplicitlyEnabled ? 1 : 0); d.writeInt(mId);
        d.writeInt(mHasId ? 1 : 0); d.writeInt(mAsciiCapable ? 1 : 0); d.writeString(mNameOverride.toString());
    }
    public static final Parcelable.Creator<InputMethodSubtype> CREATOR = new Parcelable.Creator<InputMethodSubtype>() {
        public InputMethodSubtype createFromParcel(Parcel p) {
            return new InputMethodSubtype(p.readInt(), p.readInt(), p.readString(), p.readString(), p.readString(), p.readString(),
                p.readInt() != 0, p.readInt() != 0, p.readInt(), p.readInt() != 0, p.readInt() != 0, p.readString(), null, null);
        }
        public InputMethodSubtype[] newArray(int n) { return new InputMethodSubtype[n]; }
    };

    public static class InputMethodSubtypeBuilder {
        private int mNameResId, mIconResId, mId; private boolean mHasId, mAux, mOverrides, mAscii;
        private String mLocale = "", mTag = "", mMode = "", mExtra = "", mPkTag, mPkLayout; private CharSequence mNameOverride = "";
        public InputMethodSubtypeBuilder setIsAuxiliary(boolean v) { mAux = v; return this; }
        public InputMethodSubtypeBuilder setOverridesImplicitlyEnabledSubtype(boolean v) { mOverrides = v; return this; }
        public InputMethodSubtypeBuilder setIsAsciiCapable(boolean v) { mAscii = v; return this; }
        public InputMethodSubtypeBuilder setSubtypeIconResId(int v) { mIconResId = v; return this; }
        public InputMethodSubtypeBuilder setSubtypeNameResId(int v) { mNameResId = v; return this; }
        public InputMethodSubtypeBuilder setSubtypeNameOverride(CharSequence v) { mNameOverride = v; return this; }
        public InputMethodSubtypeBuilder setSubtypeId(int v) { mId = v; mHasId = true; return this; }
        public InputMethodSubtypeBuilder setSubtypeLocale(String v) { mLocale = v != null ? v : ""; return this; }
        public InputMethodSubtypeBuilder setLanguageTag(String v) { mTag = v != null ? v : ""; return this; }
        public InputMethodSubtypeBuilder setSubtypeMode(String v) { mMode = v != null ? v : ""; return this; }
        public InputMethodSubtypeBuilder setSubtypeExtraValue(String v) { mExtra = v != null ? v : ""; return this; }
        public InputMethodSubtypeBuilder setPhysicalKeyboardHint(android.icu.util.ULocale tag, String layoutType) { mPkTag = tag == null ? null : tag.toLanguageTag(); mPkLayout = layoutType; return this; }
        public InputMethodSubtype build() {
            return new InputMethodSubtype(mNameResId, mIconResId, mLocale, mTag, mMode, mExtra, mAux, mOverrides, mId, mHasId, mAscii, mNameOverride, mPkTag, mPkLayout);
        }
    }
}
