package lab.droid.headless;

import java.awt.*;
import java.awt.geom.*;
import java.util.*;
import lab.droid.NCanvas;

/** Canvas drawing for headless screenshots, with Java2D. */
final class AwtCanvas implements NCanvas {
    private final Graphics2D base; private Graphics2D g; private final HeadlessBackend be;
    private final Deque<Graphics2D> stack = new ArrayDeque<Graphics2D>();
    AwtCanvas(Graphics2D g, HeadlessBackend be) { this.base = g; this.g = (Graphics2D) g.create(); this.be = be; }
    public void save() { stack.push(g); g = (Graphics2D) g.create(); }
    public void restore() { if (!stack.isEmpty()) { g.dispose(); g = stack.pop(); } }
    public void translate(float dx, float dy) { g.translate(dx, dy); }
    public void scale(float sx, float sy) { g.scale(sx, sy); }
    public void rotate(float d) { g.rotate(Math.toRadians(d)); }
    public void concat(float a, float b, float c, float d, float tx, float ty) { g.transform(new AffineTransform(a, b, c, d, tx, ty)); }
    public void setAlpha(float a) { g.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, Math.max(0, Math.min(1, a)))); }
    public void clipRect(float l, float t, float r, float b) { g.clip(new Rectangle2D.Float(l, t, r - l, b - t)); }
    private void paint(Shape s, int argb, int style, float sw) {
        g.setColor(new Color(argb, true));
        if (style == 0 || style == 2) g.fill(s);
        if (style == 1 || style == 2) { g.setStroke(new BasicStroke(sw)); g.draw(s); }
    }
    public void rect(float l, float t, float r, float b, float rad, int argb, int style, float sw) { paint(rad > 0 ? new RoundRectangle2D.Float(l, t, r - l, b - t, rad * 2, rad * 2) : new Rectangle2D.Float(l, t, r - l, b - t), argb, style, sw); }
    public void oval(float l, float t, float r, float b, int argb, int style, float sw) { paint(new Ellipse2D.Float(l, t, r - l, b - t), argb, style, sw); }
    public void line(float x1, float y1, float x2, float y2, int argb, float w, boolean round) { g.setColor(new Color(argb, true)); g.setStroke(new BasicStroke(w, round ? BasicStroke.CAP_ROUND : BasicStroke.CAP_BUTT, BasicStroke.JOIN_ROUND)); g.draw(new Line2D.Float(x1, y1, x2, y2)); }
    public void path(float[] xy, int n, boolean close, int argb, int style, float sw) {
        if (n == 0) return; Path2D.Float p = new Path2D.Float(); p.moveTo(xy[0], xy[1]);
        for (int i = 1; i < n; i++) p.lineTo(xy[i * 2], xy[i * 2 + 1]);
        if (close) p.closePath();
        paint(p, argb, close ? style : 1, sw);
    }
    public void arc(float l, float t, float r, float b, float start, float sweep, boolean center, int argb, int style, float sw) { paint(new Arc2D.Float(l, t, r - l, b - t, -start, -sweep, center ? Arc2D.PIE : Arc2D.OPEN), argb, style, sw); }
    public void text(String s, float x, float y, float size, boolean bold, int argb, int align) {
        g.setColor(new Color(argb, true)); g.setFont(HeadlessBackend.fontFor(s, size, bold));
        float w = g.getFontMetrics().stringWidth(s);
        g.drawString(s, align == 1 ? x - w / 2 : align == 2 ? x - w : x, y);
    }
    public float textWidth(String s, float size, boolean bold) { return HeadlessBackend.AWT.width(s, size, bold); }
    public void tinted(String path, float l, float t, float r, float b, int argb) {
        int w = Math.round(r - l), h = Math.round(b - t);
        if (w <= 0 || h <= 0) return;
        java.awt.image.BufferedImage m = new java.awt.image.BufferedImage(w, h, java.awt.image.BufferedImage.TYPE_INT_ARGB);
        Graphics2D mg = m.createGraphics();
        HNode.drawImage(mg, path, 0, 0, w, h);
        mg.setComposite(AlphaComposite.SrcIn); mg.setColor(new Color(argb, true)); mg.fillRect(0, 0, w, h); mg.dispose();
        g.drawImage(m, Math.round(l), Math.round(t), null);
    }
    public void image(String path, float l, float t, float r, float b, int alpha) { HNode.drawImage(g, path, Math.round(l), Math.round(t), Math.round(r - l), Math.round(b - t)); }
    public void fill(int argb) { g.setColor(new Color(argb, true)); g.fill(g.getClipBounds() != null ? g.getClipBounds() : new Rectangle(0, 0, 10000, 10000)); }
}
