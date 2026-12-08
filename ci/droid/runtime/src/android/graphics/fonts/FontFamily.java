package android.graphics.fonts;

import java.util.ArrayList;
import java.util.List;

public final class FontFamily {
    private final List<Font> mFonts;
    private FontFamily(List<Font> f) { mFonts = f; }
    public Font getFont(int i) { return mFonts.get(i); }
    public int getSize() { return mFonts.size(); }
    public static final class Builder {
        private final List<Font> mFonts = new ArrayList<Font>();
        public Builder(Font font) { mFonts.add(font); }
        public Builder addFont(Font font) {
            for (Font f : mFonts) if (f.getStyle().equals(font.getStyle())) throw new IllegalArgumentException("A font with the same style was already added: " + font.getStyle());
            mFonts.add(font); return this;
        }
        public FontFamily build() { return new FontFamily(new ArrayList<Font>(mFonts)); }
    }
}
