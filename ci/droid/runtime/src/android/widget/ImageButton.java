package android.widget;

import android.content.Context;
import android.util.AttributeSet;
import lab.droid.Attrs;

public class ImageButton extends ImageView {
    public ImageButton(Context c) { this(c, null); }
    public ImageButton(Context c, AttributeSet a) { this(c, a, 0); }
    public ImageButton(Context c, AttributeSet a, int s) { this(c, a, s, 0); }
    public ImageButton(Context c, AttributeSet a, int s, int r) {
        super(c, a, s, r);
        setClickable(true); setFocusable(true);
        if (!(a instanceof Attrs) || !((Attrs) a).has("scaleType")) setScaleType(ScaleType.CENTER_INSIDE);
    }
}
