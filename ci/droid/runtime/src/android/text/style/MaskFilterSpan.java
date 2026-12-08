package android.text.style;

import android.text.TextPaint;

public class MaskFilterSpan extends CharacterStyle implements UpdateAppearance {
    private final android.graphics.MaskFilter filter;
    public MaskFilterSpan(android.graphics.MaskFilter f) { filter = f; }
    public android.graphics.MaskFilter getMaskFilter() { return filter; }
    public void updateDrawState(TextPaint ds) { ds.setMaskFilter(filter); }
}
