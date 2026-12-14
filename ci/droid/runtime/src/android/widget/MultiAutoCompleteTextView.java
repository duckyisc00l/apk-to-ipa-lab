package android.widget;

import android.content.Context;
import android.text.Editable;
import android.text.Selection;
import android.text.Spanned;
import android.text.SpannableString;
import android.text.TextUtils;
import android.util.AttributeSet;

/** Autocomplete for each token in a list (e.g. comma-separated addresses): completes the token at the cursor. */
public class MultiAutoCompleteTextView extends AutoCompleteTextView {
    public interface Tokenizer { int findTokenStart(CharSequence text, int cursor); int findTokenEnd(CharSequence text, int cursor); CharSequence terminateToken(CharSequence text); }
    public static class CommaTokenizer implements Tokenizer {
        public int findTokenStart(CharSequence t, int cursor) { int i = cursor; while (i > 0 && t.charAt(i - 1) != ',') i--; while (i < cursor && t.charAt(i) == ' ') i++; return i; }
        public int findTokenEnd(CharSequence t, int cursor) { int i = cursor, len = t.length(); while (i < len) { if (t.charAt(i) == ',') return i; i++; } return len; }
        public CharSequence terminateToken(CharSequence t) {
            int i = t.length(); while (i > 0 && t.charAt(i - 1) == ' ') i--;
            if (i > 0 && t.charAt(i - 1) == ',') return t;
            if (t instanceof Spanned) { SpannableString sp = new SpannableString(t + ", "); TextUtils.copySpansFrom((Spanned) t, 0, t.length(), Object.class, sp, 0); return sp; }
            return t + ", ";
        }
    }
    private Tokenizer mTokenizer;
    public MultiAutoCompleteTextView(Context c) { this(c, null); }
    public MultiAutoCompleteTextView(Context c, AttributeSet a) { this(c, a, 0); }
    public MultiAutoCompleteTextView(Context c, AttributeSet a, int s) { this(c, a, s, 0); }
    public MultiAutoCompleteTextView(Context c, AttributeSet a, int s, int r) { super(c, a, s, r); }
    public void setTokenizer(Tokenizer t) { mTokenizer = t; }
    private int cursor() { int e = getSelectionEnd(); return e < 0 ? getText().length() : e; }
    @Override public boolean enoughToFilter() {
        if (mTokenizer == null) return false;
        Editable t = getText(); int end = cursor(), start = mTokenizer.findTokenStart(t, end);
        return end - start >= getThreshold();
    }
    @Override protected void performFiltering(CharSequence text, int keyCode) {
        if (mTokenizer == null) { super.performFiltering(text, keyCode); return; }
        int end = cursor(), start = mTokenizer.findTokenStart(text, end);
        performFiltering(text, start, end, keyCode);
    }
    protected void performFiltering(CharSequence text, int start, int end, int keyCode) { getFilter().filter(text.subSequence(start, end), this); }
    @Override public void performValidation() {}
    @Override protected void replaceText(CharSequence text) {
        clearComposingText();
        Editable e = getText(); int end = cursor(), start = mTokenizer == null ? 0 : mTokenizer.findTokenStart(e, end);
        CharSequence rep = mTokenizer == null ? text : mTokenizer.terminateToken(text);
        e.replace(start, end, rep);
        Selection.setSelection(e, Math.min(e.length(), start + rep.length()));
    }
}
