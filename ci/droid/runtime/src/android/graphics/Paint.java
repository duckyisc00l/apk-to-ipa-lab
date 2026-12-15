package android.graphics;

/** Paint: colour, stroke, text size and style. Measuring text uses the backend's real font metrics. */
public class Paint {
    public static final int ANTI_ALIAS_FLAG = 1, FILTER_BITMAP_FLAG = 2, DITHER_FLAG = 4, UNDERLINE_TEXT_FLAG = 8, STRIKE_THRU_TEXT_FLAG = 16,
            FAKE_BOLD_TEXT_FLAG = 32, LINEAR_TEXT_FLAG = 64, SUBPIXEL_TEXT_FLAG = 128, EMBEDDED_BITMAP_TEXT_FLAG = 1024;
    public enum Style { FILL, STROKE, FILL_AND_STROKE }
    public enum Cap { BUTT, ROUND, SQUARE }
    public enum Join { MITER, ROUND, BEVEL }
    public enum Align { LEFT, CENTER, RIGHT }
    public static class FontMetrics { public float top, ascent, descent, bottom, leading; }
    public static class FontMetricsInt { public int top, ascent, descent, bottom, leading; }

    int mColor = 0xFF000000, mFlags;
    float mStrokeWidth, mTextSize = 12, mTextScaleX = 1, mLetterSpacing, mStrokeMiter = 4;
    Style mStyle = Style.FILL;
    Cap mCap = Cap.BUTT;
    Join mJoin = Join.MITER;
    Align mAlign = Align.LEFT;
    Typeface mTypeface;
    Shader mShader;
    ColorFilter mColorFilter;
    Xfermode mXfermode;
    PathEffect mPathEffect;
    MaskFilter mMaskFilter;

    public Paint() {}
    public Paint(int flags) { mFlags = flags; }
    public Paint(Paint p) { set(p); }
    public void set(Paint p) { mColor = p.mColor; mFlags = p.mFlags; mStrokeWidth = p.mStrokeWidth; mTextSize = p.mTextSize; mStyle = p.mStyle; mCap = p.mCap; mJoin = p.mJoin; mAlign = p.mAlign; mTypeface = p.mTypeface; mShader = p.mShader; mColorFilter = p.mColorFilter; mTextScaleX = p.mTextScaleX; mLetterSpacing = p.mLetterSpacing; mTextSkewX = p.mTextSkewX; mFeatures = p.mFeatures; mVariations = p.mVariations; mBlendMode = p.mBlendMode; mXfermode = p.mXfermode; mTextLocale = p.mTextLocale; mTextLocales = p.mTextLocales; }
    public void reset() { set(new Paint()); }
    public int getFlags() { return mFlags; }
    public void setFlags(int f) { mFlags = f; }
    public final boolean isAntiAlias() { return (mFlags & ANTI_ALIAS_FLAG) != 0; }
    public void setAntiAlias(boolean a) { mFlags = a ? mFlags | ANTI_ALIAS_FLAG : mFlags & ~ANTI_ALIAS_FLAG; }
    public final boolean isDither() { return false; }
    public void setDither(boolean d) {}
    public final boolean isFilterBitmap() { return true; }
    public void setFilterBitmap(boolean f) {}
    public final boolean isFakeBoldText() { return (mFlags & FAKE_BOLD_TEXT_FLAG) != 0; }
    public void setFakeBoldText(boolean b) { mFlags = b ? mFlags | FAKE_BOLD_TEXT_FLAG : mFlags & ~FAKE_BOLD_TEXT_FLAG; }
    public void setUnderlineText(boolean u) {}
    public void setStrikeThruText(boolean s) {}
    public void setLinearText(boolean l) {}
    public void setSubpixelText(boolean s) {}
    public int getColor() { return mColor; }
    public void setColor(int c) { mColor = c; }
    public long getColorLong() { return Color.pack(mColor); }
    public void setColor(long c) { mColor = Color.toArgb(c); }
    public void setARGB(int a, int r, int g, int b) { mColor = Color.argb(a, r, g, b); }
    public int getAlpha() { return mColor >>> 24; }
    public void setAlpha(int a) { mColor = (mColor & 0xFFFFFF) | (Math.max(0, Math.min(255, a)) << 24); }
    public Style getStyle() { return mStyle; }
    public void setStyle(Style s) { mStyle = s; }
    public float getStrokeWidth() { return mStrokeWidth; }
    public void setStrokeWidth(float w) { mStrokeWidth = w; }
    public float getStrokeMiter() { return mStrokeMiter; }
    public void setStrokeMiter(float m) { mStrokeMiter = m; }
    public Cap getStrokeCap() { return mCap; }
    public void setStrokeCap(Cap c) { mCap = c; }
    public Join getStrokeJoin() { return mJoin; }
    public void setStrokeJoin(Join j) { mJoin = j; }
    public Shader getShader() { return mShader; }
    public Shader setShader(Shader s) { mShader = s; return s; }
    public ColorFilter getColorFilter() { return mColorFilter; }
    public ColorFilter setColorFilter(ColorFilter f) { mColorFilter = f; return f; }
    public Xfermode getXfermode() { return mXfermode; }
    public Xfermode setXfermode(Xfermode x) { mXfermode = x; return x; }
    public PathEffect getPathEffect() { return mPathEffect; }
    public PathEffect setPathEffect(PathEffect e) { mPathEffect = e; return e; }
    public MaskFilter getMaskFilter() { return mMaskFilter; }
    public MaskFilter setMaskFilter(MaskFilter m) { mMaskFilter = m; return m; }
    public void setShadowLayer(float r, float dx, float dy, int c) {}
    public void clearShadowLayer() {}
    BlendMode mBlendMode;
    public void setBlendMode(BlendMode m) { mBlendMode = m; }
    public BlendMode getBlendMode() { return mBlendMode; }
    /** drawing with this paint erases (BlendMode.CLEAR or a PorterDuff CLEAR xfermode) */
    boolean lab$clears() { return mBlendMode == BlendMode.CLEAR || (mXfermode instanceof PorterDuffXfermode && ((PorterDuffXfermode) mXfermode).lab$mode == PorterDuff.Mode.CLEAR); }
    /** the colour a tinting filter paints a bitmap's drawing in, or 0 when it doesn't tint */
    public int lab$tint() {
        if (!(mColorFilter instanceof PorterDuffColorFilter)) return 0;
        PorterDuffColorFilter f = (PorterDuffColorFilter) mColorFilter; PorterDuff.Mode m = f.lab$mode();
        return m == PorterDuff.Mode.SRC_IN || m == PorterDuff.Mode.SRC_ATOP || m == PorterDuff.Mode.SRC ? (f.lab$color() == 0 ? 0x00FFFFFF : f.lab$color()) : 0;
    }
    public Typeface getTypeface() { return mTypeface; }
    public Typeface setTypeface(Typeface t) { mTypeface = t; return t; }
    public Align getTextAlign() { return mAlign; }
    public void setTextAlign(Align a) { mAlign = a; }
    public float getTextSize() { return mTextSize; }
    public void setTextSize(float s) { if (s > 0) mTextSize = s; }
    public float getTextScaleX() { return mTextScaleX; }
    public void setTextScaleX(float s) { mTextScaleX = s; }
    float mTextSkewX;
    String mFeatures, mVariations;
    private static final java.util.regex.Pattern WGHT = java.util.regex.Pattern.compile("[\'\"]wght[\'\"]\\s+(-?[0-9.]+)");
    public String getFontFeatureSettings() { return mFeatures; }
    public void setFontFeatureSettings(String s) { mFeatures = s == null || s.length() == 0 ? null : s; }
    public String getFontVariationSettings() { return mVariations; }
    /** A "wght" axis picks the nearest real weight of the typeface (iPhone draws the app's fonts as fixed faces); other axes are kept but not drawn. */
    public boolean setFontVariationSettings(String s) {
        mVariations = s == null || s.length() == 0 ? null : s;
        if (mVariations == null) return true;
        java.util.regex.Matcher m = WGHT.matcher(mVariations);
        if (m.find()) {
            int w = Math.max(1, Math.min(1000, Math.round(Float.parseFloat(m.group(1)))));
            Typeface t = mTypeface == null ? Typeface.DEFAULT : mTypeface;
            mTypeface = Typeface.create(t, w, t.isItalic());
        }
        return true;
    }
    public float getTextSkewX() { return mTextSkewX; }
    public void setTextSkewX(float s) { mTextSkewX = s; }
    public float getLetterSpacing() { return mLetterSpacing; }
    public void setLetterSpacing(float s) { mLetterSpacing = s; }
    /** the locale text is shaped for; null means the device's own (Android never returns null here) */
    private java.util.Locale mTextLocale; private android.os.LocaleList mTextLocales;
    public java.util.Locale getTextLocale() { return mTextLocale != null ? mTextLocale : java.util.Locale.getDefault(); }
    public void setTextLocale(java.util.Locale l) { if (l == null) throw new IllegalArgumentException("locale cannot be null"); mTextLocale = l; mTextLocales = null; }
    public android.os.LocaleList getTextLocales() { if (mTextLocales == null) mTextLocales = new android.os.LocaleList(getTextLocale()); return mTextLocales; }
    public void setTextLocales(android.os.LocaleList l) { if (l == null || l.isEmpty()) throw new IllegalArgumentException("locales cannot be null or empty"); mTextLocales = l; mTextLocale = l.get(0); }
    public void setElegantTextHeight(boolean e) {}
    public void setHinting(int m) {}
    /** the font every text call carries: the typeface's face, plus fake bold and the skew StyleSpan uses for fake italic */
    public int lab$font() { return (mTypeface == null ? 0 : mTypeface.lab$font()) | ((mFlags & FAKE_BOLD_TEXT_FLAG) != 0 ? lab.droid.Fonts.BOLD : 0) | (mTextSkewX < 0 ? lab.droid.Fonts.ITALIC : 0); }
    public float measureText(String text) { return text == null || text.isEmpty() ? 0 : lab.droid.Droid.be.measureText(text, mTextSize, lab$font(), 1000000, 1)[0]; }
    public float measureText(String text, int start, int end) { return measureText(text.substring(start, end)); }
    public float measureText(CharSequence text, int start, int end) { return measureText(text.subSequence(start, end).toString()); }
    public float measureText(char[] text, int index, int count) { return measureText(new String(text, index, count)); }
    public int breakText(String text, boolean forward, float maxWidth, float[] measured) {
        int n = 0; float w = 0;
        while (n < text.length()) { float nw = measureText(forward ? text.substring(0, n + 1) : text.substring(text.length() - n - 1)); if (nw > maxWidth) break; w = nw; n++; }
        if (measured != null && measured.length > 0) measured[0] = w; return n;
    }
    public int breakText(CharSequence text, int start, int end, boolean forward, float maxWidth, float[] measured) { return breakText(text.subSequence(start, end).toString(), forward, maxWidth, measured); }
    public int breakText(char[] text, int index, int count, float maxWidth, float[] measured) { return breakText(new String(text, index, count), true, maxWidth, measured); }
    public void getTextBounds(String text, int start, int end, Rect bounds) { float w = measureText(text.substring(start, end)); bounds.set(0, Math.round(-mTextSize * 0.74f), Math.round(w), Math.round(mTextSize * 0.21f)); }
    public void getTextBounds(CharSequence text, int start, int end, Rect bounds) { getTextBounds(text.toString(), start, end, bounds); }
    public void getTextBounds(char[] text, int index, int count, Rect bounds) { getTextBounds(new String(text, index, count), 0, count, bounds); }
    public int getTextWidths(String text, float[] widths) { for (int i = 0; i < text.length(); i++) widths[i] = measureText(text.substring(i, i + 1)); return text.length(); }
    public int getTextWidths(String text, int start, int end, float[] widths) { return getTextWidths(text.substring(start, end), widths); }
    public float ascent() { return -mTextSize * 0.928f; }
    public float descent() { return mTextSize * 0.244f; }
    public FontMetrics getFontMetrics() { FontMetrics m = new FontMetrics(); getFontMetrics(m); return m; }
    public float getFontMetrics(FontMetrics m) { if (m != null) { m.ascent = ascent(); m.descent = descent(); m.top = -mTextSize * 1.056f; m.bottom = mTextSize * 0.271f; m.leading = 0; } return descent() - ascent(); }
    public FontMetricsInt getFontMetricsInt() { FontMetricsInt m = new FontMetricsInt(); getFontMetricsInt(m); return m; }
    public int getFontMetricsInt(FontMetricsInt m) { if (m != null) { m.ascent = Math.round(ascent()); m.descent = Math.round(descent()); m.top = Math.round(-mTextSize * 1.056f); m.bottom = Math.round(mTextSize * 0.271f); } return Math.round(descent() - ascent()); }
    public float getFontSpacing() { return descent() - ascent(); }
    public void getTextPath(String text, int start, int end, float x, float y, Path path) {}
    public boolean hasGlyph(String s) { return true; }
    public float getRunAdvance(CharSequence text, int start, int end, int cs, int ce, boolean rtl, int offset) { return measureText(text.subSequence(start, offset).toString()); }
}
