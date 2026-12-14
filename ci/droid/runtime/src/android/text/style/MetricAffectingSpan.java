package android.text.style;

import android.text.TextPaint;

public abstract class MetricAffectingSpan extends CharacterStyle implements UpdateLayout {
    public abstract void updateMeasureState(TextPaint tp);
    public MetricAffectingSpan getUnderlying() { return this; }
    static class Passthrough extends MetricAffectingSpan {
        private final MetricAffectingSpan style;
        Passthrough(MetricAffectingSpan cs) { style = cs; }
        public void updateDrawState(TextPaint tp) { style.updateDrawState(tp); }
        public void updateMeasureState(TextPaint tp) { style.updateMeasureState(tp); }
        public MetricAffectingSpan getUnderlying() { return style.getUnderlying(); }
    }
}
