package lab.droid.headless;

import android.view.View;
import java.awt.*;
import java.awt.geom.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.*;
import java.util.List;
import lab.droid.*;

/** A headless native widget: keeps what UIKit would show, and can paint itself with AWT for screenshots. */
final class HNode extends Node {
    final HeadlessBackend be;
    HNode(HeadlessBackend be, String kind, View owner) { super(kind, owner); this.be = be; }
    HNode up() { return (HNode) parent; }
    List<HNode> children() { List<HNode> o = new ArrayList<HNode>(); for (Node n : kids) o.add((HNode) n); return o; }

    void collect(List<HNode> out, int ox, int oy, boolean onlyVisible) { if (onlyVisible && !visible) return; out.add(this); for (HNode k : children()) k.collect(out, ox + x - sx, oy + y - sy, onlyVisible); }
    void dump(StringBuilder b, int depth) {
        if (!visible) return;
        for (int i = 0; i < depth; i++) b.append("  ");
        String[] id = owner == null || owner.getId() == View.NO_ID ? null : Droid.res.name(owner.getId());
        b.append(kind).append(owner == null ? "" : " " + owner.getClass().getSimpleName()).append(id == null ? "" : " #" + id[1])
         .append(" [").append(x).append(',').append(y).append(' ').append(w).append('x').append(h).append(']');
        if (text != null && !text.isEmpty()) b.append(" \"").append(text.replace("\n", "\\n")).append('"');
        if (hint != null && (text == null || text.isEmpty())) b.append(" hint=\"").append(hint).append('"');
        if (kind.equals("check") || kind.equals("switch") || kind.equals("radio")) b.append(checked ? " (on)" : " (off)");
        if (bg != null && (bg.color >>> 24) != 0) b.append(" bg=#").append(Integer.toHexString(bg.color));
        if (image != null) b.append(" img=").append(new File(image).getName());
        if (alpha < 1) b.append(" alpha=").append(alpha);
        if (sx != 0 || sy != 0) b.append(" scrolled=").append(sx).append(',').append(sy);
        if (scaleX != 1 || scaleY != 1 || rot != 0) b.append(" transform=").append(scaleX).append('/').append(scaleY).append('/').append(rot);
        b.append('\n');
        if (kind.equals("canvas") && owner != null && owner.getClass().getName().endsWith("AndroidComposeView")) ComposeDump.dump(owner, b, depth + 1);
        for (HNode k : children()) k.dump(b, depth + 1);
    }
    static Color c(int argb) { return new Color(argb, true); }
    void paint(Graphics2D g0, HeadlessBackend be) {
        if (!visible || alpha <= 0.01f) return;
        Graphics2D g = (Graphics2D) g0.create();
        g.translate(x, y);
        if (alpha < 1) g.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, alpha));
        if (scaleX != 1 || scaleY != 1 || rot != 0) { g.translate(w / 2.0, h / 2.0); g.rotate(Math.toRadians(rot)); g.scale(scaleX, scaleY); g.translate(-w / 2.0, -h / 2.0); }
        Painter.paint(this, new AwtCanvas(g, be), be.density(), false);
        if (kind.equals("canvas") && owner != null) owner.lab$drawNative(new AwtCanvas(g, be));
        Shape clip = g.getClip();
        if (kind.equals("scroll") || kind.equals("hscroll")) g.clipRect(0, 0, w, h);
        g.translate(-sx, -sy);
        for (HNode k : children()) k.paint(g, be);
        g.dispose();
    }
    static void drawImage(Graphics2D g, String path, int x, int y, int w, int h) {
        try { BufferedImage i = javax.imageio.ImageIO.read(new File(path)); if (i != null) g.drawImage(i, x, y, w, h, null); }
        catch (Exception e) { }
    }
}
