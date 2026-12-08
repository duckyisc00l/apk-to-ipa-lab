package lab.droid.ios;

import lab.droid.Bg;
import org.robovm.apple.uikit.UIColor;
import org.robovm.apple.uikit.UIView;

/** Backgrounds for views that can't paint under their content (scroll views): colour, corners and border on the layer. */
final class CALayerHelper {
    private CALayerHelper() {}
    static void apply(UIView v, Bg bg, float d) {
        if (bg == null) { v.setBackgroundColor(UIColor.clear()); v.getLayer().setCornerRadius(0); v.getLayer().setBorderWidth(0); return; }
        v.setBackgroundColor((bg.color >>> 24) == 0 ? UIColor.clear() : CgCanvas.ui(bg.color));
        v.getLayer().setCornerRadius(bg.radius / d);
        v.getLayer().setBorderWidth(bg.strokeWidth / d);
        if (bg.strokeWidth > 0) v.getLayer().setBorderColor(CgCanvas.ui(bg.strokeColor).getCGColor());
    }
}
