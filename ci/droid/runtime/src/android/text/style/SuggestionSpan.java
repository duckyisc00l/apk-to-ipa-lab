package android.text.style;

import android.text.TextPaint;

public class SuggestionSpan extends CharacterStyle implements android.text.ParcelableSpan {
    public static final int FLAG_EASY_CORRECT = 1, FLAG_MISSPELLED = 2, FLAG_AUTO_CORRECTION = 4, FLAG_GRAMMAR_ERROR = 8, SUGGESTIONS_MAX_SIZE = 5;
    public static final String ACTION_SUGGESTION_PICKED = "android.text.style.SUGGESTION_PICKED", SUGGESTION_SPAN_PICKED_AFTER = "after",
        SUGGESTION_SPAN_PICKED_BEFORE = "before", SUGGESTION_SPAN_PICKED_HASHCODE = "hashcode";
    private final String[] suggestions; private int flags;
    public SuggestionSpan(android.content.Context c, String[] s, int flags) { this(c, null, s, flags, null); }
    public SuggestionSpan(java.util.Locale l, String[] s, int flags) { this(null, l, s, flags, null); }
    public SuggestionSpan(android.content.Context c, java.util.Locale l, String[] s, int flags, Class<?> notification) { suggestions = s == null ? new String[0] : s; this.flags = flags; }
    public String[] getSuggestions() { return suggestions; }
    public int getFlags() { return flags; } public void setFlags(int f) { flags = f; }
    public String getLocale() { return ""; } public java.util.Locale getLocaleObject() { return null; }
    public int getUnderlineColor() { return 0; }
    public void updateDrawState(TextPaint tp) {}
    public int getSpanTypeId() { return 19; }
    public int describeContents() { return 0; }
    public void writeToParcel(android.os.Parcel d, int f) {}
}
