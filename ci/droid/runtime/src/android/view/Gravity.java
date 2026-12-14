package android.view;

import android.graphics.Rect;

public class Gravity {
    public static final int NO_GRAVITY = 0, AXIS_SPECIFIED = 1, AXIS_PULL_BEFORE = 2, AXIS_PULL_AFTER = 4, AXIS_CLIP = 8, AXIS_X_SHIFT = 0, AXIS_Y_SHIFT = 4;
    public static final int TOP = 48, BOTTOM = 80, LEFT = 3, RIGHT = 5, CENTER_VERTICAL = 16, FILL_VERTICAL = 112, CENTER_HORIZONTAL = 1, FILL_HORIZONTAL = 7,
            CENTER = 17, FILL = 119, CLIP_VERTICAL = 128, CLIP_HORIZONTAL = 8, RELATIVE_LAYOUT_DIRECTION = 0x00800000,
            HORIZONTAL_GRAVITY_MASK = 7, VERTICAL_GRAVITY_MASK = 112, DISPLAY_CLIP_VERTICAL = 0x10000000, DISPLAY_CLIP_HORIZONTAL = 0x01000000,
            START = RELATIVE_LAYOUT_DIRECTION | LEFT, END = RELATIVE_LAYOUT_DIRECTION | RIGHT, RELATIVE_HORIZONTAL_GRAVITY_MASK = START | END;

    public static int getAbsoluteGravity(int gravity, int layoutDirection) { return gravity & ~RELATIVE_LAYOUT_DIRECTION; }
    public static boolean isVertical(int g) { return g > 0 && (g & VERTICAL_GRAVITY_MASK) != 0; }
    public static boolean isHorizontal(int g) { return g > 0 && (g & RELATIVE_HORIZONTAL_GRAVITY_MASK) != 0; }
    public static void apply(int gravity, int w, int h, Rect container, Rect outRect) { apply(gravity, w, h, container, 0, 0, outRect); }
    public static void apply(int gravity, int w, int h, Rect container, Rect outRect, int layoutDirection) { apply(gravity, w, h, container, outRect); }
    public static void apply(int gravity, int w, int h, Rect c, int xAdj, int yAdj, Rect out) {
        int hg = gravity & HORIZONTAL_GRAVITY_MASK, vg = gravity & VERTICAL_GRAVITY_MASK;
        if (hg == CENTER_HORIZONTAL) { out.left = c.left + (c.right - c.left - w) / 2 + xAdj; out.right = out.left + w; }
        else if (hg == RIGHT) { out.right = c.right - xAdj; out.left = out.right - w; }
        else if (hg == FILL_HORIZONTAL) { out.left = c.left; out.right = c.right; }
        else { out.left = c.left + xAdj; out.right = out.left + w; }
        if (vg == CENTER_VERTICAL) { out.top = c.top + (c.bottom - c.top - h) / 2 + yAdj; out.bottom = out.top + h; }
        else if (vg == BOTTOM) { out.bottom = c.bottom - yAdj; out.top = out.bottom - h; }
        else if (vg == FILL_VERTICAL) { out.top = c.top; out.bottom = c.bottom; }
        else { out.top = c.top + yAdj; out.bottom = out.top + h; }
    }
    public static String toString(int g) { return "Gravity(" + g + ")"; }

    /** "center_vertical|end", "0x11" or "17" -> flags */
    public static int lab$parse(String s, int def) {
        if (s == null) return def;
        s = s.trim();
        if (s.length() > 0 && (Character.isDigit(s.charAt(0)) || s.startsWith("-"))) return lab.droid.Res.parseInt(s);
        int g = 0;
        for (String p : s.split("\\|")) {
            p = p.trim();
            if (p.equals("top")) g |= TOP; else if (p.equals("bottom")) g |= BOTTOM; else if (p.equals("left")) g |= LEFT; else if (p.equals("right")) g |= RIGHT;
            else if (p.equals("start")) g |= START; else if (p.equals("end")) g |= END; else if (p.equals("center")) g |= CENTER;
            else if (p.equals("center_vertical")) g |= CENTER_VERTICAL; else if (p.equals("center_horizontal")) g |= CENTER_HORIZONTAL;
            else if (p.equals("fill")) g |= FILL; else if (p.equals("fill_vertical")) g |= FILL_VERTICAL; else if (p.equals("fill_horizontal")) g |= FILL_HORIZONTAL;
        }
        return g;
    }
}
