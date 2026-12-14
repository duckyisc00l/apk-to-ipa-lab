package android.graphics.drawable;

import android.content.res.Resources;
import android.graphics.*;

/** Nine-patch images (their 1px border is cut off at build time) drawn stretched. */
public class NinePatchDrawable extends BitmapDrawable {
    public NinePatchDrawable(Resources res, Bitmap b, byte[] chunk, Rect padding, String name) { super(res, b); }
    public NinePatchDrawable(Resources res, NinePatch p) { super(res, (Bitmap) null); }
}
