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
        if (w != width) { width = w; Droid.screenChanged(); }
    }

    private void start() {
        started = true; width = getView().getBounds().getWidth();
        try {
            CgCanvas.warmFonts((float) UIScreen.getMainScreen().getScale());
            lab.natives.Lx.start();   // the app's translated native libraries (a keyboard's dictionary code), as the app starts them
            be = new IosBackend(vc, content);
            Ime.start(be, host(), doc());
            Ime.startInput(editorInfo(), false);
            Droid.layoutNow();
            Droid.log("perf: keyboard shown " + (System.nanoTime() - shownAt) / 1000000 + " ms after it was asked for");
        } catch (Throwable t) { Droid.report("keyboard start", t); }
    }

    void viewWillAppear() {
        if (started && Ime.active()) Ime.startInput(editorInfo(), false);
    }
    void viewDidDisappear() {
        if (started) Ime.hidden();
    }
    void textDidChange() {
        if (started) Ime.docChanged(editorInfo());
    }
    void selectionDidChange() {
        if (started) Ime.docChanged(null);
    }
    void didReceiveMemoryWarning() {
        Droid.lifecycle("lowmemory");
        IosBackend.trimImages();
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
