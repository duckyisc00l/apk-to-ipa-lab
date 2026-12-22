package lab.droid.ios;

import android.view.View;
import java.io.File;
import lab.droid.Droid;
import lab.droid.Widgets;
import org.robovm.apple.coregraphics.*;
import org.robovm.apple.foundation.*;
import org.robovm.apple.uikit.*;
import org.robovm.objc.block.VoidBlock1;
import org.robovm.rt.bro.Bro;
import org.robovm.rt.bro.annotation.Bridge;
import org.robovm.rt.bro.annotation.Library;

/** The app's widgets drawn as pictures for its iPhone widget (lab.droid.Widgets), and WidgetKit told to show them. */
final class IosWidgets implements Widgets.Renderer {
    private final IosBackend be;
    IosWidgets(IosBackend be) { this.be = be; }

    static void install(IosBackend be) {
        if (Widgets.providers().isEmpty()) return;
        Widgets.renderer = new IosWidgets(be);
        Widgets.reload = new Runnable() { public void run() { Reload.reload(); } };
    }

    public boolean render(View root, int wPx, int hPx, File png) {
        final float d = be.density;
        final double w = wPx / d, h = hPx / d;
        INode n = (INode) root.nv();
        final UIView v = n.real();
        // drawn where UIKit draws it for real: in the app's window, out of sight to its left
        UIView host = be.vc.getView();
        final UIView box = new UIView(new CGRect(-w - 200, 0, w, h));
        box.setClipsToBounds(true);
        box.addSubview(v);
        v.setFrame(new CGRect(0, 0, w, h));
        host.addSubview(box);
        try {
            INode.settle();
            box.layoutIfNeeded();
            UIGraphicsImageRendererFormat f = UIGraphicsImageRendererFormat.preferredFormat();
            f.setScale(d); f.setOpaque(false);
            NSData data = new UIGraphicsImageRenderer(new CGSize(w, h), f).toPNG(new VoidBlock1<UIGraphicsImageRendererContext>() {
                public void invoke(UIGraphicsImageRendererContext c) {
                    if (!box.drawViewHierarchy(new CGRect(0, 0, w, h), true)) box.getLayer().render(c.getCGContext());
                }
            });
            if (data == null) return false;
            data.write(png, true);
            return png.isFile();
        } finally {
            v.removeFromSuperview();
            box.removeFromSuperview();
        }
    }

    /** WidgetKit's reloadAllTimelines, from the small Swift library the converter adds (Frameworks/libLabWidgets.dylib) */
    @Library("LabWidgets")
    static final class Reload {
        private static boolean bound, tried;
        static synchronized void reload() {
            if (!tried) {
                tried = true;
                try { Bro.addSearchPath(new File(NSBundle.getMainBundle().getBundlePath(), "Frameworks").getPath()); Bro.bind(Reload.class); bound = true; }
                catch (Throwable t) { Droid.log("droid: widgets: WidgetKit can't be told to reload (" + t + "); iPhone widgets refresh every 15 minutes"); }
            }
            if (bound) try { lab_widgets_reload(); } catch (Throwable t) { Droid.log("droid: widgets reload: " + t); }
        }
        @Bridge(symbol = "lab_widgets_reload", optional = true) private static native void lab_widgets_reload();
    }
}
