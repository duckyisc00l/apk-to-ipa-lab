package lab.droid;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PixelFormat;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;

/**
 * Android's own icons (@android:drawable/ic_media_play, ic_menu_search, ic_dialog_alert, star_on and the like) are in
 * the phone's system image, not in the app. These are simple drawn stand-ins on Android's 24-unit grid, tinted like any icon.
 */
public final class Glyph extends Drawable {
    private final String mName;
    private final int mSize;
    private int mColor;
    private final Paint mPaint = new Paint(Paint.ANTI_ALIAS_FLAG);

    private Glyph(String name, int sizeDp, int color) { mName = name; mSize = Math.round(sizeDp * Droid.res.density()); mColor = color; }

    /** a stand-in for an @android:drawable name, or null when there is none */
    public static Drawable forName(String name) {
        if (name == null) return null;
        if (name.startsWith("ic_menu_") || name.equals("ic_search_category_default")) {
            String k = name.replace("ic_menu_", "");
            if (k.equals("search") || name.equals("ic_search_category_default")) return g("search");
            if (k.equals("close_clear_cancel")) return g("close");
            if (k.equals("add")) return g("add");
            if (k.equals("delete")) return g("delete");
            if (k.equals("edit")) return g("edit");
            if (k.equals("share")) return g("share");
            if (k.equals("more") || k.equals("moreoverflow") || k.startsWith("moreoverflow")) return g("more");
            if (k.equals("preferences") || k.equals("manage")) return g("settings");
            if (k.equals("info_details") || k.equals("help")) return g("info");
            if (k.equals("send")) return g("send");
            if (k.equals("save")) return g("save");
            if (k.equals("revert") || k.equals("rotate") || k.equals("refresh")) return g("refresh");
            if (k.equals("sort_by_size") || k.equals("sort_alphabetically")) return g("sort");
            if (k.equals("view")) return g("view");
            return null;
        }
        switch (name) {
            case "ic_media_play": return g("play");
            case "ic_media_pause": return g("pause");
            case "ic_media_next": return g("next");
            case "ic_media_previous": return g("previous");
            case "ic_media_ff": return g("ff");
            case "ic_media_rew": return g("rew");
            case "ic_delete": return g("close");
            case "ic_input_add": return g("add");
            case "ic_input_delete": return g("delete");
            case "ic_dialog_alert": return new Glyph("alert", 24, 0xFFF9A825);
            case "ic_dialog_info": return new Glyph("info", 24, 0xFF1E88E5);
            case "ic_dialog_email": return g("send");
            case "ic_dialog_dialer": return g("more");
            case "ic_lock_idle_alarm": return g("refresh");
            case "star_on": case "star_big_on": case "btn_star_big_on": return new Glyph("star_on", 24, 0xFFFFB300);
            case "star_off": case "star_big_off": case "btn_star_big_off": return g("star_off");
            case "btn_star": { StateListDrawable s = new StateListDrawable(); s.addState(new int[] { 0x010100a0 }, forName("star_on")); s.addState(new int[0], forName("star_off")); return s; }
            case "arrow_down_float": return new Glyph("down", 16, 0xFF757575);
            case "arrow_up_float": return new Glyph("up", 16, 0xFF757575);
            case "checkbox_on_background": return new Glyph("check_on", 24, Droid.accent());
            case "checkbox_off_background": return g("check_off");
            case "radiobutton_on_background": return new Glyph("radio_on", 24, Droid.accent());
            case "radiobutton_off_background": return g("radio_off");
            case "ic_notification_overlay": return null;
        }
        return null;
    }
    /** a theme attribute the theme leaves unset (an app on the platform theme asking for ?android:attr/...) */
    public static Drawable forAttr(String attr) {
        if (attr == null) return null;
        if (attr.equals("homeAsUpIndicator")) return new Glyph("up_arrow", 24, 0xFF212121);
        if (attr.equals("listChoiceIndicatorSingle")) return checked("radio_on", "radio_off");
        if (attr.equals("listChoiceIndicatorMultiple")) return checked("check_on", "check_off");
        if (attr.equals("actionModeCloseDrawable")) return g("close");
        if (attr.equals("actionModeShareDrawable")) return g("share");
        if (attr.equals("searchIcon") || attr.equals("actionModeFindDrawable")) return g("search");
        return null;
    }
    private static Drawable checked(String on, String off) {
        StateListDrawable s = new StateListDrawable();
        s.addState(new int[] { 0x010100a0 }, new Glyph(on, 24, Droid.accent()));   // state_checked
        s.addState(new int[0], g(off));
        return s;
    }
    private static Glyph g(String n) { return new Glyph(n, 24, 0xFF757575); }

    @Override public int getIntrinsicWidth() { return mSize; }
    @Override public int getIntrinsicHeight() { return mSize; }
    @Override public void setTint(int t) { super.setTint(t); mColor = t; invalidateSelf(); }
    @Override public void setAlpha(int a) { mPaint.setAlpha(a); }
    @Override public void setColorFilter(ColorFilter f) {}
    @Override public int getOpacity() { return PixelFormat.TRANSLUCENT; }

    // ---- drawing on a 24 by 24 grid ----
    private float s, ox, oy;
    private float x(float v) { return ox + v * s; }
    private float y(float v) { return oy + v * s; }
    private void fill() { mPaint.setStyle(Paint.Style.FILL); mPaint.setColor(mColor); }
    private void stroke(float w) { mPaint.setStyle(Paint.Style.STROKE); mPaint.setColor(mColor); mPaint.setStrokeWidth(w * s); mPaint.setStrokeCap(Paint.Cap.ROUND); mPaint.setStrokeJoin(Paint.Join.ROUND); }
    private void poly(Canvas c, float... p) { Path path = new Path(); path.moveTo(x(p[0]), y(p[1])); for (int i = 2; i + 1 < p.length; i += 2) path.lineTo(x(p[i]), y(p[i + 1])); path.close(); c.drawPath(path, mPaint); }
    private void rect(Canvas c, float l, float t, float r, float b) { c.drawRect(x(l), y(t), x(r), y(b), mPaint); }
    private void line(Canvas c, float x1, float y1, float x2, float y2) { c.drawLine(x(x1), y(y1), x(x2), y(y2), mPaint); }
    private void circle(Canvas c, float cx, float cy, float r) { c.drawCircle(x(cx), y(cy), r * s, mPaint); }
    private void star(Canvas c) {
        float[] p = new float[20];
        for (int i = 0; i < 10; i++) { double a = -Math.PI / 2 + i * Math.PI / 5; float r = i % 2 == 0 ? 9.5f : 4f; p[2 * i] = 12 + (float) (r * Math.cos(a)); p[2 * i + 1] = 12.8f + (float) (r * Math.sin(a)); }
        poly(c, p);
    }

    @Override public void draw(Canvas c) {
        Rect b = getBounds();
        float side = Math.min(b.width(), b.height());
        if (side <= 0) return;
        s = side / 24f; ox = b.left + (b.width() - side) / 2f; oy = b.top + (b.height() - side) / 2f;
        switch (mName) {
            case "play": fill(); poly(c, 8, 5, 19, 12, 8, 19); break;
            case "pause": fill(); rect(c, 6, 5, 10, 19); rect(c, 14, 5, 18, 19); break;
            case "next": fill(); poly(c, 6, 6, 14.5f, 12, 6, 18); rect(c, 16, 6, 18, 18); break;
            case "previous": fill(); rect(c, 6, 6, 8, 18); poly(c, 18, 6, 9.5f, 12, 18, 18); break;
            case "ff": fill(); poly(c, 3, 6, 11.5f, 12, 3, 18); poly(c, 12.5f, 6, 21, 12, 12.5f, 18); break;
            case "rew": fill(); poly(c, 11.5f, 6, 3, 12, 11.5f, 18); poly(c, 21, 6, 12.5f, 12, 21, 18); break;
            case "search": stroke(2); circle(c, 10, 10, 5.5f); stroke(2.5f); line(c, 14.2f, 14.2f, 20, 20); break;
            case "close": stroke(2); line(c, 6, 6, 18, 18); line(c, 18, 6, 6, 18); break;
            case "add": stroke(2); line(c, 12, 5, 12, 19); line(c, 5, 12, 19, 12); break;
            case "delete": fill(); rect(c, 7, 8, 17, 20); rect(c, 5, 5, 19, 7); rect(c, 9.5f, 3, 14.5f, 5); break;
            case "edit": fill(); poly(c, 4, 17, 14.5f, 6.5f, 17.5f, 9.5f, 7, 20, 4, 20); poly(c, 15.7f, 5.3f, 17, 4, 20, 7, 18.7f, 8.3f); break;
            case "share": fill(); circle(c, 18, 5, 3); circle(c, 6, 12, 3); circle(c, 18, 19, 3); stroke(1.6f); line(c, 6, 12, 18, 5); line(c, 6, 12, 18, 19); break;
            case "more": fill(); circle(c, 12, 5.5f, 2); circle(c, 12, 12, 2); circle(c, 12, 18.5f, 2); break;
            case "settings": stroke(2.6f); circle(c, 12, 12, 5.5f); stroke(2.4f);
                for (int i = 0; i < 8; i++) { double a = i * Math.PI / 4; line(c, 12 + (float) (7.5 * Math.cos(a)), 12 + (float) (7.5 * Math.sin(a)), 12 + (float) (9.5 * Math.cos(a)), 12 + (float) (9.5 * Math.sin(a))); }
                break;
            case "info": stroke(2); circle(c, 12, 12, 9); line(c, 12, 11, 12, 17); fill(); circle(c, 12, 7.5f, 1.3f); break;
            case "alert": stroke(2); poly(c, 12, 3, 22, 20.5f, 2, 20.5f); line(c, 12, 9.5f, 12, 14); fill(); circle(c, 12, 17.3f, 1.2f); break;
            case "send": fill(); poly(c, 3, 20, 21, 12, 3, 4, 3, 10, 15, 12, 3, 14); break;
            case "save": stroke(2); poly(c, 4, 4, 17, 4, 20, 7, 20, 20, 4, 20); fill(); rect(c, 7, 4, 15, 9); circle(c, 12, 15, 2.2f); break;
            case "refresh": stroke(2); {
                Path p = new Path(); boolean first = true;
                for (int i = 0; i <= 20; i++) { double a = Math.toRadians(-60 + i * 15); float px = x(12 + (float) (7 * Math.cos(a))), py = y(12 + (float) (7 * Math.sin(a))); if (first) { p.moveTo(px, py); first = false; } else p.lineTo(px, py); }
                c.drawPath(p, mPaint); fill(); poly(c, 14, 3.5f, 19.5f, 3.5f, 19.5f, 9); }
                break;
            case "sort": stroke(2); line(c, 4, 7, 20, 7); line(c, 4, 12, 15, 12); line(c, 4, 17, 10, 17); break;
            case "view": stroke(2); poly(c, 2, 12, 7, 6.5f, 12, 5, 17, 6.5f, 22, 12, 17, 17.5f, 12, 19, 7, 17.5f); fill(); circle(c, 12, 12, 3); break;
            case "star_on": fill(); star(c); break;
            case "star_off": stroke(1.6f); star(c); break;
            case "down": fill(); poly(c, 6, 9, 18, 9, 12, 16); break;
            case "up": fill(); poly(c, 6, 15, 18, 15, 12, 8); break;
            case "up_arrow": stroke(2); line(c, 20, 12, 4.5f, 12); line(c, 11, 5, 4, 12); line(c, 11, 19, 4, 12); break;
            case "check_on": fill(); rect(c, 3, 3, 21, 21); mPaint.setColor(0xFFFFFFFF); mPaint.setStyle(Paint.Style.STROKE); mPaint.setStrokeWidth(2.2f * s); line(c, 7, 12.5f, 10.5f, 16); line(c, 10.5f, 16, 17.5f, 8.5f); break;
            case "check_off": stroke(2); rect(c, 4, 4, 20, 20); break;
            case "radio_on": stroke(2); circle(c, 12, 12, 8.5f); fill(); circle(c, 12, 12, 5); break;
            case "radio_off": stroke(2); circle(c, 12, 12, 8.5f); break;
        }
    }
}
