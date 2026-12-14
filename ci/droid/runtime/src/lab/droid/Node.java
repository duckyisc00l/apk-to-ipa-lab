package lab.droid;

import android.view.View;
import java.util.ArrayList;
import java.util.List;

/**
 * Shared state of a native widget. Each backend (headless, UIKit) extends it and paints it with {@link Painter} through
 * its own {@link NCanvas}, so the Linux test screenshots and the iPhone draw the same pixels. Backends override the
 * {@code on...} hooks to mirror changes into their real views.
 */
public abstract class Node implements NView {
    public final String kind; public final View owner;
    public Node parent; public final List<Node> kids = new ArrayList<Node>();
    public int x, y, w, h, cw, ch, sx, sy;
    public Bg bg; public boolean visible = true, enabled = true, checked;
    public float alpha = 1, scaleX = 1, scaleY = 1, rot;
    public String text, hint, image;
    /** the last wrap of this node's text (Painter.text), so a redraw doesn't measure its lines again */
    String wrapT; float wrapW, wrapSize; int wrapFont, wrapMax; java.util.List<String> wrapLines; float[] wrapWidths;
    public int color = 0xDE000000, hintColor, gravity = 0x33, maxLines = Integer.MAX_VALUE, inputType, scaleType, imageTint, progress, max = 100, tint = 0xFF009688;
    public float size = 42; public int font;
    public Runnable onTap, onLong, onChange; public TouchSink sink;

    protected Node(String kind, View owner) { this.kind = kind; this.owner = owner; }
    /** the browser engine of a "web" node, where the backend has one */
    public NWeb lab$web() { return null; }

    // hooks for real views (all optional)
    protected void onFrame() {}
    protected void onChildAdded(Node c) {}
    protected void onChildInserted(Node c, Node before) { onChildAdded(c); }
    protected void onChildRemoved(Node c) {}
    protected void onLook() {}          // anything that changes the painted pixels
    protected void onGeometry() {}      // visibility, alpha, transform
    protected void onScroll() {}
    protected void onInput() {}         // text field: text, hint, input type, style
    protected void onHandlers() {}

    public void setFrame(int x, int y, int w, int h) {
        boolean resized = w != this.w || h != this.h;
        if (x == this.x && y == this.y && !resized) return;
        this.x = x; this.y = y; this.w = w; this.h = h; onFrame(); if (resized) onLook();
    }
    public void add(NView c) { Node n = (Node) c; if (n.parent != null) n.parent.remove(n); n.parent = this; kids.add(n); onChildAdded(n); }
    public void addBefore(NView c, NView before) {
        Node n = (Node) c; if (n.parent != null) n.parent.remove(n);
        int i = before == null ? -1 : kids.indexOf(before);
        if (i < 0) { add(n); return; }
        n.parent = this; kids.add(i, n); onChildInserted(n, (Node) before);
    }
    public void remove(NView c) { Node n = (Node) c; if (kids.remove(n)) { n.parent = null; onChildRemoved(n); } }
    public void setBackground(Bg b) { bg = b; onLook(); }
    public void setVisible(boolean v) { if (visible != v) { visible = v; onGeometry(); } }
    public void setAlpha(float a) { if (alpha != a) { alpha = a; onGeometry(); } }
    public void setTransform(float sx, float sy, float r) { scaleX = sx; scaleY = sy; rot = r; onGeometry(); }
    public void focusField() {}
    public void setEnabled(boolean e) { if (enabled != e) { enabled = e; onLook(); onInput(); } }
    public void setText(String t) { if (t == null ? text != null : !t.equals(text)) { text = t; onLook(); onInput(); } }
    public String getText() { return kind.equals("seek") ? String.valueOf(progress) : text; }
    /** px added after each text line but the last (TextView's line spacing) */
    public float lineExtra;
    public void setLineExtra(float x) { if (x == lineExtra) return; lineExtra = x; onLook(); }
    public void setTextStyle(int argb, float s, int f, int g, int ml) { color = argb; size = s; font = f; gravity = g; maxLines = ml; onLook(); onInput(); }
    public void setHint(String h, int c) { hint = h; hintColor = c; onLook(); onInput(); }
    public void setInputType(int t) { inputType = t; onInput(); }
    public void setChecked(boolean c) { if (checked != c) { checked = c; onLook(); } }
    public boolean isChecked() { return checked; }
    public void setImage(String p, int s, int t) {
        if (s == scaleType && t == imageTint && (p == null ? image == null : p.equals(image))) return;
        if (Droid.perf && p != null && !p.equals(image)) Droid.be.log("perf: image " + (owner == null ? kind : owner.getClass().getSimpleName() + "#" + Integer.toHexString(owner.getId())) + " -> " + p.substring(p.lastIndexOf('/') + 1));
        image = p; scaleType = s; imageTint = t; onLook();
    }
    public void setProgress(int v, int m) { if (v != progress || m != max) { progress = v; max = m; onLook(); } }
    public void setContentSize(int w, int h) { cw = w; ch = h; onScroll(); }
    public void scrollTo(int x, int y) { sx = x; sy = y; onScroll(); }
    public void setOnTap(Runnable r) { onTap = r; onHandlers(); }
    public void setOnLongPress(Runnable r) { onLong = r; onHandlers(); }
    public void setOnChange(Runnable r) { onChange = r; onHandlers(); }
    public void setTint(int argb) { tint = argb; onLook(); }
    public void setImageTint(int argb) { if (imageTint != argb) { imageTint = argb; onLook(); } }
    public void invalidate() { onLook(); }
    public boolean ownerDraws;
    public void setOwnerDraws(boolean b) { if (ownerDraws != b) { ownerDraws = b; onLook(); } }
    public void setTouchSink(TouchSink s) { sink = s; onHandlers(); }

    public boolean isToggle() { return kind.equals("check") || kind.equals("switch") || kind.equals("radio"); }
    public boolean isScroll() { return kind.equals("scroll") || kind.equals("hscroll"); }

    /** a user tap on a toggle: flip it the way Android does (radios only turn on) and tell the view */
    public void userToggle() { checked = kind.equals("radio") || !checked; onLook(); if (onChange != null) onChange.run(); }

    /** padding of the owner view (text is laid out inside it) */
    // text sits inside the padding and any compound drawables (TextView's compound padding)
    public int padL() { return owner == null ? 0 : owner instanceof android.widget.TextView ? ((android.widget.TextView) owner).getCompoundPaddingLeft() : owner.getPaddingLeft(); }
    public int padR() { return owner == null ? 0 : owner instanceof android.widget.TextView ? ((android.widget.TextView) owner).getCompoundPaddingRight() : owner.getPaddingRight(); }
    public int padT() { return owner == null ? 0 : owner instanceof android.widget.TextView ? ((android.widget.TextView) owner).getCompoundPaddingTop() : owner.getPaddingTop(); }
    public int padB() { return owner == null ? 0 : owner instanceof android.widget.TextView ? ((android.widget.TextView) owner).getCompoundPaddingBottom() : owner.getPaddingBottom(); }
}
