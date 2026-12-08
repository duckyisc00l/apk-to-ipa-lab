package lab.droid.ios;

import java.util.HashMap;
import java.util.Map;
import lab.droid.NCanvas;
import org.robovm.apple.coregraphics.*;
import org.robovm.apple.foundation.NSAttributedString;
import org.robovm.apple.uikit.*;

/** android.graphics.Canvas onto Core Graphics. The context is scaled so all coordinates are Android pixels. */
final class CgCanvas implements NCanvas {
    private final CGContext g; private final float d;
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
    private static final Map<Integer, UIColor> COLORS = new HashMap<Integer, UIColor>();
    static UIColor ui(int argb) {
        UIColor c = COLORS.get(argb);
        if (c == null) { c = UIColor.fromRGBA(((argb >> 16) & 255) / 255.0, ((argb >> 8) & 255) / 255.0, (argb & 255) / 255.0, (argb >>> 24) / 255.0); if (COLORS.size() < 512) COLORS.put(argb, c); }
        return c;
    }
    static NSAttributedString str(String s, float sizePx, int font, int argb, float density) {
        NSAttributedStringAttributes a = new NSAttributedStringAttributes();
        Face f = face(sizePx, font, density);
        a.setFont(f.f); a.setForegroundColor(ui(argb));
        if (f.fakeBold) { a.setStrokeWidth(-3.5); a.setStrokeColor(ui(argb)); }   // as Android's fake bold: fill plus a thin stroke
        if (f.fakeItalic) a.setObliqueness(0.25);
        return new NSAttributedString(s, a);
    }
    /** width in px of one line */
    static float width(String s, float sizePx, int font, float density) {
        if (s.isEmpty()) return 0;
        return (float) str(s, sizePx, font, 0xFF000000, density).getSize().getWidth() * density;
    }
    public void text(String s, float x, float y, float size, int font, int argb, int align) {
        if (s == null || s.isEmpty()) return;
        float w = align == 0 ? 0 : textWidth(s, size, font);
        float left = align == 1 ? x - w / 2 : align == 2 ? x - w : x;
        UIFont f = font(size, font, d);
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
        UIImage img = IosBackend.image(path, tint);
        if (img == null) return;
        UIGraphics.pushContext(g);
        img.draw(new CGRect(l, t, r - l, b - t), CGBlendMode.Normal, alpha255 / 255.0);
        UIGraphics.popContext();
    }
    public void fill(int argb) { color(argb, true); g.fillRect(new CGRect(-100000, -100000, 200000, 200000)); }
}
