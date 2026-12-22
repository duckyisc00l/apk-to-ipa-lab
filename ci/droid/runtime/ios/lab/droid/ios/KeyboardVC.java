package lab.droid.ios;

import android.view.inputmethod.EditorInfo;
import lab.droid.Droid;
import lab.droid.Ime;
import org.robovm.apple.coregraphics.CGRect;
import org.robovm.apple.foundation.*;
import org.robovm.apple.uikit.*;

/**
 * The keyboard extension (Info.plist NSExtensionPrincipalClass LabKeyboard): the Android keyboard app's input view fills
 * the keyboard area, and what it types goes into the field through the text document proxy. iOS makes LabKeyboard, a
 * small Swift UIInputViewController (libLabExt.dylib, ci/droid/appex.py), which hands its events here (Ext.hook).
 */
final class KeyboardVC {
    final UIInputViewController vc;
    KeyboardVC(UIInputViewController vc) { this.vc = vc; }
    private UIView content;
    private IosBackend be;
    private NSLayoutConstraint height;
    private boolean started, warned;
    private double width;
    private long shownAt;

    // what the view controller does, sent from Swift; the Swift class has already called UIKit's own
    UIView getView() { return vc.getView(); }
    UITextDocumentProxy getTextDocumentProxy() { return vc.getTextDocumentProxy(); }

    void viewDidLoad() {
        shownAt = System.nanoTime();
        UIView v = getView();
        content = new UIView(v.getBounds());
        content.setAutoresizingMask(UIViewAutoresizing.with(UIViewAutoresizing.FlexibleWidth, UIViewAutoresizing.FlexibleHeight));
        content.setClipsToBounds(true);
        v.addSubview(content);
    }

    void viewDidLayoutSubviews() {
        double w = getView().getBounds().getWidth();
        if (w <= 0) return;
        if (!started) { start(); return; }
        if (w != width && mine()) { width = w; Droid.screenChanged(); }
    }

    /** the view controller showing the keyboard now (iOS can make the next one before the last has gone) */
    private static KeyboardVC current;
    private static IosBackend shared;
    private boolean mine() { return current == this; }

    private void start() {
        started = true; width = getView().getBounds().getWidth();
        current = this;
        if (shared != null && Ime.active()) {   // the app already runs in this process: it moves into this view controller
            try {
                shared.rehost(vc, content); be = shared;
                Ime.rehost(host(), doc());
                Ime.startInput(editorInfo(), false);
                Droid.screenChanged();
                Droid.log("perf: keyboard shown " + (System.nanoTime() - shownAt) / 1000000 + " ms after it was asked for (app already running)");
                if (Droid.perf) be.post(new Runnable() { public void run() { look("again"); } }, 3000);
            } catch (Throwable t) { Droid.report("keyboard again", t); }
            return;
        }
        try {
            CgCanvas.warmFonts((float) UIScreen.getMainScreen().getScale());
            lab.natives.Lx.start();   // the app's translated native libraries (a keyboard's dictionary code), as the app starts them
            be = shared = new IosBackend(vc, content);
            Ime.start(be, host(), doc());
            Ime.startInput(editorInfo(), false);
            Droid.layoutNow();
            Droid.log("perf: keyboard shown " + (System.nanoTime() - shownAt) / 1000000 + " ms after it was asked for");
            // start-up's garbage (the app's resources read, its views made) goes before iOS counts the keyboard's memory
            be.post(new Runnable() { public void run() { System.gc(); } }, 1500);
            if (Droid.perf) be.post(new Runnable() { public void run() { look("start"); } }, 3000);
        } catch (Throwable t) { Droid.report("keyboard start", t); }
    }

    void viewWillAppear() {
        if (!started) return;
        if (!mine()) { started = false; viewDidLayoutSubviews(); return; }   // an older view controller shown again: take the app back
        lab.droid.Prefs.reloadChanged();   // settings the app changed while the keyboard was away
        if (Ime.active()) Ime.startInput(editorInfo(), false);
    }
    void viewDidDisappear() {
        if (started && mine()) Ime.hidden();
    }
    void textDidChange() {
        if (started && mine()) Ime.docChanged(editorInfo());
    }
    void selectionDidChange() {
        if (started && mine()) Ime.docChanged(null);
    }
    void didReceiveMemoryWarning() {
        Droid.lifecycle("lowmemory");
        IosBackend.trimImages();
    }

    /** what the keyboard area holds (views, sizes, drawn layers), and a picture of it beside the widget pictures, for the
     *  Simulator test to read: the extension's screen can't be looked at from outside the way the app's can */
    private void look(String when) {
        try {
            StringBuilder b = new StringBuilder();
            walk(getView(), 0, b, new int[] { 0 });
            Droid.log("droid: keyboard look " + when + ": " + b);
            Droid.log("droid: keyboard views " + when + ": " + lab.droid.DrawCount.tree(Droid.screen, 0));
            final android.view.View leaf = biggestLeaf(Droid.screen);
            if (leaf != null) {
                lab.droid.NView nv = leaf.nv();
                String kind = nv instanceof INode ? ((INode) nv).kind : String.valueOf(nv);
                Droid.log("droid: keyboard leaf " + leaf.getClass().getName() + " kind " + kind + (nv instanceof INode ? " ownerDraws " + ((INode) nv).ownerDraws + " visible " + ((INode) nv).visible + " size " + ((INode) nv).w + "x" + ((INode) nv).h : ""));
                final float dd = (float) UIScreen.getMainScreen().getScale();
                final int lw = leaf.getWidth(), lh = leaf.getHeight();
                if (lw > 0 && lh > 0) {
                    UIGraphicsImageRendererFormat f2 = UIGraphicsImageRendererFormat.preferredFormat(); f2.setScale(dd);
                    NSData p2 = new UIGraphicsImageRenderer(new org.robovm.apple.coregraphics.CGSize(lw / dd, lh / dd), f2).toPNG(new org.robovm.objc.block.VoidBlock1<UIGraphicsImageRendererContext>() {
                        public void invoke(UIGraphicsImageRendererContext c) {
                            try {
                                CgCanvas cg = new CgCanvas(c.getCGContext(), dd);
                                try { cg.text("Hello", 20, 60, 40, 0, 0xFFFF0000, 0); } catch (Throwable t) { Droid.report("keyboard look text", t); }
                                leaf.lab$drawNative(cg);
                            } catch (Throwable t) { Droid.report("keyboard look draw", t); }
                        }
                    });
                    java.io.File d2 = new java.io.File(Ext.dataDir().getParentFile(), "droid-widgets");
                    if (p2 != null) p2.write(new java.io.File(d2, "keyboard-direct-" + when + ".png"), true);
                }
            }
            final UIView v = getView(); final double w = v.getBounds().getWidth(), h = v.getBounds().getHeight();
            if (w <= 0 || h <= 0) return;
            UIGraphicsImageRendererFormat f = UIGraphicsImageRendererFormat.preferredFormat();
            NSData png = new UIGraphicsImageRenderer(new org.robovm.apple.coregraphics.CGSize(w, h), f).toPNG(new org.robovm.objc.block.VoidBlock1<UIGraphicsImageRendererContext>() {
                public void invoke(UIGraphicsImageRendererContext c) { if (!v.drawViewHierarchy(v.getBounds(), true)) v.getLayer().render(c.getCGContext()); }
            });
            java.io.File d = new java.io.File(Ext.dataDir().getParentFile(), "droid-widgets"); d.mkdirs();
            if (png != null) png.write(new java.io.File(d, "keyboard-" + when + ".png"), true);
        } catch (Throwable t) { Droid.log("droid: keyboard look: " + t); }
    }
    private static android.view.View biggestLeaf(android.view.View v) {
        if (!(v instanceof android.view.ViewGroup)) return v.getWidth() > 0 && v.getHeight() > 0 ? v : null;
        android.view.ViewGroup g = (android.view.ViewGroup) v; android.view.View best = null;
        for (int i = 0; i < g.getChildCount(); i++) { android.view.View c = biggestLeaf(g.getChildAt(i)); if (c != null && (best == null || (long) c.getWidth() * c.getHeight() > (long) best.getWidth() * best.getHeight())) best = c; }
        return best;
    }
    private static void walk(UIView v, int depth, StringBuilder b, int[] n) {
        if (n[0]++ > 60 || depth > 14) return;
        CGRect r = v.getFrame();
        b.append(" | ").append(depth).append(':').append(v.getClass().getSimpleName())
         .append(' ').append((int) r.getX()).append(',').append((int) r.getY()).append(' ').append((int) r.getWidth()).append('x').append((int) r.getHeight());
        if (v.isHidden()) b.append(" hidden"); if (v.getAlpha() < 1) b.append(" a=").append(v.getAlpha());
        if (v.getLayer().getContents() != null) b.append(" drawn");
        if (v instanceof INode.Paint) { INode in = ((INode.Paint) v).n;
            b.append(" [").append(in.owner == null ? in.kind : in.owner.getClass().getName().replaceAll(".*\\.", ""));
            if (in.bg != null) b.append(" bg #").append(Integer.toHexString(in.bg.color)).append(in.bg.image != null ? " img" : "");
            b.append(']'); }
        try { org.robovm.apple.coregraphics.CGColor c = v.getLayer().getBackgroundColor(); if (c != null && c.getAlpha() > 0) b.append(" layerbg"); } catch (Throwable t) { }
        for (UIView c : v.getSubviews()) walk(c, depth + 1, b, n);
    }

    private UITextDocumentProxy proxy() { return getTextDocumentProxy(); }

    /** the field's kind, from its text traits */
    EditorInfo editorInfo() {
        UITextDocumentProxy p = proxy();
        String id = null;
        try { NSUUID u = p.getDocumentIdentifier(); if (u != null) id = u.asString(); } catch (Throwable t) { /* before iOS 11 */ }
        int kt = 0, rk = 0, ac = 2, co = 0; boolean secure = false;
        try { kt = (int) p.getKeyboardType().value(); } catch (Throwable t) { }
        try { rk = (int) p.getReturnKeyType().value(); } catch (Throwable t) { }
        try { ac = (int) p.getAutocapitalizationType().value(); } catch (Throwable t) { }
        try { co = (int) p.getAutocorrectionType().value(); } catch (Throwable t) { }
        try { secure = p.isSecureTextEntry(); } catch (Throwable t) { }
        return Ime.editorInfo(kt, rk, secure, ac, co, id, p.getDocumentContextBeforeInput(), sel(p), p.getDocumentContextAfterInput());
    }
    private static String sel(UITextDocumentProxy p) { try { return p.getSelectedText(); } catch (Throwable t) { return null; } }

    private Ime.Doc doc() { return new Ime.Doc() {
        public String before() { return proxy().getDocumentContextBeforeInput(); }
        public String after() { return proxy().getDocumentContextAfterInput(); }
        public String selected() { return sel(proxy()); }
        public void insert(String s) { proxy().insertText(s); }
        public void deleteBackward() { proxy().deleteBackward(); }
        public void move(int offset) { if (offset != 0) proxy().adjustTextPosition(offset); }
        public String id() { try { NSUUID u = proxy().getDocumentIdentifier(); return u == null ? null : u.asString(); } catch (Throwable t) { return null; } }
    }; }

    private Ime.Host host() { return new Ime.Host() {
        public void setHeight(int px) {
            double pts = px / UIScreen.getMainScreen().getScale();
            UIView v = getView();
            if (height == null) {
                height = v.getHeightAnchor().equalTo(pts);
                height.setPriority(999);   // below the system's own limits, so a rotation never breaks the layout
                height.setActive(true);
            } else height.setConstant(pts);
            Droid.log("droid: keyboard height " + Math.round(pts) + " points");
        }
        public void hide() { vc.dismissKeyboard(); }
        public void next() { vc.advanceToNextInputMode(); }
        public boolean offersSwitch() { try { return vc.needsInputModeSwitchKey(); } catch (Throwable t) { return true; } }
        public void click() { UIDevice.getCurrentDevice().playInputClick(); }
    }; }
}
