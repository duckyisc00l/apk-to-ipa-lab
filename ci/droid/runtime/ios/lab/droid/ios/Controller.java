package lab.droid.ios;

import lab.droid.Droid;
import org.robovm.apple.coregraphics.*;
import org.robovm.apple.foundation.*;
import org.robovm.objc.block.*;
import org.robovm.apple.uikit.*;

/**
 * Hosts the Android screen. The app fills the whole screen edge to edge; the area under the notch / status bar is
 * painted in the theme's status-bar colour (as on Android) and the Android content sits inside the safe area, so nothing
 * is hidden by the notch or the home bar. A swipe from the left edge is Android's Back.
 */
final class Controller extends UIViewController {
    final UIView content = new UIView();
    final UIView statusBar = new UIView(), navBar = new UIView();
    IosBackend be; boolean started; CGRect last;

    @Override public void viewDidLoad() {
        super.viewDidLoad();
        UIView v = getView();
        v.setBackgroundColor(UIColor.white());
        v.addSubview(statusBar); v.addSubview(navBar); v.addSubview(content);
        content.setClipsToBounds(true);
        // Android's Back: a swipe in from the left edge. A pan recogniser on the whole screen sees touches before the
        // app's views, so it wins even over views that take every touch (games, drawing views); it only starts for drags
        // that begin within 24 points of the left edge and go right.
        final UIPanGestureRecognizer edge = new UIPanGestureRecognizer(new UIGestureRecognizer.OnGestureListener() {
            @Override public void onGesture(UIGestureRecognizer g) {
                if (g.getState() != UIGestureRecognizerState.Ended) return;
                CGPoint t = ((UIPanGestureRecognizer) g).getTranslation(getView());
                if (t.getX() > 60 && Math.abs(t.getY()) < t.getX() && be != null && be.back != null) be.guard(be.back);
            }
        });
        edge.setDelegate(new UIGestureRecognizerDelegateAdapter() {
            @Override public boolean shouldBegin(UIGestureRecognizer g) {
                UIPanGestureRecognizer p = (UIPanGestureRecognizer) g;
                CGPoint at = p.getLocationInView(getView()), t = p.getTranslation(getView());
                double startX = at.getX() - t.getX() - getView().getSafeAreaInsets().getLeft();
                return startX < 24 && t.getX() > Math.abs(t.getY());
            }
        });
        edge.setCancelsTouchesInView(true);
        v.addGestureRecognizer(edge);
        // the keyboard: lift the content so the focused field stays visible (Android's adjustResize)
        UIWindow.Notifications.observeKeyboardWillChangeFrame(new VoidBlock1<UIKeyboardAnimation>() {
            public void invoke(UIKeyboardAnimation a) { keyboard = Math.max(0, (float) (getView().getBounds().getHeight() - a.getEndFrame().getY())); layout(); }
        });
    }
    float keyboard;

    @Override public void viewDidLayoutSubviews() { super.viewDidLayoutSubviews(); layout(); }
    @Override public void viewSafeAreaInsetsDidChange() { super.viewSafeAreaInsetsDidChange(); layout(); }

    void layout() {
        UIView v = getView(); CGRect b = v.getBounds(); UIEdgeInsets s = v.getSafeAreaInsets();
        double top = s.getTop(), bottom = Math.max(s.getBottom(), keyboard), left = s.getLeft(), right = s.getRight();
        statusBar.setFrame(new CGRect(0, 0, b.getWidth(), top));
        navBar.setFrame(new CGRect(0, b.getHeight() - s.getBottom(), b.getWidth(), s.getBottom()));
        CGRect r = new CGRect(left, top, b.getWidth() - left - right, b.getHeight() - top - bottom);
        content.setFrame(r);
        if (!started) {
            started = true;
            be = new IosBackend(this, content);
            Droid.start(be);
            IosWidgets.install(be);   // the app's home screen widgets, drawn for its iPhone widget
            int bar = Droid.statusBarColor();
            statusBar.setBackgroundColor(CgCanvas.ui(bar));
            navBar.setBackgroundColor(CgCanvas.ui(Droid.windowBackground()));
            light = brightness(bar) < 0.6;
            setNeedsStatusBarAppearanceUpdate();
        } else if (last == null || !last.equalsTo(r)) {
            Droid.screenChanged();
        }
        if (last == null || !last.equalsTo(r))   // where the app sits on this phone (test steps aim taps inside it: ci/sim/run.sh "area app")
            Droid.log("droid: content frame " + Math.round(r.getX()) + "," + Math.round(r.getY()) + " " + Math.round(r.getWidth()) + "x"
                    + Math.round(r.getHeight()) + " of " + Math.round(b.getWidth()) + "x" + Math.round(b.getHeight()) + " points");
        last = r;
    }
    boolean light = true;
    static double brightness(int c) { return (((c >> 16) & 255) * 0.299 + ((c >> 8) & 255) * 0.587 + (c & 255) * 0.114) / 255; }
    @Override public UIStatusBarStyle getPreferredStatusBarStyle() { return light ? UIStatusBarStyle.LightContent : UIStatusBarStyle.DarkContent; }
    @Override public boolean prefersHomeIndicatorAutoHidden() { return false; }

    @Override public UIInterfaceOrientationMask getSupportedInterfaceOrientations() {
        String o = be == null ? "any" : be.orientation;
        if (o.equals("portrait")) return UIInterfaceOrientationMask.Portrait;
        if (o.equals("landscape")) return UIInterfaceOrientationMask.Landscape;
        return UIInterfaceOrientationMask.AllButUpsideDown;
    }
}
