package lab.droid.ios;

import java.util.HashMap;
import java.util.Map;
import lab.droid.NCanvas;
import org.robovm.apple.coregraphics.*;
import lab.droid.Droid;
import org.robovm.apple.foundation.NSAttributedString;
import org.robovm.apple.foundation.NSAutoreleasePool;
import org.robovm.apple.foundation.NSThread;
import org.robovm.apple.uikit.*;

/** android.graphics.Canvas onto Core Graphics. The context is scaled so all coordinates are Android pixels. */
final class CgCanvas implements NCanvas {
    private final CGContext g; private final float d;
    /** a keyboard extension draws text and images with Core Graphics and CoreText alone: UIKit's own drawing (through
     *  UIGraphicsPushContext) put nothing on its screen, while the same calls drew in the app (Simple Keyboard, Dec 21) */
    static final boolean CG_ONLY = Ext.isKeyboard();
    private final float[] alphaStack = new float[64]; private int depth; private float alpha = 1;

    CgCanvas(CGContext g, float density) { this.g = g; this.d = density; g.scaleCTM(1 / density, 1 / density); }

    public void save() { g.saveGState(); if (depth < alphaStack.length) alphaStack[depth] = alpha; depth++; }
    public void restore() { if (depth == 0) return; g.restoreGState(); depth--; if (depth < alphaStack.length) alpha = alphaStack[depth]; }
    public void translate(float dx, float dy) { g.translateCTM(dx, dy); }
    public void scale(float sx, float sy) { g.scaleCTM(sx, sy); }
    public void rotate(float deg) { g.rotateCTM(Math.toRadians(deg)); }
    public void concat(float a, float b, float c, float dd, float tx, float ty) { g.concatCTM(new CGAffineTransform(a, b, c, dd, tx, ty)); }
    public void setAlpha(float a) { alpha = Math.max(0, Math.min(1, a)); g.setAlpha(alpha); }
    public void clipRect(float l, float t, float r, float b) { g.clipToRect(new CGRect(l, t, r - l, b - t)); }

    private void color(int argb, boolean fill) {
        double a = (argb >>> 24) / 255.0, r = ((argb >> 16) & 255) / 255.0, gg = ((argb >> 8) & 255) / 255.0, b = (argb & 255) / 255.0;
        if (fill) g.setRGBFillColor(r, gg, b, a); else g.setRGBStrokeColor(r, gg, b, a);
    }
    private void paint(int argb, int style, float sw) {
        if (style == 0) { color(argb, true); g.fillPath(); return; }
        color(argb, true); color(argb, false); g.setLineWidth(sw);
        g.drawPath(style == 1 ? CGPathDrawingMode.Stroke : CGPathDrawingMode.FillStroke);
    }
    public void rect(float l, float t, float r, float b, float rad, int argb, int style, float sw) {
        if (r <= l || b <= t) return;
        g.beginPath();
        CGRect rc = new CGRect(l, t, r - l, b - t);
        if (rad > 0) { float rr = Math.min(rad, Math.min(r - l, b - t) / 2); g.addPath(CGPath.createWithRoundedRect(rc, rr, rr, null)); }
        else g.addRect(rc);
        paint(argb, style, sw);
    }
    public void oval(float l, float t, float r, float b, int argb, int style, float sw) { g.beginPath(); g.addEllipseInRect(new CGRect(l, t, r - l, b - t)); paint(argb, style, sw); }
    public void line(float x1, float y1, float x2, float y2, int argb, float w, boolean round) {
        g.beginPath(); g.moveToPoint(x1, y1); g.addLineToPoint(x2, y2);
        g.setLineCap(round ? CGLineCap.Round : CGLineCap.Butt); color(argb, false); g.setLineWidth(Math.max(w, 1)); g.strokePath();
    }
    public void path(float[] xy, int n, boolean close, int argb, int style, float sw) {
        if (n == 0) return;
        g.beginPath(); g.moveToPoint(xy[0], xy[1]);
        for (int i = 1; i < n; i++) g.addLineToPoint(xy[i * 2], xy[i * 2 + 1]);
        if (close) g.closePath();
        g.setLineCap(CGLineCap.Round); g.setLineJoin(CGLineJoin.Round);
        paint(argb, close ? style : 1, sw);
    }
    public void clipPaths(float[] xy, int[] ends, int count, boolean evenOdd) {
        g.beginPath();
        for (int k = 0, i = 0; k < count; k++) {
            int e = ends[k]; if (e <= i) continue;
            g.moveToPoint(xy[i * 2], xy[i * 2 + 1]); for (int j = i + 1; j < e; j++) g.addLineToPoint(xy[j * 2], xy[j * 2 + 1]); g.closePath(); i = e;
        }
        if (evenOdd) g.evenOddClip(); else g.clip();
    }
    public void fillPaths(float[] xy, int[] ends, int count, boolean evenOdd, int argb) {
        g.beginPath();
        for (int k = 0, i = 0; k < count; k++) {
            int e = ends[k]; if (e <= i) continue;
            g.moveToPoint(xy[i * 2], xy[i * 2 + 1]); for (int j = i + 1; j < e; j++) g.addLineToPoint(xy[j * 2], xy[j * 2 + 1]); g.closePath(); i = e;
        }
        color(argb, true); if (evenOdd) g.evenOddFillPath(); else g.fillPath();
    }
    public void arc(float l, float t, float r, float b, float start, float sweep, boolean center, int argb, int style, float sw) {
        float cx = (l + r) / 2, cy = (t + b) / 2, rx = (r - l) / 2, ry = (b - t) / 2;
        g.saveGState(); g.translateCTM(cx, cy); g.scaleCTM(1, ry / Math.max(rx, 0.001f));
        g.beginPath();
        if (center) g.moveToPoint(0, 0);
        g.addArc(0, 0, rx, Math.toRadians(start), Math.toRadians(start + sweep), sweep < 0 ? 1 : 0);
        if (center) g.closePath();
        paint(argb, center ? style : 1, sw);
        g.restoreGState();
    }

    // ---- text: Roboto (bundled), like Android, and the app's own font files; missing glyphs fall back through iOS's font cascade ----
    /** a face at one size, with the style it still lacks (a regular-only app font asked for bold) made by drawing */
    static final class Face { final UIFont f; final boolean fakeBold, fakeItalic; Face(UIFont f, boolean b, boolean i) { this.f = f; fakeBold = b; fakeItalic = i; } }
    private static final Map<Long, Face> FACES = new HashMap<Long, Face>();
    private static final Map<String, String> NAMES = new HashMap<String, String>();
    static UIFont font(float sizePx, int font, float density) { return face(sizePx, font, density).f; }
    static Face face(float sizePx, int font, float density) {
        float pt = sizePx / density;
        long key = ((long) font << 32) | (Float.floatToIntBits(pt) & 0xffffffffL);
        synchronized (FACES) {
            Face f = FACES.get(key);
            if (f == null) { f = make(pt, font); if (FACES.size() > 512) FACES.clear(); FACES.put(key, f); }
            return f;
        }
    }
    private static Face make(float pt, int font) {
        boolean bold = lab.droid.Fonts.bold(font), italic = lab.droid.Fonts.italic(font);
        String file = lab.droid.Fonts.file(font); UIFont f = null;
        if (file != null) { String name = psName(file); if (name != null) f = UIFont.getFont(name, pt); }
        if (f == null) {
            int g = lab.droid.Fonts.generic(font);
            // Android's serif and monospace are Noto Serif and Droid Sans Mono: Georgia and Menlo are iOS's nearest
            if (g == 3) { f = UIFont.getFont(bold ? "Roboto-Bold" : "Roboto-Medium", pt); if (f != null) bold = false; }
            else if (g == 2) { f = UIFont.getFont(bold ? "Menlo-Bold" : "Menlo-Regular", pt); if (f != null) bold = false; }
            else if (g == 1) { f = UIFont.getFont(bold ? "Georgia-Bold" : "Georgia", pt); if (f != null) bold = false; }
            if (f == null) { f = UIFont.getFont(bold ? "Roboto-Bold" : "Roboto-Regular", pt); if (f != null) bold = false; }
            if (f == null) { f = bold ? UIFont.getBoldSystemFont(pt) : UIFont.getSystemFont(pt); bold = false; }
        }
        if (bold || italic) {   // the family's own bold or italic face where it has one
            UIFontDescriptorSymbolicTraits t = bold && italic ? UIFontDescriptorSymbolicTraits.TraitBold.set(UIFontDescriptorSymbolicTraits.TraitItalic)
                    : bold ? UIFontDescriptorSymbolicTraits.TraitBold : UIFontDescriptorSymbolicTraits.TraitItalic;
            UIFontDescriptor d = f.getFontDescriptor().newWithSymbolicTraits(t);
            if (d != null) { UIFont s = UIFont.getFont(d, pt); if (s != null) { f = s; bold = false; italic = false; } }
        }
        return new Face(f, bold, italic);
    }
    /** registers an app font file with iOS once, giving its PostScript name (null if iOS can't read it) */
    private static String psName(String file) {
        if (NAMES.containsKey(file)) return NAMES.get(file);
        String name = null;
        try {
            CGFont cg = CGFont.create(CGDataProvider.create(new java.io.File(file)));
            if (cg != null) {
                name = cg.getPostScriptName();
                try { org.robovm.apple.coretext.CTFontManager.registerGraphicsFont(cg); } catch (Throwable e) { /* already registered */ }
            }
        } catch (Throwable e) { lab.droid.Droid.be.log("font " + new java.io.File(file).getName() + ": " + e); }
        NAMES.put(file, name);
        return name;
    }
    // attribute sets and line widths are asked for over and over while lists lay out and draw: each costs a trip into
    // UIKit, so keep them (bounded; text sizes, faces and colours in an app are few)
    private static final class AKey {
        final int font, z, argb;
        AKey(int font, float z, int argb) { this.font = font; this.z = Float.floatToIntBits(z); this.argb = argb; }
        @Override public int hashCode() { return (font * 31 + z) * 31 + argb; }
        @Override public boolean equals(Object o) { if (!(o instanceof AKey)) return false; AKey k = (AKey) o; return k.font == font && k.z == z && k.argb == argb; }
    }
    private static final Map<AKey, NSAttributedStringAttributes> ATTRS = new HashMap<AKey, NSAttributedStringAttributes>();
    private static synchronized NSAttributedStringAttributes attrs(float sizePx, int font, int argb, float density) {
        AKey k = new AKey(font, sizePx / density, argb);
        NSAttributedStringAttributes a = ATTRS.get(k);
        if (a == null) {
            a = new NSAttributedStringAttributes();
            Face f = face(sizePx, font, density);
            a.setFont(f.f); a.setForegroundColor(ui(argb));
            if (f.fakeBold) { a.setStrokeWidth(-3.5); a.setStrokeColor(ui(argb)); }   // as Android's fake bold: fill plus a thin stroke
            if (f.fakeItalic) a.setObliqueness(0.25);
            if (ATTRS.size() < 512) ATTRS.put(k, a);
        }
        return a;
    }
    private static final class WKey {
        final String s; final int z, f, h;
        WKey(String s, float z, int f) { this.s = s; this.z = Float.floatToIntBits(z); this.f = f; h = (s.hashCode() * 31 + this.z) * 31 + f; }
        @Override public int hashCode() { return h; }
        @Override public boolean equals(Object o) { if (!(o instanceof WKey)) return false; WKey k = (WKey) o; return k.h == h && k.z == z && k.f == f && k.s.equals(s); }
    }
    private static final Map<WKey, Float> WIDTHS = new HashMap<WKey, Float>();
    private static final Map<Integer, UIColor> COLORS = new HashMap<Integer, UIColor>();
    static UIColor ui(int argb) {
        UIColor c = COLORS.get(argb);
        if (c == null) { c = UIColor.fromRGBA(((argb >> 16) & 255) / 255.0, ((argb >> 8) & 255) / 255.0, (argb & 255) / 255.0, (argb >>> 24) / 255.0); if (COLORS.size() < 512) COLORS.put(argb, c); }
        return c;
    }
    // ---- font cascade warming: the first time a glyph Roboto lacks is laid out (a CJK dot in a podcast title, an
    // emoji, Arabic), iOS loads the fallback font, and on the main thread that cost one first draw over half a second.
    // A few seconds after launch a thread lays out one line per common script in both weights, so the cascade
    // fonts are loaded before any screen needs them. Text measuring is thread-safe; nothing here draws.
    private static final String[] WARM = {
        "\u30fb\u4e2d\u6587\u65e5\u672c\u8a9e\u3042\u30a2", "\ud55c\uad6d\uc5b4", "\u0e44\u0e17\u0e22",
        "\u0627\u0644\u0639\u0631\u0628\u064a\u0629", "\u05e2\u05d1\u05e8\u05d9\u05ea", "\u0939\u093f\u0928\u094d\u0926\u0940",
        "\u0420\u0443\u0441\u0441\u043a\u0438\u0439 \u0395\u03bb\u03bb\u03b7\u03bd\u03b9\u03ba\u03ac",
        "\u2192\u2713\u2026\u2022\u266a\u2605\u20ac\u00a3", "\ud83d\ude00\ud83c\udf99\ufe0f\u2764\ufe0f"
    };
    private static volatile boolean sFontWarm;
    private static boolean sFirstMeasure;
    static void warmFonts(final float density) {
        if (sFontWarm) return;
        sFontWarm = true;
        Thread t = new Thread(new Runnable() { public void run() {
            // the app's own font first, at once: the first line of text laid out loads the font and starts the text
            // system, and doing that here runs it alongside the app's start-up instead of inside its first frame
            long tb = System.nanoTime();
            try (NSAutoreleasePool pool = new NSAutoreleasePool()) {
                for (boolean bold : new boolean[] { false, true }) new NSAttributedString("Ag 0123", attrs(14 * density, bold ? lab.droid.Fonts.BOLD : 0, 0xFF000000, density)).getSize();
            } catch (Throwable e) { return; }
            final long mainFontMs = (System.nanoTime() - tb) / 1000000;
            // an extension (a keyboard: about 70 MB before iOS stops it) loads other scripts' fonts only when its text needs them
            if (Ext.inExtension()) return;
            // the other scripts' fonts (CJK, Arabic, emoji: tens of MB) only once the first screen is laid out, and a few
            // seconds after: loading them holds the font system, and on a slow disk the first screen's text measure waited
            // seconds behind them (7 s on a busy Mac)
            try {
                for (int i = 0; i < 2400 && lab.droid.Droid.layouts == 0; i++) Thread.sleep(50);
                if (IosPerf.ON || Droid.perf) Droid.log("perf: warmed the main font in " + mainFontMs + " ms (background, from main())");
                Thread.sleep(3000);
            } catch (InterruptedException e) { return; }
            long t0 = System.nanoTime();
            try (NSAutoreleasePool pool = new NSAutoreleasePool()) {
                StringBuilder each = IosPerf.ON || Droid.perf ? new StringBuilder() : null;
                for (boolean bold : new boolean[] { false, true })
                    for (int i = 0; i < WARM.length; i++) {
                        long t1 = System.nanoTime();
                        new NSAttributedString(WARM[i], attrs(14 * density, bold ? lab.droid.Fonts.BOLD : 0, 0xFF000000, density)).getSize();
                        if (each != null) each.append(' ').append((System.nanoTime() - t1) / 1000000);
                        try { Thread.sleep(20); } catch (InterruptedException e) { return; }   // let the app's own text in between
                    }
                if (each != null) Droid.log("perf: warmed fallback fonts in " + (System.nanoTime() - t0) / 1000000 + " ms (background), each ms:" + each);
            } catch (Throwable e) { return; }
        } }, "lab-font-warm");
        // normal priority: iOS runs the lowest priority as background work with throttled disk reads, and a font file
        // read that way took minutes on the simulator, holding the font system while the app drew
        t.setDaemon(true); t.start();
    }
    static NSAttributedString str(String s, float sizePx, int font, int argb, float density) {
        return new NSAttributedString(s, attrs(sizePx, font, argb, density));
    }
    /** width in px of one line */
    static float width(String s, float sizePx, int font, float density) {
        if (s.isEmpty()) return 0;
        WKey k = new WKey(s, sizePx, font);
        synchronized (WIDTHS) { Float w = WIDTHS.get(k); if (w != null) return w; }
        long t0 = sFirstMeasure ? 0 : System.nanoTime();
        float w = (float) str(s, sizePx, font, 0xFF000000, density).getSize().getWidth() * density;
        if (!sFirstMeasure && NSThread.isCurrentThreadMainThread()) {
            sFirstMeasure = true;
            if (IosPerf.ON || Droid.perf) Droid.log("perf: first text measure on the main thread " + (System.nanoTime() - t0) / 1000000 + " ms");
        }
        synchronized (WIDTHS) { if (WIDTHS.size() >= 8192) WIDTHS.clear(); WIDTHS.put(k, w); }
        return w;
    }
    public void text(String s, float x, float y, float size, int font, int argb, int align) {
        if (s == null || s.isEmpty()) return;
        float w = align == 0 ? 0 : textWidth(s, size, font);
        float left = align == 1 ? x - w / 2 : align == 2 ? x - w : x;
        UIFont f = font(size, font, d);
        if (CG_ONLY) {   // CoreText straight onto the context: the line's origin is its baseline
            g.saveGState();
            g.translateCTM(left, y); g.scaleCTM(d, d);
            color(argb, true); color(argb, false);   // CoreText takes its colour from the context
            g.setTextMatrix(CGAffineTransform.createScale(1, -1));
            g.setTextPosition(0, 0);
            org.robovm.apple.coretext.CTLine.create(str(s, size, font, argb, d)).draw(g);
            g.restoreGState();
            return;
        }
        // NSAttributedString draws from the top of the line box, in points: draw in a point-scaled frame
        g.saveGState();
        g.translateCTM(left, y); g.scaleCTM(d, d);
        UIGraphics.pushContext(g);
        str(s, size, font, argb, d).draw(new CGPoint(0, -f.getAscender()));
        UIGraphics.popContext();
        g.restoreGState();
    }
    public float textWidth(String s, float size, int font) { return width(s, size, font, d); }

    public void image(String path, float l, float t, float r, float b, int alpha255, int tint) {
        if (CG_ONLY) {   // Core Graphics alone: the image flipped into the flipped context, a tint as a mask filled with its colour
            UIImage base = IosBackend.image(path); CGImage cg = base == null ? null : base.getCGImage();
            if (cg == null) return;
            g.saveGState();
            g.translateCTM(l, b); g.scaleCTM(1, -1);
            CGRect rc = new CGRect(0, 0, r - l, b - t);
            if (alpha255 < 255) g.setAlpha(alpha * alpha255 / 255f);
            if (tint != 0) { g.clipToMask(rc, cg); color(tint, true); g.fillRect(rc); }
            else g.drawImage(rc, cg);
            g.restoreGState();
            return;
        }
        UIImage img = IosBackend.image(path, tint);
        if (img == null) return;
        UIGraphics.pushContext(g);
        img.draw(new CGRect(l, t, r - l, b - t), CGBlendMode.Normal, alpha255 / 255.0);
        UIGraphics.popContext();
    }
    /** the clip in this canvas's own (px) coordinates, for the log */
    String clipBox() { CGRect r = g.getClipBoundingBox(); return (int) r.getX() + "," + (int) r.getY() + " " + (int) r.getWidth() + "x" + (int) r.getHeight(); }
    public void fill(int argb) { color(argb, true); g.fillRect(new CGRect(-100000, -100000, 200000, 200000)); }
}
