package android.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.*;
import android.text.method.*;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.*;
import java.util.*;
import lab.droid.*;

public class TextView extends View {
    public enum BufferType { NORMAL, SPANNABLE, EDITABLE }
    public interface OnEditorActionListener { boolean onEditorAction(TextView v, int actionId, KeyEvent event); }
    public static class SavedState extends View.BaseSavedState { SavedState(android.os.Parcelable p) { super(p); } }

    CharSequence mText = "";
    private CharSequence mHint;
    private int mTextColor, mHintColor = 0x61000000, mGravity = Gravity.TOP | Gravity.START, mMaxLines = Integer.MAX_VALUE, mInputType = InputType.TYPE_CLASS_TEXT, mImeOptions, mPaintFlags;
    private float mTextSizePx;
    private boolean mAllCaps, mSingleLine;
    private Typeface mTypeface = Typeface.DEFAULT;
    private ColorStateList mColors;
    private final ArrayList<TextWatcher> mWatchers = new ArrayList<TextWatcher>();
    private OnEditorActionListener mEditorAction;
    private InputFilter[] mFilters = new InputFilter[0];
    private Drawable[] mCompound = new Drawable[4];
    private int mCompoundPadding;
    private CharSequence mError;
    private final TextPaint mPaint = new TextPaint();
    private int mMaxWidth = Integer.MAX_VALUE;
    boolean lab$fromNative;

    public TextView(Context c) { this(c, null); }
    public TextView(Context c, AttributeSet a) { this(c, a, 0); }
    public TextView(Context c, AttributeSet a, int s) { this(c, a, s, 0); }
    public TextView(Context c, AttributeSet a, int s, int r) {
        super(c, a, s, r);
        // colours from the theme are the context's: a dark toolbar's theme makes its title white
        String th = c == null ? null : c.getTheme().lab$style;
        mTextColor = lab.droid.Drawables.themeColor("?android:attr/textColorPrimary", th);
        if (mTextColor == 0) mTextColor = 0xDE000000;
        mTextSizePx = lab$defaultSizeSp() * Droid.res.density();
        lab$defaults();
        if (a == null && lab$defAttrs != null) a = lab$defAttrs;
        if (a instanceof Attrs) {
            Attrs at = (Attrs) a;
            if (at.has("textSize")) mTextSizePx = at.dimen("textSize", mTextSizePx);
            // colours whose selectors name theme attributes ("?colorOnContainer") answer from this view's theme overlay
            String ov = c == null ? null : android.content.res.Resources.lab$overlayOf(c.getTheme());
            if (ov != null) Droid.res.overlay = ov;
            try {
                if (at.has("textColor")) { String tv = at.get("textColor"); mTextColor = tv != null && tv.startsWith("?") ? lab.droid.Drawables.themeColor(tv, th) : at.color("textColor", mTextColor); }
                if (at.has("textColorHint")) mHintColor = at.color("textColorHint", mHintColor);
                if (at.has("textColorLink")) mLinkColors = ColorStateList.valueOf(at.color("textColorLink", 0xFF1A73E8));
            } finally { if (ov != null) Droid.res.overlay = null; }
            Object st = at.resolved("textStyle");
            lab$applyFont(at.get("fontFamily"), st == null ? null : st.toString(), at.resolved("textFontWeight"));
            if (at.has("gravity")) mGravity = Gravity.lab$parse(at.get("gravity"), mGravity);
            {
                String[][] keys = { {"drawableLeft", "drawableStart", "drawableLeftCompat", "drawableStartCompat"}, {"drawableTop", "drawableTopCompat"}, {"drawableRight", "drawableEnd", "drawableRightCompat", "drawableEndCompat"}, {"drawableBottom", "drawableBottomCompat"} };
                for (int i = 0; i < 4; i++) for (String k : keys[i]) { String v = at.get(k); if (v != null && !"@null".equals(v)) { Drawable d = lab.droid.Drawables.from(v, getContext().getTheme().lab$style); if (d != null) { mCompound[i] = d; break; } } }
                if (at.has("drawablePadding")) mCompoundPadding = Math.round(at.dimen("drawablePadding", 0));
            }
            if (at.has("maxLines")) mMaxLines = at.integer("maxLines", mMaxLines);
            if (at.has("minLines")) mMinLines = at.integer("minLines", mMinLines);
            if (at.has("lines")) mMinLines = at.integer("lines", mMinLines);
            if (at.has("maxHeight")) mMaxHeight = Math.round(at.dimen("maxHeight", Integer.MAX_VALUE));
            if (at.has("lineSpacingExtra")) mSpacingAdd = at.dimen("lineSpacingExtra", 0);
            if (at.has("lineSpacingMultiplier")) { try { mSpacingMult = Float.parseFloat(String.valueOf(at.resolved("lineSpacingMultiplier"))); } catch (RuntimeException e) {} }
            if (at.has("lineHeight")) mLineHeightPx = Math.round(at.dimen("lineHeight", -1));
            if (at.has("includeFontPadding")) mIncludePad = at.bool("includeFontPadding", true);
            if (at.has("lines")) mMaxLines = at.integer("lines", mMaxLines);
            if (at.bool("singleLine", false)) { mSingleLine = true; mMaxLines = 1; }
            if (at.has("textAllCaps")) mAllCaps = at.bool("textAllCaps", false);
            if (at.has("inputType")) mInputType = lab$inputType(at.resolved("inputType").toString());
            if (at.has("maxLength")) mFilters = new InputFilter[] { new InputFilter.LengthFilter(at.integer("maxLength", Integer.MAX_VALUE)) };
            if (at.has("maxWidth")) mMaxWidth = Math.round(at.dimen("maxWidth", 0));
            if (at.has("ems")) mMinEms = mMaxEms = at.integer("ems", -1);
            if (at.has("minEms")) mMinEms = at.integer("minEms", -1);
            if (at.has("maxEms")) mMaxEms = at.integer("maxEms", -1);
            if (at.has("hint")) mHint = at.text("hint");
            if (at.has("autoLink")) mAutoLink = lab$autoLinkMask(at.resolved("autoLink").toString());
            if (at.has("linksClickable")) mLinksClickable = at.bool("linksClickable", true);
            String t = at.text("text");
            if (t != null) mText = lab$wrap(lab$autoLink(t));
        }
        mText = lab$wrap(mText);
        mPaint.setTextSize(mTextSizePx);
    }
    protected float lab$defaultSizeSp() { return 14; }
    /** subclass hook for widget defaults applied before the layout's own attributes */
    protected void lab$defaults() {}
    protected CharSequence lab$wrap(CharSequence t) { return t == null ? "" : t; }
    static int lab$autoLinkMask(String s) {
        if (s.length() > 0 && (Character.isDigit(s.charAt(0)) || s.startsWith("0x"))) return Res.parseInt(s);
        int m = 0;
        for (String p : s.split("\\|")) {
            p = p.trim();
            if (p.equals("web")) m |= 1; else if (p.equals("email")) m |= 2; else if (p.equals("phone")) m |= 4; else if (p.equals("map")) m |= 8; else if (p.equals("all")) m |= 15;
        }
        return m;
    }
    static int lab$inputType(String s) {
        if (Character.isDigit(s.charAt(0)) || s.startsWith("0x")) return Res.parseInt(s);
        int t = 0;
        for (String p : s.split("\\|")) {
            p = p.trim();
            if (p.equals("text")) t |= InputType.TYPE_CLASS_TEXT;
            else if (p.equals("number")) t |= InputType.TYPE_CLASS_NUMBER;
            else if (p.equals("numberDecimal")) t |= InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL;
            else if (p.equals("numberSigned")) t |= InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_SIGNED;
            else if (p.equals("phone")) t |= InputType.TYPE_CLASS_PHONE;
            else if (p.equals("textPassword")) t |= InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD;
            else if (p.equals("numberPassword")) t |= InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_VARIATION_PASSWORD;
            else if (p.equals("textEmailAddress")) t |= InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_EMAIL_ADDRESS;
            else if (p.equals("textUri")) t |= InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_URI;
            else if (p.equals("textMultiLine")) t |= InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_FLAG_MULTI_LINE;
            else if (p.equals("textCapSentences")) t |= InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_FLAG_CAP_SENTENCES;
            else if (p.equals("textCapWords")) t |= InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_FLAG_CAP_WORDS;
            else if (p.equals("none")) t |= InputType.TYPE_NULL;
        }
        return t;
    }

    protected String lab$kind() { return "label"; }
    @Override protected void lab$initNative(lab.droid.NView n) {
        super.lab$initNative(n);
        lab$pushStyle(); lab$pushText();
        if (mHint != null) n.setHint(mHint.toString(), mHintColor);
        n.setInputType(mInputType);
    }
    void lab$pushStyle() { if (lab$hasNative()) { lab.droid.NView n = nv(); n.setTextStyle(lab$currentColor(), mTextSizePx, lab$font(), lab$absGravity(), mMaxLines); if (n instanceof lab.droid.Node) ((lab.droid.Node) n).setLineExtra(lab$lineExtra()); } }
    /** gravity "start"/"end" as left/right: start is where the text's own direction begins (as Android's first-strong rule:
     *  Arabic or Hebrew text starts at the right even on a left-to-right screen), else the view's direction */
    private int lab$absGravity() {
        if ((mGravity & Gravity.RELATIVE_LAYOUT_DIRECTION) == 0) return mGravity;
        lab$paraRtl = lab$firstStrongRtl(mText != null && mText.length() > 0 ? mText : mHint);
        return Gravity.getAbsoluteGravity(mGravity, lab$paraRtl == 0 ? (isLayoutRtl() ? 1 : 0) : lab$paraRtl > 0 ? 1 : 0);
    }
    private int lab$paraRtl;
    /** 1: the first letter is from a right-to-left script (Hebrew, Arabic, Syriac, Thaana...), -1: another script, 0: no letter */
    static int lab$firstStrongRtl(CharSequence s) {
        if (s == null) return 0;
        for (int i = 0, n = Math.min(s.length(), 400); i < n; i++) {
            char c = s.charAt(i);
            if (c >= 0x0590 && c <= 0x08FF || c >= 0xFB1D && c <= 0xFDFF || c >= 0xFE70 && c <= 0xFEFF) return 1;
            if (Character.isLetter(c)) return -1;
        }
        return 0;
    }
    int lab$currentColor() { return mColors != null ? mColors.getColorForState(getDrawableState(), mTextColor) : mTextColor; }
    void lab$pushText() { if (lab$hasNative() && !lab$fromNative) nv().setText(lab$display()); }
    String lab$display() { String s = mText == null ? "" : mText.toString(); return mAllCaps ? s.toUpperCase() : s; }
    @Override protected void drawableStateChanged() { super.drawableStateChanged(); if (mColors != null) lab$pushStyle(); }

    // ---- text ----
    public void setText(CharSequence text) { setText(text, BufferType.NORMAL); }
    public void setText(CharSequence text, BufferType type) {
        if (text == null) text = "";
        for (InputFilter f : mFilters) { CharSequence out = f.filter(text, 0, text.length(), new SpannedString(""), 0, 0); if (out != null) text = out; }
        CharSequence old = mText;
        boolean same = old != null && old.toString().equals(text.toString());
        for (TextWatcher w : new ArrayList<TextWatcher>(mWatchers)) w.beforeTextChanged(old, 0, old.length(), text.length());
        mText = lab$wrap(lab$autoLink(text));
        if ((mGravity & Gravity.RELATIVE_LAYOUT_DIRECTION) != 0 && lab$firstStrongRtl(mText) != lab$paraRtl) lab$pushStyle();   // its direction changed
        lab$pushText();
        lab$wireTouch();
        for (TextWatcher w : new ArrayList<TextWatcher>(mWatchers)) w.onTextChanged(mText, 0, old.length(), mText.length());
        onTextChanged(mText, 0, old.length(), mText.length());
        if (!mWatchers.isEmpty() && mText instanceof Editable) for (TextWatcher w : new ArrayList<TextWatcher>(mWatchers)) w.afterTextChanged((Editable) mText);
        if (!same) requestLayout();
    }
    public final void setText(int resid) { setText(getContext().getResources().getText(resid)); }
    public final void setText(int resid, BufferType type) { setText(getContext().getResources().getText(resid), type); }
    public final void setText(char[] text, int start, int len) { setText(new String(text, start, len)); }
    public CharSequence getText() { return mText; }
    /** pasted or dropped content: an editable text view puts its text in place of the selection, as Android does */
    @Override public android.view.ContentInfo onReceiveContent(android.view.ContentInfo p) {
        if (p == null || p.getClip() == null || !(mText instanceof android.text.Editable)) return p;
        StringBuilder b = new StringBuilder();
        for (int i = 0; i < p.getClip().getItemCount(); i++) { CharSequence t = p.getClip().getItemAt(i).coerceToText(getContext()); if (t != null) b.append(i > 0 && b.length() > 0 ? "\n" : "").append(t); }
        if (b.length() == 0) return p;
        android.text.Editable e = (android.text.Editable) mText;
        int a = Math.max(0, Math.min(getSelectionStart(), getSelectionEnd())), z = Math.min(e.length(), Math.max(getSelectionStart(), getSelectionEnd()));
        e.replace(a, z, b);
        return null;
    }
    /** the text as Editable when it is (EditText, or setText with BufferType.EDITABLE), otherwise null as on Android */
    public android.text.Editable getEditableText() { return mText instanceof android.text.Editable ? (android.text.Editable) mText : null; }
    public android.text.TextDirectionHeuristic getTextDirectionHeuristic() { return getLayoutDirection() == LAYOUT_DIRECTION_RTL ? android.text.TextDirectionHeuristics.FIRSTSTRONG_RTL : android.text.TextDirectionHeuristics.FIRSTSTRONG_LTR; }
    public int length() { return mText.length(); }
    public final void append(CharSequence t) { setText(mText.toString() + t); }
    public void append(CharSequence t, int s, int e) { append(t.subSequence(s, e)); }
    public void setTextKeepState(CharSequence t) { setText(t); }
    /** the native text field changed (typing) */
    public void lab$nativeChanged(String s) {
        CharSequence old = mText;
        for (TextWatcher w : new ArrayList<TextWatcher>(mWatchers)) w.beforeTextChanged(old, 0, old.length(), s.length());
        lab$fromNative = true;
        try {
            if (mText instanceof SpannableStringBuilder) { ((SpannableStringBuilder) mText).lab$setSilently(s); } else mText = lab$wrap(s);
            for (TextWatcher w : new ArrayList<TextWatcher>(mWatchers)) w.onTextChanged(mText, 0, old.length(), s.length());
            onTextChanged(mText, 0, old.length(), s.length());
            if (mText instanceof Editable) for (TextWatcher w : new ArrayList<TextWatcher>(mWatchers)) w.afterTextChanged((Editable) mText);
        } finally { lab$fromNative = false; }
        // a field that can wrap may grow as it is typed into (Android re-lays it out); a one-line field never does
        if (mMaxLines != 1 && getLayoutParams() != null && getLayoutParams().height == ViewGroup.LayoutParams.WRAP_CONTENT) requestLayout();
    }
    public void addTextChangedListener(TextWatcher w) { mWatchers.add(w); }
    public void removeTextChangedListener(TextWatcher w) { mWatchers.remove(w); }
    public CharSequence getHint() { return mHint; }
    public void setHint(CharSequence h) { mHint = h; if (lab$hasNative()) nv().setHint(h == null ? "" : h.toString(), mHintColor); requestLayout(); }
    public final void setHint(int resid) { setHint(getContext().getResources().getText(resid)); }
    public final void setHintTextColor(int c) { mHintColor = c; setHint(mHint); }
    public final void setHintTextColor(ColorStateList c) { setHintTextColor(c.getDefaultColor()); }
    public void setError(CharSequence e) { mError = e; if (e != null) Droid.log("droid: setError " + e); }
    public void setError(CharSequence e, Drawable icon) { setError(e); }
    public CharSequence getError() { return mError; }
    public void setFilters(InputFilter[] f) { mFilters = f == null ? new InputFilter[0] : f; }
    public InputFilter[] getFilters() { return mFilters; }

    // ---- look ----
    public void setTextSize(float sp) { setTextSize(TypedValue.COMPLEX_UNIT_SP, sp); }
    public void setTextSize(int unit, float size) { float px = TypedValue.applyDimension(unit, size, getResources().getDisplayMetrics()); if (px == mTextSizePx) return; mTextSizePx = px; mPaint.setTextSize(mTextSizePx); lab$pushStyle(); requestLayout(); }
    public float getTextSize() { return mTextSizePx; }
    public void setTextColor(int color) { mTextColor = color; mColors = null; lab$pushStyle(); }
    public void setTextColor(ColorStateList colors) { if (colors == null) return; mColors = colors; mTextColor = colors.getDefaultColor(); lab$pushStyle(); }
    public final int getCurrentTextColor() { return lab$currentColor(); }
    public final ColorStateList getTextColors() { return mColors != null ? mColors : ColorStateList.valueOf(mTextColor); }
    public final ColorStateList getHintTextColors() { return ColorStateList.valueOf(mHintColor); }
    private ColorStateList mLinkColors;
    public final void setLinkTextColor(int c) { mLinkColors = ColorStateList.valueOf(c); invalidate(); }
    public final void setLinkTextColor(ColorStateList c) { mLinkColors = c; invalidate(); }
    /** as Android, never null for a view built from a theme: the theme's textColorLink, else its accent colour */
    public final ColorStateList getLinkTextColors() {
        if (mLinkColors == null) {
            String th = getContext() == null ? null : getContext().getTheme().lab$style;
            int c = lab.droid.Drawables.themeColor("?android:attr/textColorLink", th);
            if (c == 0) c = lab.droid.Drawables.themeColor("?attr/colorAccent", th);
            if (c == 0) c = lab.droid.Drawables.themeColor("?attr/colorPrimary", th);
            mLinkColors = ColorStateList.valueOf(c != 0 ? c : 0xFF1A73E8);
        }
        return mLinkColors;
    }
    private int lab$highlight = 0x6633B5E5;
    public void setHighlightColor(int c) { lab$highlight = c; }
    public int getHighlightColor() { return lab$highlight; }
    public void setTypeface(Typeface tf) { if (tf == mTypeface) return; mTypeface = tf; mPaint.setTypeface(tf); lab$pushStyle(); requestLayout(); }
    public void setTypeface(Typeface tf, int style) { setTypeface(style > 0 ? Typeface.create(tf, style) : tf != null ? tf : Typeface.DEFAULT); }
    /** the font every text call carries */
    private int lab$font() { return mTypeface == null ? 0 : mTypeface.lab$font(); }
    /** fontFamily (a name, @font/..., ?attr/...), textStyle and textFontWeight, folded into the typeface as Android does */
    private void lab$applyFont(String family, String style, Object weight) {
        Typeface tf = lab.droid.Fonts.typeface(family);
        int st = 0;
        if (style != null) { String l = style.toLowerCase(); if (l.contains("bold") || l.equals("1") || l.equals("3")) st |= Typeface.BOLD; if (l.contains("italic") || l.equals("2") || l.equals("3")) st |= Typeface.ITALIC; }
        int w = -1; if (weight != null) try { w = Integer.parseInt(weight.toString().trim()); } catch (NumberFormatException e) {}
        if (tf == null && st == 0 && w <= 0) return;
        Typeface base = tf != null ? tf : mTypeface;
        Typeface r = w > 0 ? Typeface.create(base, w, (st & Typeface.ITALIC) != 0) : st != 0 ? Typeface.create(base, st) : base;
        mTypeface = r; mPaint.setTypeface(r);
    }
    public Typeface getTypeface() { return mTypeface; }
    public void setGravity(int g) { mGravity = g; lab$pushStyle(); }
    public int getGravity() { return mGravity; }
    public void setMaxLines(int n) { mMaxLines = n; lab$pushStyle(); requestLayout(); }
    public int getMaxLines() { return mMaxLines; }
    public void setLines(int n) { setMaxLines(n); }
    private int mMinLines = -1, mMaxHeight = Integer.MAX_VALUE;
    public void setMinLines(int n) { if (n == mMinLines) return; mMinLines = n; requestLayout(); }
    public int getMinLines() { return mMinLines; }
    public void setSingleLine() { setSingleLine(true); }
    public void setSingleLine(boolean s) { mSingleLine = s; setMaxLines(s ? 1 : Integer.MAX_VALUE); }
    public void setMaxWidth(int w) { mMaxWidth = w; requestLayout(); }
    public void setMinWidth(int w) { setMinimumWidth(w); }
    public int getMinWidth() { return getMinimumWidth(); }
    public int getMaxWidth() { return mMaxWidth; }
    /** as Android: exactly this wide (and setHeight: exactly this tall), whatever the text */
    public void setWidth(int px) { mMaxWidth = px; setMinimumWidth(px); requestLayout(); }
    public void setHeight(int px) { mMaxHeight = px; setMinimumHeight(px); requestLayout(); }
    private int mMarquee = 3;
    public void setMarqueeRepeatLimit(int n) { mMarquee = n; }
    public int getMarqueeRepeatLimit() { return mMarquee; }
    public void setMaxHeight(int h) { if (h == mMaxHeight) return; mMaxHeight = h; requestLayout(); }
    public int getMaxHeight() { return mMaxHeight; }
    public int getMinHeight() { return getMinimumHeight(); }
    public void setMinHeight(int h) { setMinimumHeight(h); }
    private int mMinEms = -1, mMaxEms = -1;   // widths in ems, as Android: one em is one line's height
    public void setEms(int e) { mMinEms = mMaxEms = e; requestLayout(); }
    public void setMaxEms(int e) { mMaxEms = e; requestLayout(); }
    public void setMinEms(int e) { mMinEms = e; requestLayout(); }
    public int getMinEms() { return mMinEms; }
    public int getMaxEms() { return mMaxEms; }
    private float lab$em() { return mTextSizePx * lab.droid.Painter.LINE + Math.max(0, lab$lineExtra()); }
    private TextUtils.TruncateAt lab$ellipsize;
    /** kept and read back; the last line shown ends in an ellipsis whenever text is cut */
    public void setEllipsize(TextUtils.TruncateAt w) { lab$ellipsize = w; }
    public TextUtils.TruncateAt getEllipsize() { return lab$ellipsize; }
    public void setAllCaps(boolean c) { if (c == mAllCaps) return; mAllCaps = c; lab$pushText(); requestLayout(); }
    public boolean isAllCaps() { return mAllCaps; }
    private float mSpacingAdd, mSpacingMult = 1f;
    private static boolean lab$tightLogged;
    /** as Android: each line but the last is followed by (height x (mult - 1) + add) */
    public void setLineSpacing(float add, float mult) { if (add == mSpacingAdd && mult == mSpacingMult) return; mSpacingAdd = add; mSpacingMult = mult; mLineHeightPx = -1; lab$pushStyle(); requestLayout(); }
    public float getLineSpacingExtra() { return mSpacingAdd; }
    public float getLineSpacingMultiplier() { return mSpacingMult; }
    /** lab: the space after each line but the last, in px */
    float lab$lineExtra() {
        float base = mTextSizePx * lab.droid.Painter.LINE;
        float x = mLineHeightPx > 0 ? mLineHeightPx - base : base * (mSpacingMult - 1) + mSpacingAdd;
        // a step under half a line draws lines over each other (AntennaPod's long episode titles, Dec 30): no app means
        // that, so it's a value read wrong somewhere; plain lines instead, and the first one is logged with its source
        // shortcut: hides the misread value rather than fixing where it comes from; remove once the log names that place
        if (base + x < base * 0.5f) { if (!lab$tightLogged) { lab$tightLogged = true; Droid.log("droid: line height " + mLineHeightPx + " px, spacing +" + mSpacingAdd + " x" + mSpacingMult + " for " + mTextSizePx + " px text ignored (lines would overlap)\n" + android.util.Log.getStackTraceString(new Throwable())); } return 0; }
        return x;
    }
    /** lab: a height measured with plain lines, with the line spacing added between them */
    private float lab$spaced(float h) {
        float x = lab$lineExtra(); if (x == 0) return h;
        float base = mTextSizePx * lab.droid.Painter.LINE; int n = Math.max(1, Math.round(h / Math.max(1f, base)));
        return Math.max(1, h + (n - 1) * x);
    }
    public void setLetterSpacing(float s) { if (s == mPaint.getLetterSpacing()) return; mPaint.setLetterSpacing(s); requestLayout(); }
    public float getLetterSpacing() { return mPaint.getLetterSpacing(); }
    private android.graphics.drawable.Drawable lab$cursor;
    /** the caret is the iPhone's own, tinted to the text colour; this is the drawable apps read and tint */
    public android.graphics.drawable.Drawable getTextCursorDrawable() { if (lab$cursor == null) lab$cursor = new android.graphics.drawable.ColorDrawable(getCurrentTextColor()); return lab$cursor; }
    public void setTextCursorDrawable(android.graphics.drawable.Drawable d) { lab$cursor = d; }
    public void setTextCursorDrawable(int res) { lab$cursor = res == 0 ? null : getContext().getDrawable(res); }
    // the selection handles are the iPhone's own too; React Native tints these (selectionHandleColor: LessPass, SilverDict)
    private android.graphics.drawable.Drawable lab$handle, lab$handleL, lab$handleR;
    private android.graphics.drawable.Drawable lab$handleOf(android.graphics.drawable.Drawable d) { return d != null ? d : new android.graphics.drawable.ColorDrawable(getHighlightColor()); }
    public android.graphics.drawable.Drawable getTextSelectHandle() { return lab$handle = lab$handleOf(lab$handle); }
    public android.graphics.drawable.Drawable getTextSelectHandleLeft() { return lab$handleL = lab$handleOf(lab$handleL); }
    public android.graphics.drawable.Drawable getTextSelectHandleRight() { return lab$handleR = lab$handleOf(lab$handleR); }
    public void setTextSelectHandle(android.graphics.drawable.Drawable d) { lab$handle = d; }
    public void setTextSelectHandleLeft(android.graphics.drawable.Drawable d) { lab$handleL = d; }
    public void setTextSelectHandleRight(android.graphics.drawable.Drawable d) { lab$handleR = d; }
    public void setTextSelectHandle(int res) { lab$handle = res == 0 ? null : getContext().getDrawable(res); }
    public void setTextSelectHandleLeft(int res) { lab$handleL = res == 0 ? null : getContext().getDrawable(res); }
    public void setTextSelectHandleRight(int res) { lab$handleR = res == 0 ? null : getContext().getDrawable(res); }
    private float mScaleX = 1f;
    public void setTextScaleX(float s) { mScaleX = s; mPaint.setTextScaleX(s); }
    public float getTextScaleX() { return mScaleX; }
    public void setShadowLayer(float r, float dx, float dy, int c) {}
    private boolean mIncludePad = true;
    public void setIncludeFontPadding(boolean i) { mIncludePad = i; }
    public boolean getIncludeFontPadding() { return mIncludePad; }
    public void setTextIsSelectable(boolean s) {}
    private boolean mHScroll;
    public void setHorizontallyScrolling(boolean h) { mHScroll = h; }
    public boolean isHorizontallyScrollable() { return mHScroll; }
    public void setCursorVisible(boolean v) {}
    private MovementMethod lab$movement;
    public void setMovementMethod(MovementMethod m) { lab$movement = m; lab$wireTouch(); }
    public final MovementMethod getMovementMethod() { return lab$movement; }
    private android.text.Editable.Factory lab$editableFactory = android.text.Editable.Factory.getInstance();
    private android.text.Spannable.Factory lab$spannableFactory = android.text.Spannable.Factory.getInstance();
    public final void setEditableFactory(android.text.Editable.Factory f) { if (f != null) lab$editableFactory = f; }
    public final void setSpannableFactory(android.text.Spannable.Factory f) { if (f != null) lab$spannableFactory = f; }
    public void setKeyListener(KeyListener k) { if (k == null) setInputType(InputType.TYPE_NULL); }
    public KeyListener getKeyListener() { return null; }
    private TransformationMethod mTransformation;
    public final TransformationMethod getTransformationMethod() { return mTransformation; }
    public void setTransformationMethod(TransformationMethod m) { mTransformation = m; if (m instanceof PasswordTransformationMethod) setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD); else if (m == null && (mInputType & InputType.TYPE_TEXT_VARIATION_PASSWORD) != 0) setInputType(InputType.TYPE_CLASS_TEXT); }
    private int mAutoLink; private boolean mLinksClickable = true;
    public void setAutoLinkMask(int m) { mAutoLink = m; }
    public final int getAutoLinkMask() { return mAutoLink; }
    public final void setLinksClickable(boolean c) { mLinksClickable = c; }
    public final boolean getLinksClickable() { return mLinksClickable; }
    /** lab: autoLink text gets its links found as it is set, as Android does in setText */
    private CharSequence lab$autoLink(CharSequence text) {
        if (mAutoLink == 0 || text == null || text.length() == 0) return text;
        android.text.Spannable s = text instanceof android.text.Spannable ? (android.text.Spannable) text : new android.text.SpannableString(text);
        if (android.text.util.Linkify.addLinks(s, mAutoLink)) {
            if (mLinksClickable && !(lab$movement instanceof android.text.method.LinkMovementMethod)) setMovementMethod(android.text.method.LinkMovementMethod.getInstance());
            return s;
        }
        return text;
    }
    /** lab: a tap on a link reaches its span (Android's TextView hands touches to its movement method) */
    @Override protected boolean lab$wantsTouch() { return lab$movement instanceof android.text.method.BaseMovementMethod && mText instanceof android.text.Spanned && ((android.text.Spanned) mText).getSpans(0, mText.length(), android.text.style.ClickableSpan.class).length > 0; }
    @Override public boolean onTouchEvent(MotionEvent e) {
        boolean handled = super.onTouchEvent(e);
        if (lab$movement instanceof android.text.method.BaseMovementMethod && mText instanceof android.text.Spannable && isEnabled())
            handled |= ((android.text.method.BaseMovementMethod) lab$movement).onTouchEvent(this, (android.text.Spannable) mText, e);
        return handled;
    }
    public void setFreezesText(boolean f) {}
    private int mBreakStrategy, mHyphenation;
    public void setBreakStrategy(int s) { mBreakStrategy = s; }
    public int getBreakStrategy() { return mBreakStrategy; }
    private int lab$lbStyle, lab$lbWordStyle;
    public void setLineBreakStyle(int s) { lab$lbStyle = s; } public int getLineBreakStyle() { return lab$lbStyle; }
    public void setLineBreakWordStyle(int s) { lab$lbWordStyle = s; } public int getLineBreakWordStyle() { return lab$lbWordStyle; }
    public void setHyphenationFrequency(int f) { mHyphenation = f; }
    public int getHyphenationFrequency() { return mHyphenation; }
    /** the settings text is measured with, for text measured ahead (PrecomputedText) */
    public android.text.PrecomputedText.Params getTextMetricsParams() {
        return new android.text.PrecomputedText.Params.Builder(getPaint()).setBreakStrategy(getBreakStrategy()).setHyphenationFrequency(getHyphenationFrequency()).setTextDirection(getTextDirectionHeuristic()).build();
    }
    public void setTextMetricsParams(android.text.PrecomputedText.Params p) {
        if (p == null) return;
        setBreakStrategy(p.getBreakStrategy()); setHyphenationFrequency(p.getHyphenationFrequency());
    }
    public void setJustificationMode(int m) {}
    private java.util.Locale mLocale;
    public void setTextLocale(java.util.Locale l) { mLocale = l; }
    public java.util.Locale getTextLocale() { return mLocale != null ? mLocale : java.util.Locale.getDefault(); }
    public void setTextLocales(android.os.LocaleList l) { mLocale = l == null || l.size() == 0 ? null : l.get(0); }
    public android.os.LocaleList getTextLocales() { return new android.os.LocaleList(getTextLocale()); }
    private String mFontVariation;
    public boolean setFontVariationSettings(String s) { mFontVariation = s; return true; }
    public String getFontVariationSettings() { return mFontVariation; }
    private android.view.ActionMode.Callback mSelectionCallback, mInsertionCallback;
    public void setCustomSelectionActionModeCallback(android.view.ActionMode.Callback c) { mSelectionCallback = c; }
    public android.view.ActionMode.Callback getCustomSelectionActionModeCallback() { return mSelectionCallback; }
    public void setCustomInsertionActionModeCallback(android.view.ActionMode.Callback c) { mInsertionCallback = c; }
    public android.view.ActionMode.Callback getCustomInsertionActionModeCallback() { return mInsertionCallback; }
    private int mFirstBaselineTop = -1, mLastBaselineBottom = -1;
    public void setFirstBaselineToTopHeight(int h) { mFirstBaselineTop = h; }
    public int getFirstBaselineToTopHeight() { return mFirstBaselineTop >= 0 ? mFirstBaselineTop : getPaddingTop() + Math.round(mTextSizePx * lab.droid.Painter.ASCENT); }
    public void setLastBaselineToBottomHeight(int h) { mLastBaselineBottom = h; }
    public int getLastBaselineToBottomHeight() { return mLastBaselineBottom >= 0 ? mLastBaselineBottom : getPaddingBottom() + Math.round(mTextSizePx * (lab.droid.Painter.LINE - lab.droid.Painter.ASCENT)); }
    /** Android calls this after the text changes (after the watchers); subclasses override it */
    protected void onTextChanged(CharSequence text, int start, int lengthBefore, int lengthAfter) {}
    public void setElegantTextHeight(boolean e) {}
    private String lab$fontFeatures; public void setFontFeatureSettings(String s) { lab$fontFeatures = s; } public String getFontFeatureSettings() { return lab$fontFeatures; }
    public void setAutoSizeTextTypeWithDefaults(int t) {}
    public int getAutoSizeTextType() { return 0; }
    public int getAutoSizeStepGranularity() { return -1; }
    public int getAutoSizeMinTextSize() { return -1; }
    public int getAutoSizeMaxTextSize() { return -1; }
    public int[] getAutoSizeTextAvailableSizes() { return new int[0]; }
    public void setAutoSizeTextTypeUniformWithPresetSizes(int[] sizes, int unit) {}
    /** text is kept in a SpannableStringBuilder here whatever the factory would build */
    public void setAutoSizeTextTypeUniformWithConfiguration(int a, int b, int c, int u) {}
    public void setTextAppearance(int resId) { setTextAppearance(getContext(), resId); }
    public void setTextAppearance(Context c, int resId) {
        String[] n = Droid.res.name(resId); if (n == null) return;
        Map<String, Object> items = new LinkedHashMap<String, Object>(); Droid.res.styleItems(n[1], items, 0);
        Object v;
        if ((v = items.get("android:textSize")) != null) { mTextSizePx = Droid.res.dimen(v); mPaint.setTextSize(mTextSizePx); }
        // ?android:textColorPrimary is white in a dark toolbar's theme and dark elsewhere: resolve it in the context's theme
        if ((v = items.get("android:textColor")) != null) { Context tc = c != null ? c : getContext(); mTextColor = lab.droid.Drawables.themeColor(v.toString(), tc == null ? null : tc.getTheme().lab$style); }
        Object fam = items.get("android:fontFamily"); if (fam == null) fam = items.get("fontFamily");
        Object st = items.get("android:textStyle");
        lab$applyFont(fam == null ? null : fam.toString(), st == null ? null : st.toString(), items.get("android:textFontWeight"));
        lab$pushStyle(); requestLayout();
    }
    public int getPaintFlags() { return mPaintFlags; }
    public void setPaintFlags(int f) { mPaintFlags = f; }
    public TextPaint getPaint() { return mPaint; }
    public int getLineCount() { return Math.max(1, Math.round((getHeight() - getPaddingTop() - getPaddingBottom()) / Math.max(1f, getLineHeight()))); }
    private int mLineHeightPx = -1;
    public int getLineHeight() { return mLineHeightPx > 0 ? mLineHeightPx : mSpacingAdd == 0 && mSpacingMult == 1f ? Math.round(mTextSizePx * 1.2f) : Math.round(mTextSizePx * 1.2f * mSpacingMult + mSpacingAdd); }
    public void setLineHeight(int px) { if (px == mLineHeightPx) return; mLineHeightPx = px; if (px > 0 && px < mTextSizePx * 0.6f) Droid.log("droid: setLineHeight(" + px + ") for " + mTextSizePx + " px text\n" + android.util.Log.getStackTraceString(new Throwable())); lab$pushStyle(); requestLayout(); }
    public void setLineHeight(int unit, float size) { setLineHeight(Math.round(TypedValue.applyDimension(unit, size, getResources().getDisplayMetrics()))); }
    /** the text's layout from the last measure (line count and widths from the platform's own text measuring) */
    private android.text.Layout mLabLayout;

    // ---- text measuring, remembered: a long text is measured once per (text, size, width, lines), not on every pass ----
    private final String[] lab$mS = new String[6]; private final float[] lab$mSize = new float[6]; private final int[] lab$mFont = new int[6];
    private final int[] lab$mW = new int[6], lab$mLines = new int[6]; private final float[][] lab$mR = new float[6][]; private int lab$mNext;
    private float[] lab$measure(String text, float size, int font, int w, int lines) {
        for (int i = 0; i < 6; i++) {
            String k = lab$mS[i];
            if (k != null && lab$mW[i] == w && lab$mLines[i] == lines && lab$mSize[i] == size && lab$mFont[i] == font && (k == text || k.equals(text))) return lab$mR[i];
        }
        float[] r = Droid.be.measureText(text, size, font, w, lines);
        int i = lab$mNext; lab$mNext = i == 5 ? 0 : i + 1;
        lab$mS[i] = text; lab$mSize[i] = size; lab$mFont[i] = font; lab$mW[i] = w; lab$mLines[i] = lines; lab$mR[i] = r;
        return r;
    }
    private String lab$layoutS; private int lab$layoutW = -1; private float lab$layoutSize;
    // Android has a layout once the view is measured; some apps ask sooner (from a post or a text watcher), so make
    // one for the current width (or the unwrapped text) rather than hand back null
    public android.text.Layout getLayout() {
        // text or size changed since the last measure: Android remakes its layout at once, so do the same
        if (mLabLayout != null && (lab$layoutSize != mTextSizePx || (lab$layoutS != null && !lab$layoutS.equals(lab$display())))) { mLabLayout = null; lab$layoutS = null; }
        if (mLabLayout == null) {
            if (lab$layoutS != null) lab$makeLayout(lab$layoutS, lab$layoutW);
            else { int lw = getWidth() - getPaddingLeft() - getPaddingRight(); lab$makeLayout(lab$display(), lw > 0 ? lw : 100000); }
        }
        return mLabLayout;
    }
    /** the layout Android would have made for this width */
    private void lab$makeLayout(String s, int lw) {
        int bold = lab$font();
        lw = Math.max(1, lw);
        float[] full = lab$measure(s, mTextSizePx, bold, lw, mMaxLines);
        float[] one = lab$measure("X", mTextSizePx, bold, 100000, 1);
        int lineH = Math.max(1, (int) Math.ceil(one[1]));
        int lines = Math.max(1, Math.round(full[1] / lineH));
        lineH = Math.max(1, Math.round(lineH + lab$lineExtra()));
        float[] unwrapped = lines > 1 ? lab$measure(s, mTextSizePx, bold, 100000, 1) : full;
        float first = Math.min(lw, lines > 1 ? lw : full[0]);
        float rest = lines > 1 ? Math.min(lw, Math.max(0, unwrapped[0] - lw * (lines - 1))) : first;
        mLabLayout = new LabLayout(s, lw, lines, lineH, first, lines > 1 ? Math.max(rest, 1) : first);
        lab$layoutS = s; lab$layoutW = lw; lab$layoutSize = mTextSizePx;
    }
    private static final class LabLayout extends android.text.Layout {
        final CharSequence text; final int width, lines, lineH; final float[] lineW; final int[] starts;
        LabLayout(CharSequence text, int width, int lines, int lineH, float firstW, float restW) {
            this.text = text; this.width = width; this.lines = Math.max(1, lines); this.lineH = Math.max(1, lineH);
            lineW = new float[this.lines]; starts = new int[this.lines + 1];
            int n = text.length();
            for (int i = 0; i < this.lines; i++) { lineW[i] = i == 0 ? firstW : restW; starts[i] = (int) ((long) n * i / this.lines); }
            starts[this.lines] = n;
        }
        public int getLineCount() { return lines; }
        public int getLineTop(int line) { return Math.max(0, Math.min(line, lines)) * lineH; }
        public int getLineStart(int line) { return starts[Math.max(0, Math.min(line, lines))]; }
        public int getLineEnd(int line) { return starts[Math.max(0, Math.min(line + 1, lines))]; }
        public int getEllipsisCount(int line) { return 0; }
        public int getWidth() { return width; }
        public float getLineWidth(int line) { return line >= 0 && line < lines ? lineW[line] : 0; }
        public float getLineMax(int line) { return getLineWidth(line); }
        public float getLineLeft(int line) { return 0; }
        public float getLineRight(int line) { return getLineWidth(line); }
        public int getLineForOffset(int o) { for (int i = lines - 1; i >= 0; i--) if (o >= starts[i]) return i; return 0; }
        public int getLineForVertical(int v) { return Math.max(0, Math.min(lines - 1, v / lineH)); }
        public int getLineDescent(int line) { return lineH / 5; }
        public int getLineAscent(int line) { return -(lineH - lineH / 5); }
        public float getPrimaryHorizontal(int o) { int l = getLineForOffset(o); int a = getLineStart(l), b = getLineEnd(l); return b > a ? getLineWidth(l) * (o - a) / (b - a) : 0; }
        public int getOffsetForHorizontal(int line, float h) { int a = getLineStart(line), b = getLineEnd(line); float w = getLineWidth(line); return w <= 0 ? a : a + Math.round((b - a) * Math.max(0, Math.min(1, h / w))); }
        public int getEllipsizedWidth() { return width; }
        public CharSequence getText() { return text; }
        public TextPaint getPaint() { return null; }
    }
    public int getBaseline() { return getPaddingTop() + Math.round(mTextSizePx); }
    public void setCompoundDrawablesWithIntrinsicBounds(Drawable l, Drawable t, Drawable r, Drawable b) { mCompound = new Drawable[]{l, t, r, b}; lab$pushCompound(); requestLayout(); }
    public void setCompoundDrawablesWithIntrinsicBounds(int l, int t, int r, int b) { setCompoundDrawablesWithIntrinsicBounds(lab$drawable(l), lab$drawable(t), lab$drawable(r), lab$drawable(b)); }
    private Drawable lab$drawable(int id) { if (id == 0) return null; try { return getContext().getResources().getDrawable(id); } catch (RuntimeException e) { return null; } }
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable s, Drawable t, Drawable e, Drawable b) { setCompoundDrawablesWithIntrinsicBounds(s, t, e, b); }
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(int s, int t, int e, int b) { setCompoundDrawablesWithIntrinsicBounds(s, t, e, b); }

    // ---- compound drawables: small native images laid over the label at the edges Android puts them ----
    private lab.droid.NView[] lab$compoundViews = new lab.droid.NView[4];
    @Override protected void onLayout(boolean changed, int l, int t, int r, int b) { super.onLayout(changed, l, t, r, b); lab$pushCompound(); }
    /** compound drawables with no image form (a shape, a built-in icon, an app's own Drawable): drawn over the label */
    private boolean[] lab$compoundDrawn = new boolean[4];
    private int[][] lab$compoundAt = new int[4][];
    void lab$pushCompound() {
        if (!lab$hasNative()) return;
        int w = getWidth(), h = getHeight();
        boolean anyDrawn = false;
        for (int i = 0; i < 4; i++) {
            Drawable d = mCompound[i];
            lab.droid.Bg bg = d == null ? null : lab.droid.Drawables.toBg(d);
            boolean draw = d != null && (bg == null || bg.image == null && ((bg.color >>> 24) != 0 || bg.strokeWidth > 0) || d instanceof android.graphics.drawable.LayerDrawable && ((android.graphics.drawable.LayerDrawable) d).lab$needsDraw());
            lab$compoundDrawn[i] = draw; anyDrawn |= draw;
            if (bg == null || bg.image == null || draw) { if (lab$compoundViews[i] != null) { nv().remove(lab$compoundViews[i]); lab$compoundViews[i] = null; } if (!draw) continue; }
            android.graphics.Rect bd = d.getBounds();
            int dw = bd.width() > 0 ? bd.width() : Math.max(0, d.getIntrinsicWidth()), dh = bd.height() > 0 ? bd.height() : Math.max(0, d.getIntrinsicHeight());
            int pl = getPaddingLeft(), pr = getPaddingRight(), pt = getPaddingTop(), pb = getPaddingBottom();
            int x, y;
            if (i == 0) { x = pl; y = pt + (h - pt - pb - dh) / 2; }
            else if (i == 2) { x = w - pr - dw; y = pt + (h - pt - pb - dh) / 2; }
            else if (i == 1) { x = pl + (w - pl - pr - dw) / 2; y = pt; }
            else { x = pl + (w - pl - pr - dw) / 2; y = h - pb - dh; }
            if (draw) { lab$compoundAt[i] = new int[] { x, y, dw, dh }; continue; }
            if (lab$compoundViews[i] == null) { lab$compoundViews[i] = Droid.be.create("image", null); nv().add(lab$compoundViews[i]); }
            lab$compoundViews[i].setImage(bg.image, 3 /* FIT_CENTER */, bg.tint);
            lab$compoundViews[i].setFrame(x, y, dw, dh);
        }
        if (anyDrawn || lab$anyCompoundDrawn) { lab$anyCompoundDrawn = anyDrawn; nv().setOwnerDraws(anyDrawn); nv().invalidate(); }
    }
    private boolean lab$anyCompoundDrawn;
    /** the label draws its own text; only the compound drawables that have no image form are painted here (an app's onDraw is not run for labels) */
    @Override public void lab$drawNative(lab.droid.NCanvas nc) {
        if (!lab$anyCompoundDrawn) return;
        android.graphics.Canvas c = new android.graphics.Canvas(nc, getWidth(), getHeight());
        for (int i = 0; i < 4; i++) {
            final Drawable d = mCompound[i]; int[] at = lab$compoundAt[i];
            if (!lab$compoundDrawn[i] || d == null || at == null) continue;
            d.setBounds(at[0], at[1], at[0] + at[2], at[1] + at[3]);
            try { d.draw(c); } catch (RuntimeException e) { Droid.missing("compound drawable draw " + d.getClass().getName() + " (" + e + ")"); }
        }
    }
    public void setCompoundDrawables(Drawable l, Drawable t, Drawable r, Drawable b) { setCompoundDrawablesWithIntrinsicBounds(l, t, r, b); }
    public void setCompoundDrawablesRelative(Drawable s, Drawable t, Drawable e, Drawable b) { setCompoundDrawablesWithIntrinsicBounds(s, t, e, b); }
    public Drawable[] getCompoundDrawables() { return mCompound; }
    public Drawable[] getCompoundDrawablesRelative() { return mCompound; }
    public void setCompoundDrawablePadding(int p) { if (p == mCompoundPadding) return; mCompoundPadding = p; requestLayout(); }
    public int getCompoundDrawablePadding() { return mCompoundPadding; }
    private ColorStateList mCompoundTint; private android.graphics.PorterDuff.Mode mCompoundTintMode;
    public void setCompoundDrawableTintList(ColorStateList t) { mCompoundTint = t; for (Drawable d : mCompound) if (d != null) { d = d.mutate(); d.setTintList(t); } invalidate(); }
    public ColorStateList getCompoundDrawableTintList() { return mCompoundTint; }
    public void setCompoundDrawableTintMode(android.graphics.PorterDuff.Mode m) { mCompoundTintMode = m; for (Drawable d : mCompound) if (d != null) d.setTintMode(m); }
    public android.graphics.PorterDuff.Mode getCompoundDrawableTintMode() { return mCompoundTintMode; }
    private int lab$cw(int i) { Drawable d = mCompound[i]; if (d == null) return 0; int w = d.getBounds().width(); return w > 0 ? w : Math.max(0, d.getIntrinsicWidth()); }
    private int lab$ch(int i) { Drawable d = mCompound[i]; if (d == null) return 0; int h = d.getBounds().height(); return h > 0 ? h : Math.max(0, d.getIntrinsicHeight()); }
    public int getCompoundPaddingLeft() { int w = lab$cw(0); return getPaddingLeft() + (w > 0 ? w + mCompoundPadding : 0); }
    public int getCompoundPaddingRight() { int w = lab$cw(2); return getPaddingRight() + (w > 0 ? w + mCompoundPadding : 0); }
    public int getCompoundPaddingTop() { int h = lab$ch(1); return getPaddingTop() + (h > 0 ? h + mCompoundPadding : 0); }
    public int getCompoundPaddingBottom() { int h = lab$ch(3); return getPaddingBottom() + (h > 0 ? h + mCompoundPadding : 0); }
    public int getTotalPaddingLeft() { return getCompoundPaddingLeft(); }
    public int getTotalPaddingTop() { return getCompoundPaddingTop(); }
    public int getTotalPaddingRight() { return getCompoundPaddingRight(); }
    public int getTotalPaddingBottom() { return getCompoundPaddingBottom(); }
    public int getTotalPaddingStart() { return getTotalPaddingLeft(); }
    public int getTotalPaddingEnd() { return getTotalPaddingRight(); }
    public int getCompoundPaddingStart() { return getCompoundPaddingLeft(); }
    public int getCompoundPaddingEnd() { return getCompoundPaddingRight(); }
    /** the character offset nearest a point in the view (Android's own: line from y, then offset from x) */
    public int getOffsetForPosition(float x, float y) {
        android.text.Layout l = getLayout(); if (l == null) return -1;
        int line = l.getLineForVertical((int) (Math.max(0, y - getTotalPaddingTop()) + getScrollY()));
        return l.getOffsetForHorizontal(line, Math.max(0, x - getTotalPaddingLeft()) + getScrollX());
    }
    public int getLineBounds(int line, android.graphics.Rect bounds) {
        android.text.Layout l = getLayout(); int top = getTotalPaddingTop(), lh = getLineHeight();
        int t = l != null ? l.getLineTop(line) : line * lh, b = l != null ? l.getLineBottom(line) : t + lh;
        if (bounds != null) bounds.set(getTotalPaddingLeft(), top + t, getWidth() - getTotalPaddingRight(), top + b);
        return top + t + Math.round(mTextSizePx * lab.droid.Painter.ASCENT);
    }

    // ---- input ----
    public void setInputType(int t) { mInputType = t; if (lab$hasNative()) nv().setInputType(t); if ((t & InputType.TYPE_TEXT_FLAG_MULTI_LINE) == 0 && (t & InputType.TYPE_MASK_CLASS) != 0 && this instanceof EditText && mMaxLines == Integer.MAX_VALUE) {} }
    public int getInputType() { return mInputType; }
    public void setRawInputType(int t) { setInputType(t); }
    public void setImeOptions(int o) { mImeOptions = o; }
    public int getImeOptions() { return mImeOptions; }
    public void setImeActionLabel(CharSequence l, int id) {}
    public void setOnEditorActionListener(OnEditorActionListener l) { mEditorAction = l; }
    /** the keyboard's return key */
    public void lab$editorAction() {
        final int action = (mImeOptions & 0xff) != 0 ? (mImeOptions & 0xff) : android.view.inputmethod.EditorInfo.IME_ACTION_DONE;
        lab$editorAction(action, null);
    }
    /** the keyboard's return key: the app's editor-action listener first; a field with only a key listener
     *  (the older way to catch Enter) gets an Enter press and release, as a keyboard that sends keys would give it */
    public void lab$editorAction(final int action, final android.view.KeyEvent key) {
        final TextView self = this;
        Droid.guard("onEditorAction", new Runnable() { public void run() {
            boolean done = mEditorAction != null && mEditorAction.onEditorAction(self, action, key);
            if (!done && key == null && lab$hasKeyListener()) {
                long now = android.os.SystemClock.uptimeMillis();
                android.view.KeyEvent d = new android.view.KeyEvent(now, now, android.view.KeyEvent.ACTION_DOWN, android.view.KeyEvent.KEYCODE_ENTER, 0, 0, -1, 0, android.view.KeyEvent.FLAG_SOFT_KEYBOARD | android.view.KeyEvent.FLAG_EDITOR_ACTION);
                boolean a = lab$keyListener(d), b = lab$keyListener(android.view.KeyEvent.changeAction(d, android.view.KeyEvent.ACTION_UP));
                done = a || b;
            }
            if (!done && key == null) Droid.be.hideKeyboard();
        } });
    }
    public void onEditorAction(int code) { lab$editorAction(); }
    public boolean isInputMethodTarget() { return false; }
    public int getSelectionStart() { int s = android.text.Selection.getSelectionStart(mText); return s < 0 ? mText.length() : s; }
    public int getSelectionEnd() { int s = android.text.Selection.getSelectionEnd(mText); return s < 0 ? mText.length() : s; }
    public boolean hasSelection() { return getSelectionStart() != getSelectionEnd(); }
    public boolean didTouchFocusSelect() { return false; }
    public void setSelectAllOnFocus(boolean s) {}
    public void setShowSoftInputOnFocus(boolean s) {}
    public void beginBatchEdit() {}
    public void endBatchEdit() {}

    // ---- measure ----
    @Override protected void onMeasure(int widthSpec, int heightSpec) {
        int wMode = MeasureSpec.getMode(widthSpec), hMode = MeasureSpec.getMode(heightSpec);
        int padH = getPaddingLeft() + getPaddingRight(), padV = getPaddingTop() + getPaddingBottom();
        int avail = wMode == MeasureSpec.UNSPECIFIED ? 100000 : Math.max(0, MeasureSpec.getSize(widthSpec) - padH);
        avail = Math.min(avail, mMaxWidth == Integer.MAX_VALUE ? avail : mMaxWidth - padH);
        if (mMaxEms > 0) avail = Math.min(avail, (int) Math.ceil(mMaxEms * lab$em()));
        String s = lab$display();
        if (s.length() == 0 && mHint != null) s = mHint.toString();
        if (s.length() == 0) s = " ";
        float[] m = lab$measure(s, mTextSizePx, lab$font(), avail, mMaxLines);
        int w = (int) Math.ceil(m[0]) + padH, h = (int) Math.ceil(lab$spaced(m[1])) + padV;
        {
            // compound drawables sit beside / above the text, as Android adds them to the size
            int[] cw = new int[4], ch = new int[4];
            for (int i = 0; i < 4; i++) { Drawable d = mCompound[i]; if (d == null) continue; android.graphics.Rect b = d.getBounds(); cw[i] = b.width() > 0 ? b.width() : Math.max(0, d.getIntrinsicWidth()); ch[i] = b.height() > 0 ? b.height() : Math.max(0, d.getIntrinsicHeight()); }
            boolean noText = lab$display().length() == 0;
            int side = cw[0] + cw[2] + (cw[0] > 0 && !noText ? mCompoundPadding : 0) + (cw[2] > 0 && !noText ? mCompoundPadding : 0);
            int vert = ch[1] + ch[3] + (ch[1] > 0 ? mCompoundPadding : 0) + (ch[3] > 0 ? mCompoundPadding : 0);
            if (noText && (cw[0] > 0 || cw[2] > 0)) w = padH + Math.max(side, Math.max(cw[1], cw[3]));
            else w += side;
            if (cw[1] > 0 || cw[3] > 0) w = Math.max(w, padH + Math.max(cw[1], cw[3]));
            h = Math.max(h + vert, padV + Math.max(ch[0], ch[2]));
        }
        if (mMinEms > 0) w = Math.max(w, (int) Math.ceil(mMinEms * lab$em()) + padH);
        if (mMaxEms > 0) w = Math.min(w, (int) Math.ceil(mMaxEms * lab$em()) + padH);
        if (wMode == MeasureSpec.EXACTLY) w = MeasureSpec.getSize(widthSpec);
        else { w = Math.max(w, getSuggestedMinimumWidth()); if (wMode == MeasureSpec.AT_MOST) w = Math.min(w, MeasureSpec.getSize(widthSpec)); }
        if (wMode != MeasureSpec.EXACTLY || true) {
            // text wraps inside the final width: measure height again for the real width
            if (wMode == MeasureSpec.EXACTLY || w - padH < m[0]) { float[] m2 = lab$measure(s, mTextSizePx, lab$font(), Math.max(1, w - padH), mMaxLines); h = (int) Math.ceil(lab$spaced(m2[1])) + padV; }
        }
        { int lw = Math.max(1, w - padH); if (mLabLayout == null || lw != lab$layoutW || lab$layoutSize != mTextSizePx || !s.equals(lab$layoutS)) { mLabLayout = null; lab$layoutS = s; lab$layoutW = lw; } }
        if (mMinLines > 1 && mMaxLines != 1) { float base = mTextSizePx * lab.droid.Painter.LINE; h = Math.max(h, (int) Math.ceil(mMinLines * base + (mMinLines - 1) * lab$lineExtra()) + padV); }
        if (h > mMaxHeight) h = mMaxHeight;
        if (hMode == MeasureSpec.EXACTLY) h = MeasureSpec.getSize(heightSpec);
        else { h = Math.max(h, getSuggestedMinimumHeight()); if (hMode == MeasureSpec.AT_MOST) h = Math.min(h, MeasureSpec.getSize(heightSpec)); }
        setMeasuredDimension(w, h);
    }
}
