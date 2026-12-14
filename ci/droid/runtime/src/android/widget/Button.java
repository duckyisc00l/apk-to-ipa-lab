package android.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.Gravity;
import lab.droid.*;

public class Button extends TextView {
    public Button(Context c) { this(c, null); }
    public Button(Context c, AttributeSet a) { this(c, a, 0); }
    public Button(Context c, AttributeSet a, int s) { this(c, a, s, 0); }
    public Button(Context c, AttributeSet a, int s, int r) {
        super(c, a, s, r);
        if (!(a instanceof Attrs) || !((Attrs) a).has("background")) lab$defaultBackground(a instanceof Attrs ? (Attrs) a : null);
    }
    /** Material-style button: theme colour (MaterialComponents) or the classic grey */
    void lab$defaultBackground(Attrs a) {
        float d = Droid.res.density();
        String theme = String.valueOf(Droid.res.manifest.get("theme")) + String.valueOf(Droid.res.manifest.get("themeParents"));
        android.graphics.drawable.GradientDrawable g = new android.graphics.drawable.GradientDrawable();
        g.setCornerRadius((theme.contains("Material3") ? 20 : 4) * d);
        boolean material = theme.contains("MaterialComponents") || theme.contains("Material3");
        if (material) {
            g.setColor(Droid.res.colorOf(Droid.res.themeAttr("colorPrimary")));
            if (a == null || !a.has("textColor")) setTextColor(0xFFFFFFFF);
        } else {
            g.setColor(theme.contains("Holo") ? 0xFF555555 : 0xFFD6D7D7);
            if ((a == null || !a.has("textColor")) && theme.contains("Holo")) setTextColor(0xFFFFFFFF);
            else if (a == null || !a.has("textColor")) setTextColor(0xDE000000);
        }
        if (a != null && a.has("backgroundTint")) g.setColor(a.color("backgroundTint", 0));
        setBackground(g);
    }
    @Override protected void lab$defaults() {
        float d = Droid.res.density();
        setPadding(Math.round(16 * d), Math.round(10 * d), Math.round(16 * d), Math.round(10 * d));
        setMinimumHeight(Math.round(48 * d)); setMinimumWidth(Math.round(64 * d));
        setGravity(Gravity.CENTER);
        setAllCaps(true);
        setTypeface(android.graphics.Typeface.DEFAULT_BOLD);
        setClickable(true); setFocusable(true);
    }
    @Override protected String lab$kind() { return "button"; }
    @Override public CharSequence getAccessibilityClassName() { return Button.class.getName(); }
}
