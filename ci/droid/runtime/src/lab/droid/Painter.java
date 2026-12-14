package lab.droid;

import java.util.ArrayList;
import java.util.List;

/**
 * Paints one widget the way Android (Material, API 21+) draws it, through any {@link NCanvas}: background, the chrome of
 * check boxes, radios, switches, sliders and progress, images and text. Shared by every backend, so the Linux test
 * screenshots show exactly what the iPhone draws. Text metrics are fixed Roboto ratios so line breaks are the same
 * everywhere (and the same as Android, which uses Roboto).
 */
public final class Painter {
    private Painter() {}
    public static final float ASCENT = 0.928f, LINE = 1.172f;   // Roboto: ascent and line height per px of text size


    /** text field: the backend shows its own editable text, so skip painting the text itself */
    public static void paint(Node n, NCanvas c, float d, boolean nativeText) {
        int w = n.w, h = n.h;
        Bg bg = n.bg;
        if (bg != null) {
            if ((bg.color >>> 24) != 0) { if (bg.oval) c.oval(0, 0, w, h, bg.color, 0, 0); else c.rect(0, 0, w, h, bg.radius, bg.color, 0, 0); }
            if (bg.image != null) c.image(bg.image, 0, 0, w, h, 255, bg.tint);
            if (bg.strokeWidth > 0 && (bg.strokeColor >>> 24) != 0) {
                float s = bg.strokeWidth / 2;
                if (bg.oval) c.oval(s, s, w - s, h - s, bg.strokeColor, 1, bg.strokeWidth); else c.rect(s, s, w - s, h - s, Math.max(0, bg.radius - s), bg.strokeColor, 1, bg.strokeWidth);
            }
        }
        else if (n.owner != null) n.owner.lab$drawBackground(c);   // a drawable only its own draw() knows (Material's shapes, an app's own)
        String k = n.kind;
        int dim = n.enabled ? 0 : 1;
        if (k.equals("edit") && bg == null) c.rect(0, h - 7 * d - Math.max(1, Math.round(d)), w, h - 7 * d, 0, n.enabled ? 0x61000000 : 0x1F000000, 0, 0);
        int textInset = 0;
        if (n.isToggle()) textInset = toggle(n, c, d, w, h);
        if (k.equals("progress")) {
            float s = Math.min(w, h) * 0.8f, l = (w - s) / 2, t = (h - s) / 2;
            float start = (System.currentTimeMillis() % 1333) * 360f / 1333f;
            c.arc(l, t, l + s, t + s, start, n.progress < 0 ? 270 : 360f * n.progress / Math.max(1, n.max), false, n.tint, 1, 4 * d);
        }
        if (k.equals("hprogress") || k.equals("seek")) {
            float tw = 2 * d, cy = h / 2f, pad = k.equals("seek") ? n.padL() : 0, padR = k.equals("seek") ? n.padR() : 0, len = w - pad - padR;
            float frac = n.max <= 0 || n.progress < 0 ? 0 : Math.min(1, n.progress / (float) n.max);
            c.rect(pad, cy - tw / 2, pad + len, cy + tw / 2, 0, alpha(n.tint, 0x42), 0, 0);
            c.rect(pad, cy - tw / 2, pad + len * frac, cy + tw / 2, 0, n.tint, 0, 0);
            if (k.equals("seek")) { float r = 6 * d, x = pad + len * frac; c.oval(x - r, cy - r, x + r, cy + r, n.enabled ? n.tint : 0xFFBDBDBD, 0, 0); }
        }
        if (n.image != null) image(n, c, w, h);
        if (!nativeText) text(n, c, textInset, dim);
    }

    static int alpha(int argb, int a) { return (argb & 0x00FFFFFF) | (a << 24); }

    /** CheckBox / RadioButton: 18dp mark in a 48dp touch area at the start; Switch: 34x14 track at the end. Returns text inset. */
    static int toggle(Node n, NCanvas c, float d, int w, int h) {
        int on = n.enabled ? n.tint : alpha(n.tint, 0x61), off = n.enabled ? 0x8A000000 : 0x42000000;
        if (n.kind.equals("switch")) {
            float tw = 34 * d, th = 14 * d, tx = w - n.padR() + (60 * d - tw) / 2, ty = (h - th) / 2f, r = 10 * d, cy = h / 2f;
            c.rect(tx, ty, tx + tw, ty + th, th / 2, n.checked ? alpha(n.tint, 0x80) : 0x61000000, 0, 0);
            float cx = n.checked ? tx + tw - r + 3 * d : tx + r - 3 * d;
            c.oval(cx - r, cy - r + d, cx + r, cy + r + d, 0x33000000, 0, 0);
            c.oval(cx - r, cy - r, cx + r, cy + r, n.checked ? (n.enabled ? n.tint : 0xFFBDBDBD) : 0xFFF1F1F1, 0, 0);
            return 0;
        }
        float box = 18 * d, bx = n.padL() - 40 * d + 7 * d,   // CompoundButton reserves 40dp of padding for the mark
              by = (h - box) / 2f, sw = 2 * d;
        if (n.kind.equals("radio")) {
            c.oval(bx + sw / 2, by + sw / 2, bx + box - sw / 2, by + box - sw / 2, n.checked ? on : off, 1, sw);
            if (n.checked) { float i = box * 0.27f; c.oval(bx + i, by + i, bx + box - i, by + box - i, on, 0, 0); }
        } else if (n.checked) {
            c.rect(bx, by, bx + box, by + box, 2 * d, on, 0, 0);
            float[] tick = { bx + box * 0.2f, by + box * 0.52f, bx + box * 0.42f, by + box * 0.74f, bx + box * 0.8f, by + box * 0.3f };
            c.path(tick, 3, false, 0xFFFFFFFF, 1, 2.2f * d);
        } else {
            c.rect(bx + sw / 2, by + sw / 2, bx + box - sw / 2, by + box - sw / 2, 2 * d, off, 1, sw);
        }
        return 0;
    }

    /** ImageView scale types (android.widget.ImageView.ScaleType ordinals): MATRIX 0, FIT_XY 1, FIT_START 2, FIT_CENTER 3, FIT_END 4, CENTER 5, CENTER_CROP 6, CENTER_INSIDE 7 */
    static void image(Node n, NCanvas c, int w, int h) {
        float l = n.padL(), t = n.padT(), aw = w - n.padL() - n.padR(), ah = h - n.padT() - n.padB();
        float iw = -1, ih = -1, s;
        if (n.owner instanceof android.widget.ImageView && ((android.widget.ImageView) n.owner).getDrawable() != null) {
            android.graphics.drawable.Drawable dr = ((android.widget.ImageView) n.owner).getDrawable(); iw = dr.getIntrinsicWidth(); ih = dr.getIntrinsicHeight();
        }
        if (iw <= 0 || ih <= 0 || n.scaleType == 1) { c.image(n.image, l, t, l + aw, t + ah, 255, n.imageTint); return; }
        switch (n.scaleType) {
            case 5: s = 1; break;
            case 6: s = Math.max(aw / iw, ah / ih); break;
            case 7: s = Math.min(1, Math.min(aw / iw, ah / ih)); break;
            case 0: s = 1; break;
            default: s = Math.min(aw / iw, ah / ih);
        }
        float dw = iw * s, dh = ih * s;
        float x = n.scaleType == 2 || n.scaleType == 0 ? l : n.scaleType == 4 ? l + aw - dw : l + (aw - dw) / 2;
        float y = n.scaleType == 2 || n.scaleType == 0 ? t : n.scaleType == 4 ? t + ah - dh : t + (ah - dh) / 2;
        c.save(); c.clipRect(l, t, l + aw, t + ah); c.image(n.image, x, y, x + dw, y + dh, 255, n.imageTint); c.restore();
    }

    static void text(Node n, NCanvas c, int inset, int dim) {
        boolean hasText = n.text != null && !n.text.isEmpty();
        String t = hasText ? n.text : n.hint;
        if (t == null || t.isEmpty()) return;
        String k = n.kind;
        if (k.equals("view") || k.isEmpty() || n.isScroll() || k.equals("canvas") || k.equals("image") || k.equals("progress") || k.equals("hprogress") || k.equals("seek")) return;
        int col = hasText ? n.color : (n.hintColor == 0 ? 0x61000000 : n.hintColor);
        if (dim == 1 && hasText) col = alpha(col, Math.max(0x42, (col >>> 24) * 38 / 100));
        float pl = n.padL() + inset, pr = n.padR(), pt = n.padT(), pb = n.padB();
        float avail = Math.max(1, n.w - pl - pr);
        if (n.wrapLines == null || n.wrapW != avail || n.wrapSize != n.size || n.wrapFont != n.font || n.wrapMax != n.maxLines || !(n.wrapT == t || n.wrapT.equals(t))) {
            List<String> ls = wrap(t, n.size, n.font, avail, n.maxLines, c);
            float[] ws = new float[ls.size()]; for (int i = 0; i < ws.length; i++) ws[i] = c.textWidth(ls.get(i), n.size, n.font);
            n.wrapT = t; n.wrapW = avail; n.wrapSize = n.size; n.wrapFont = n.font; n.wrapMax = n.maxLines; n.wrapLines = ls; n.wrapWidths = ws;
        }
        List<String> lines = n.wrapLines; float[] widths = n.wrapWidths;
        float lineH = n.size * LINE, step = Math.max(1f, lineH + n.lineExtra), total = lines.size() * lineH + (lines.size() - 1) * (step - lineH);
        int vg = n.gravity & 0x70, hg = n.gravity & 0x07;
        if (hg == 0 && (n.gravity & 0x00800003) == 0x00800003) hg = 3;
        float ty = vg == 0x10 ? pt + (n.h - pt - pb - total) / 2 : vg == 0x50 ? n.h - pb - total : pt;
        c.save(); c.clipRect(0, 0, n.w, n.h);
        for (int li = 0; li < lines.size(); li++) {
            String ln = lines.get(li); float lw = widths[li];
            float tx = hg == 1 ? pl + (avail - lw) / 2 : hg == 5 ? n.w - pr - lw : pl;
            c.text(ln, tx, ty + n.size * ASCENT + (lineH - n.size * (ASCENT + 0.244f)) / 2, n.size, n.font, col, 0);
            ty += step;
        }
        c.restore();
    }

    /** text width in px for one line */
    public interface Width { float width(String s, float sizePx, int font); }

    /** word-wrap like Android's StaticLayout (greedy, breaks long words), ellipsizing the last line when cut */
    public static List<String> wrap(String t, float size, int font, float maxW, int maxLines, final NCanvas c) {
        return wrap(t, size, font, maxW, maxLines, new Width() { public float width(String s, float z, int b) { return c.textWidth(s, z, b); } });
    }
    public static List<String> wrap(String t, float size, int font, float maxW, int maxLines, Width m) {
        List<String> out = new ArrayList<String>();
        for (String para : t.split("\n", -1)) {
            String line = "";
            for (String word : para.split(" ", -1)) {
                String cand = line.isEmpty() ? word : line + " " + word;
                if (m.width(cand, size, font) <= maxW || line.isEmpty() && m.width(word, size, font) <= maxW) { line = cand; continue; }
                if (!line.isEmpty()) { out.add(line); line = ""; }
                while (m.width(word, size, font) > maxW && word.length() > 1) {   // a word longer than the line: break it
                    int lo = 1, hi = word.length() - 1;   // longest piece that fits, by halving
                    while (lo < hi) { int mid = (lo + hi + 1) >>> 1; if (m.width(word.substring(0, mid), size, font) <= maxW) lo = mid; else hi = mid - 1; }
                    int cut = lo;
                    out.add(word.substring(0, cut)); word = word.substring(cut);
                }
                line = word;
                if (maxLines > 0 && out.size() > maxLines) break;
            }
            out.add(line);
            if (maxLines > 0 && out.size() > maxLines) break;   // past the last line shown: the rest is never measured
        }
        if (out.size() > maxLines && maxLines > 0) {
            List<String> cut = new ArrayList<String>(out.subList(0, maxLines));
            String last = cut.get(maxLines - 1);
            if (m.width(last + "…", size, font) > maxW) {   // longest prefix that fits with the ellipsis, by halving
                int lo = 0, hi = last.length() - 1;
                while (lo < hi) { int mid = (lo + hi + 1) >>> 1; if (m.width(last.substring(0, mid) + "…", size, font) <= maxW) lo = mid; else hi = mid - 1; }
                last = last.substring(0, lo);
            }
            cut.set(maxLines - 1, last + "…");
            return cut;
        }
        return out;
    }

    /** Backend.measureText for any backend: {width, height} in px */
    // TextView measures each label several times (its own wrap and line checks, then again whenever ConstraintLayout or
    // LinearLayout tries another width), and wrapping asks the width of every word prefix: keep the answers (bounded)
    private static final class MKey {
        final String t; final int z, w, l, f; final Width m; final int h;
        MKey(String t, float z, int f, int w, int l, Width m) { this.t = t; this.z = Float.floatToIntBits(z); this.f = f; this.w = w; this.l = l; this.m = m; h = (((t.hashCode() * 31 + this.z) * 31 + w) * 31 + l) * 31 + f; }
        @Override public int hashCode() { return h; }
        @Override public boolean equals(Object o) { if (!(o instanceof MKey)) return false; MKey k = (MKey) o; return k.h == h && k.z == z && k.w == w && k.l == l && k.f == f && k.m == m && k.t.equals(t); }
    }
    private static final java.util.HashMap<MKey, float[]> MEASURED = new java.util.HashMap<MKey, float[]>();
    public static float[] measure(String text, float size, int font, int maxW, int maxLines, Width m) {
        MKey k = new MKey(text, size, font, maxW, maxLines, m);
        float[] r;
        synchronized (MEASURED) { r = MEASURED.get(k); }
        if (r == null) {
            r = measure0(text, size, font, maxW, maxLines, m);
            synchronized (MEASURED) { if (MEASURED.size() >= 4096) MEASURED.clear(); MEASURED.put(k, r); }
        }
        return new float[] { r[0], r[1] };
    }
    private static float[] measure0(String text, float size, int font, int maxW, int maxLines, Width m) {
        if (text.indexOf('\n') < 0 && !text.startsWith(" ")) {   // one line that fits (most labels): one width instead of one per word
            float w = m.width(text, size, font);
            if (w <= maxW) return new float[] { (float) Math.ceil(w), (float) Math.ceil(size * LINE) };
        }
        List<String> lines = wrap(text, size, font, maxW, maxLines, m);
        float w = 0; for (String l : lines) w = Math.max(w, m.width(l, size, font));
        return new float[] { (float) Math.ceil(Math.min(w, maxW)), (float) Math.ceil(lines.size() * size * LINE) };
    }
}
