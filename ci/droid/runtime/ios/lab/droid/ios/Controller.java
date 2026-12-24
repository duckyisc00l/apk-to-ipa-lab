package lab.droid.ios;

import lab.droid.Droid;
import lab.droid.FullScreen;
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

    // ---- hardware keys (a keyboard on the iPhone or iPad, or the Simulator's): to the top activity as Android keys.
    // A text field that has the keyboard takes the keys it uses first; what it passes on comes here.
    @Override public void pressesBegan(NSSet<UIPress> presses, UIPressesEvent event) { if (!keys(presses, true)) super.pressesBegan(presses, event); }
    @Override public void pressesEnded(NSSet<UIPress> presses, UIPressesEvent event) { if (!keys(presses, false)) super.pressesEnded(presses, event); }
    @Override public void pressesCancelled(NSSet<UIPress> presses, UIPressesEvent event) { if (!keys(presses, false)) super.pressesCancelled(presses, event); }
    private final java.util.HashMap<Integer, Long> keyDown = new java.util.HashMap<Integer, Long>();
    private boolean keys(NSSet<UIPress> presses, boolean down) {
        final android.app.Activity a = Droid.top();
        if (a == null) return false;
        boolean took = false;
        for (UIPress p : presses) {
            UIKey k = p.getKey();
            if (k == null) continue;
            final int code = androidKey(k.getKeyCodeRaw());
            if (code == 0) continue;
            long now = android.os.SystemClock.uptimeMillis();
            Long t0 = keyDown.get(code);
            if (down) keyDown.put(code, now); else keyDown.remove(code);
            int meta = meta(k.getModifierFlags());
            final android.view.KeyEvent e = new android.view.KeyEvent(t0 != null ? t0 : now, now,
                    down ? android.view.KeyEvent.ACTION_DOWN : android.view.KeyEvent.ACTION_UP, code, 0, meta, -1, 0, 0);
            final boolean[] r = new boolean[1];
            Droid.guard("key " + code, new Runnable() { public void run() { r[0] = a.dispatchKeyEvent(e); } });
            took |= r[0];
        }
        return took;
    }
    private static int meta(UIKeyModifierFlags f) {
        long v = f == null ? 0 : f.value(); int m = 0;
        if ((v & (1L << 17)) != 0) m |= android.view.KeyEvent.META_SHIFT_ON;
        if ((v & (1L << 18)) != 0) m |= android.view.KeyEvent.META_CTRL_ON;
        if ((v & (1L << 19)) != 0) m |= android.view.KeyEvent.META_ALT_ON;
        if ((v & (1L << 20)) != 0) m |= android.view.KeyEvent.META_META_ON;
        return m;
    }
    /** USB HID keyboard usage to Android's key code (0: not mapped) */
    static int androidKey(long u) {
        if (u >= 0x04 && u <= 0x1D) return (int) (29 + u - 0x04);      // A..Z
        if (u >= 0x1E && u <= 0x26) return (int) (8 + u - 0x1E);       // 1..9
        if (u >= 0x3A && u <= 0x45) return (int) (131 + u - 0x3A);     // F1..F12
        switch ((int) u) {
            case 0x27: return 7;    // 0
            case 0x28: return 66;   // enter
            case 0x29: return 111;  // escape
            case 0x2A: return 67;   // backspace (DEL)
            case 0x2B: return 61;   // tab
            case 0x2C: return 62;   // space
            case 0x2D: return 69;   // minus
            case 0x2E: return 70;   // equals
            case 0x2F: return 71;   // [
            case 0x30: return 72;   // ]
            case 0x31: return 73;   // backslash
            case 0x33: return 74;   // ;
            case 0x34: return 75;   // '
            case 0x35: return 68;   // `
            case 0x36: return 55;   // ,
            case 0x37: return 56;   // .
            case 0x38: return 76;   // /
            case 0x4A: return 122;  // home
            case 0x4B: return 92;   // page up
            case 0x4C: return 112;  // forward delete
            case 0x4D: return 123;  // end
            case 0x4E: return 93;   // page down
            case 0x4F: return 22;   // right
            case 0x50: return 21;   // left
            case 0x51: return 20;   // down
            case 0x52: return 19;   // up
            case 0xE0: return 113;  // left control
            case 0xE1: return 59;   // left shift
            case 0xE2: return 57;   // left alt
            case 0xE3: return 117;  // left command (META_LEFT)
            case 0xE4: return 114;  // right control
            case 0xE5: return 60;   // right shift
            case 0xE6: return 58;   // right alt
            case 0xE7: return 118;  // right command
            default: return 0;
        }
    }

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
            FullScreen.changed = new Runnable() { public void run() { strips(); } };
            Droid.start(be);
            IosWidgets.install(be);   // the app's home screen widgets, drawn for its iPhone widget
            strips();
        } else if (last == null || !last.equalsTo(r)) {
            Droid.screenChanged();
        }
        if (last == null || !last.equalsTo(r))   // where the app sits on this phone (test steps aim taps inside it: ci/sim/run.sh "area app")
            Droid.log("droid: content frame " + Math.round(r.getX()) + "," + Math.round(r.getY()) + " " + Math.round(r.getWidth()) + "x"
                    + Math.round(r.getHeight()) + " of " + Math.round(b.getWidth()) + "x" + Math.round(b.getHeight()) + " points");
        last = r;
    }
    /** what lies beside the app's area: the theme's colours, or black in Android's full-screen mode, where the status bar
     *  goes too. Only on phones with a notch: elsewhere the bar's strip would go with it and the app's area change size */
    private void strips() {
        boolean full = FullScreen.on(); int bar = full ? 0xFF000000 : Droid.statusBarColor();
        getView().setBackgroundColor(full ? UIColor.black() : UIColor.white());
        statusBar.setBackgroundColor(CgCanvas.ui(bar));
        navBar.setBackgroundColor(CgCanvas.ui(full ? 0xFF000000 : Droid.windowBackground()));
        light = brightness(bar) < 0.6; hidden = full && getView().getSafeAreaInsets().getTop() > 30; homeHidden = full;
        setNeedsStatusBarAppearanceUpdate(); setNeedsUpdateOfHomeIndicatorAutoHidden();
    }
    boolean light = true, hidden, homeHidden;
    static double brightness(int c) { return (((c >> 16) & 255) * 0.299 + ((c >> 8) & 255) * 0.587 + (c & 255) * 0.114) / 255; }
    @Override public UIStatusBarStyle getPreferredStatusBarStyle() { return light ? UIStatusBarStyle.LightContent : UIStatusBarStyle.DarkContent; }
    @Override public boolean prefersStatusBarHidden() { return hidden; }
    @Override public boolean prefersHomeIndicatorAutoHidden() { return homeHidden; }

    @Override public UIInterfaceOrientationMask getSupportedInterfaceOrientations() {
        String o = be == null ? "any" : be.orientation;
        if (o.equals("portrait")) return UIInterfaceOrientationMask.Portrait;
        if (o.equals("landscape")) return UIInterfaceOrientationMask.Landscape;
        return UIInterfaceOrientationMask.AllButUpsideDown;
    }
}
