package android.text.style;

import android.text.TextPaint;

/** A span that changes how characters look. TextView keeps spans; the iPhone draws them as far as Painter supports. */
public abstract class CharacterStyle {
    public abstract void updateDrawState(TextPaint tp);
    public static CharacterStyle wrap(CharacterStyle cs) {
        if (cs instanceof MetricAffectingSpan) return new MetricAffectingSpan.Passthrough((MetricAffectingSpan) cs);
        return new Passthrough(cs);
    }
    public CharacterStyle getUnderlying() { return this; }
    private static class Passthrough extends CharacterStyle {
        private final CharacterStyle style;
        Passthrough(CharacterStyle cs) { style = cs; }
        public void updateDrawState(TextPaint tp) { style.updateDrawState(tp); }
        public CharacterStyle getUnderlying() { return style.getUnderlying(); }
    }
}
