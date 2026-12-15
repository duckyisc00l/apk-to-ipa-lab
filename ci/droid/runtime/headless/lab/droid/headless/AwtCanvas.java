package lab.droid.headless;

import java.awt.*;
import java.awt.geom.*;
import java.util.*;
import lab.droid.NCanvas;

/** Canvas drawing for headless screenshots, with Java2D. */
final class AwtCanvas implements NCanvas {
    private final Graphics2D base; private Graphics2D g; private final HeadlessBackend be;
    private final Deque<Graphics2D> stack = new ArrayDeque<Graphics2D>();
    /** while a dump runs: where each text and shape actually lands on screen, to find misplaced drawing */
    static StringBuilder trace; static int traced;
    private void trace(String what, float l, float t, float r, float b) {
        if (trace == null || traced++ > 400) return;
        float[] q = { l, t, r, b }; g.getTransform().transform(q, 0, q, 0, 2);
        trace.append(what).append(" [").append(Math.round(q[0])).append(',').append(Math.round(q[1])).append(' ').append(Math.round(q[2] - q[0])).append('x').append(Math.round(q[3] - q[1])).append("]\n");
    }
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
    public void rect(float l, float t, float r, float b, float rad, int argb, int style, float sw) {
        if (r - l > 8192 || b - t > 8192) {   // a view measured huge (millions of px): Java2D's antialiased fill walks the whole shape, so trim it to what can show; the edges and corners stay outside the visible area
            Rectangle c = g.getClipBounds();
            if (c != null) { float pad = rad + sw + 4; l = Math.max(l, c.x - pad); t = Math.max(t, c.y - pad); r = Math.min(r, c.x + c.width + pad); b = Math.min(b, c.y + c.height + pad); if (r <= l || b <= t) return; }
        }
        paint(rad > 0 ? new RoundRectangle2D.Float(l, t, r - l, b - t, rad * 2, rad * 2) : new Rectangle2D.Float(l, t, r - l, b - t), argb, style, sw); }
    public void oval(float l, float t, float r, float b, int argb, int style, float sw) { paint(new Ellipse2D.Float(l, t, r - l, b - t), argb, style, sw); }
    public void line(float x1, float y1, float x2, float y2, int argb, float w, boolean round) { g.setColor(new Color(argb, true)); g.setStroke(new BasicStroke(w, round ? BasicStroke.CAP_ROUND : BasicStroke.CAP_BUTT, BasicStroke.JOIN_ROUND)); g.draw(new Line2D.Float(x1, y1, x2, y2)); }
    public void path(float[] xy, int n, boolean close, int argb, int style, float sw) {
        if (n == 0) return; Path2D.Float p = new Path2D.Float(); p.moveTo(xy[0], xy[1]);
        for (int i = 1; i < n; i++) p.lineTo(xy[i * 2], xy[i * 2 + 1]);
        if (close) p.closePath();
        paint(p, argb, close ? style : 1, sw);
        if (trace != null) { Rectangle2D r = p.getBounds2D(); trace("path #" + Integer.toHexString(argb), (float) r.getMinX(), (float) r.getMinY(), (float) r.getMaxX(), (float) r.getMaxY()); }
    }
    public void clipPaths(float[] xy, int[] ends, int count, boolean evenOdd) {
        Path2D.Float p = new Path2D.Float(evenOdd ? Path2D.WIND_EVEN_ODD : Path2D.WIND_NON_ZERO);
        for (int k = 0, i = 0; k < count; k++) {
            int e = ends[k]; if (e <= i) continue;
            p.moveTo(xy[i * 2], xy[i * 2 + 1]); for (int j = i + 1; j < e; j++) p.lineTo(xy[j * 2], xy[j * 2 + 1]); p.closePath(); i = e;
        }
        g.clip(p);
    }
    public void fillPaths(float[] xy, int[] ends, int count, boolean evenOdd, int argb) {
        Path2D.Float p = new Path2D.Float(evenOdd ? Path2D.WIND_EVEN_ODD : Path2D.WIND_NON_ZERO);
        for (int k = 0, i = 0; k < count; k++) {
            int e = ends[k]; if (e <= i) continue;
            p.moveTo(xy[i * 2], xy[i * 2 + 1]); for (int j = i + 1; j < e; j++) p.lineTo(xy[j * 2], xy[j * 2 + 1]); p.closePath(); i = e;
        }
        paint(p, argb, 0, 0);
        if (trace != null) { Rectangle2D r = p.getBounds2D(); trace("path #" + Integer.toHexString(argb), (float) r.getMinX(), (float) r.getMinY(), (float) r.getMaxX(), (float) r.getMaxY()); }
    }
    public void arc(float l, float t, float r, float b, float start, float sweep, boolean center, int argb, int style, float sw) { paint(new Arc2D.Float(l, t, r - l, b - t, -start, -sweep, center ? Arc2D.PIE : Arc2D.OPEN), argb, style, sw); }
    public void text(String s, float x, float y, float size, int font, int argb, int align) {
        g.setColor(new Color(argb, true)); g.setFont(HeadlessBackend.fontFor(s, size, font));
        float w = g.getFontMetrics().stringWidth(s);
        float x0 = align == 1 ? x - w / 2 : align == 2 ? x - w : x;
        g.drawString(s, x0, y);
        if (trace != null) trace("text '" + (s.length() > 30 ? s.substring(0, 30) : s) + "'", x0, y - size, x0 + w, y);
    }
    public float textWidth(String s, float size, int font) { return HeadlessBackend.AWT.width(s, size, font); }
    public void image(String path, float l, float t, float r, float b, int alpha, int tint) { HNode.drawImage(g, path, Math.round(l), Math.round(t), Math.round(r - l), Math.round(b - t), alpha, tint); trace("image", l, t, r, b); }
    public void fill(int argb) { g.setColor(new Color(argb, true)); g.fill(g.getClipBounds() != null ? g.getClipBounds() : new Rectangle(0, 0, 10000, 10000)); }
}
