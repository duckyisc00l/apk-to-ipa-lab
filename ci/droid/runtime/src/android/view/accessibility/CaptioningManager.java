package android.view.accessibility;

import java.util.Locale;

/** Subtitle settings. iPhone keeps its own subtitle style for its own players; apps here see Android's defaults: captions off, normal size, white on black. */
public class CaptioningManager {
    public boolean isEnabled() { return false; }
    public boolean isSystemAudioCaptioningEnabled() { return false; }
    public boolean isSystemAudioCaptioningUiEnabled() { return false; }
    public Locale getLocale() { return null; }
    public float getFontScale() { return 1f; }
    public CaptionStyle getUserStyle() { return CaptionStyle.DEFAULT; }
    public void addCaptioningChangeListener(CaptioningChangeListener l) {}
    public void removeCaptioningChangeListener(CaptioningChangeListener l) {}

    public static abstract class CaptioningChangeListener {
        public void onEnabledChanged(boolean enabled) {}
        public void onUserStyleChanged(CaptionStyle style) {}
        public void onLocaleChanged(Locale locale) {}
        public void onFontScaleChanged(float fontScale) {}
        public void onSystemAudioCaptioningChanged(boolean enabled) {}
        public void onSystemAudioCaptioningUiChanged(boolean enabled) {}
    }

    public static final class CaptionStyle {
        public static final int EDGE_TYPE_UNSPECIFIED = -1, EDGE_TYPE_NONE = 0, EDGE_TYPE_OUTLINE = 1, EDGE_TYPE_DROP_SHADOW = 2, EDGE_TYPE_RAISED = 3, EDGE_TYPE_DEPRESSED = 4;
        public static final CaptionStyle DEFAULT = new CaptionStyle(0xFFFFFFFF, 0xFF000000, EDGE_TYPE_NONE, 0xFF000000, 0x00000000);
        public final int foregroundColor, backgroundColor, edgeType, edgeColor, windowColor;
        private CaptionStyle(int fg, int bg, int edge, int edgeColor, int window) { foregroundColor = fg; backgroundColor = bg; edgeType = edge; this.edgeColor = edgeColor; windowColor = window; }
        public boolean hasForegroundColor() { return true; }
        public boolean hasBackgroundColor() { return true; }
        public boolean hasEdgeType() { return true; }
        public boolean hasEdgeColor() { return true; }
        public boolean hasWindowColor() { return true; }
        public android.graphics.Typeface getTypeface() { return null; }
    }
}
