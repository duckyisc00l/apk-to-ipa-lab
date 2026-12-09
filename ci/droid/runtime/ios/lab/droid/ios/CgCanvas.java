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

    // ---- text: Roboto (bundled), like Android; missing glyphs fall back through iOS's font cascade ----
    static UIFont font(float sizePx, boolean bold, float density) {
        float pt = sizePx / density;
        UIFont f = UIFont.getFont(bold ? "Roboto-Bold" : "Roboto-Regular", pt);
        return f != null ? f : bold ? UIFont.getBoldSystemFont(pt) : UIFont.getSystemFont(pt);
    }
    private static final Map<Integer, UIColor> COLORS = new HashMap<Integer, UIColor>();
    static UIColor ui(int argb) {
        UIColor c = COLORS.get(argb);
        if (c == null) { c = UIColor.fromRGBA(((argb >> 16) & 255) / 255.0, ((argb >> 8) & 255) / 255.0, (argb & 255) / 255.0, (argb >>> 24) / 255.0); if (COLORS.size() < 512) COLORS.put(argb, c); }
        return c;
    }
    static NSAttributedString str(String s, float sizePx, boolean bold, int argb, float density) {
        NSAttributedStringAttributes a = new NSAttributedStringAttributes();
        a.setFont(font(sizePx, bold, density)); a.setForegroundColor(ui(argb));
        return new NSAttributedString(s, a);
    }
    /** width in px of one line */
    static float width(String s, float sizePx, boolean bold, float density) {
        if (s.isEmpty()) return 0;
        return (float) str(s, sizePx, bold, 0xFF000000, density).getSize().getWidth() * density;
    }
    public void text(String s, float x, float y, float size, boolean bold, int argb, int align) {
        if (s == null || s.isEmpty()) return;
        float w = align == 0 ? 0 : textWidth(s, size, bold);
        float left = align == 1 ? x - w / 2 : align == 2 ? x - w : x;
        UIFont f = font(size, bold, d);
        // NSAttributedString draws from the top of the line box, in points: draw in a point-scaled frame
        g.saveGState();
        g.translateCTM(left, y); g.scaleCTM(d, d);
        UIGraphics.pushContext(g);
        str(s, size, bold, argb, d).draw(new CGPoint(0, -f.getAscender()));
        UIGraphics.popContext();
        g.restoreGState();
    }
    public float textWidth(String s, float size, boolean bold) { return width(s, size, bold, d); }

    public void image(String path, float l, float t, float r, float b, int alpha255) {
        UIImage img = IosBackend.image(path);
        if (img == null) return;
        UIGraphics.pushContext(g);
        img.draw(new CGRect(l, t, r - l, b - t), CGBlendMode.Normal, alpha255 / 255.0);
        UIGraphics.popContext();
    }
    public void tinted(String path, float l, float t, float r, float b, int argb) {
        UIImage img = IosBackend.image(path);
        if (img == null) return;
        CGRect rc = new CGRect(l, t, r - l, b - t);
        g.saveGState();
        g.beginTransparencyLayer(rc, null);   // a layer the size of the icon only
        UIGraphics.pushContext(g);
        img.draw(rc);
        UIGraphics.popContext();
        g.setBlendMode(CGBlendMode.SourceIn);
        color(argb, true); g.fillRect(rc);
        g.endTransparencyLayer();
        g.restoreGState();
    }
    public void fill(int argb) { color(argb, true); g.fillRect(new CGRect(-100000, -100000, 200000, 200000)); }
}
