package lab.droid.ios;

import android.view.View;
import lab.droid.*;
import org.robovm.apple.coregraphics.*;
import org.robovm.apple.foundation.*;
import org.robovm.objc.block.*;
import org.robovm.apple.uikit.*;

/**
 * One Android view on iPhone: a UIView that paints itself with the shared {@link Painter} (so it looks like Android, not
 * like iOS), takes taps the Android way, and for scroll views and text fields uses UIKit's own scrolling and keyboard.
 */
final class INode extends Node {
    final IosBackend be; final UIView view; final UIView content;  // content: where children go (the scroll view itself for scrolls)
    UITextField field; UITextView area;
    IWeb web;   // kind "web": a WKWebView filling the view
    boolean pressed;

    INode(IosBackend be, String kind, View owner) {
        super(kind, owner);
        this.be = be;
        if (isScroll()) {
            Scroll s = new Scroll(this); view = s; content = s;
            s.setShowsHorizontalScrollIndicator(kind.equals("hscroll")); s.setShowsVerticalScrollIndicator(kind.equals("scroll"));
            s.setDelaysContentTouches(false); s.setCanCancelContentTouches(true);
            s.setContentInsetAdjustmentBehavior(UIScrollViewContentInsetAdjustmentBehavior.Never);
        } else { view = new Paint(this); content = view; }
        view.setOpaque(false);   // a new UIView has no background colour and does not clip already: no calls for those
        view.setContentMode(UIViewContentMode.Redraw);
        view.setMultipleTouchEnabled(true);
        if (kind.equals("web")) web = new IWeb(be, view);
        // a text box is painted like a label until it is first tapped; only then does it get UIKit's text field.
        // The first UITextField put on screen makes UIKit load its text input system, which took 2 to 9 s on the
        // lab's Simulator while opening a screen with a search box (AntennaPod's Add podcast); on a tap the keyboard
        // is on its way anyway
    }
    private boolean nativeField() { return field != null || area != null; }
    private boolean lazyEdit() { return kind.equals("edit") && field == null && area == null; }
    private void ensureField() {
        if (!lazyEdit()) return;
        long t0 = Droid.perf ? System.nanoTime() : 0;
        makeField();
        view.setNeedsDisplay();   // the painted text gives way to the field's own
        if (Droid.perf && System.nanoTime() - t0 > 20000000L) Droid.be.log("perf: native text field made in " + (System.nanoTime() - t0) / 1000000 + " ms");
    }

    /** once, a few seconds after the first screen is drawn: let UIKit load its text input system while nothing waits */
    static void warmTextInput(final UIWindow w) {
        org.robovm.apple.dispatch.DispatchQueue.getMainQueue().after(3000, java.util.concurrent.TimeUnit.MILLISECONDS, new Runnable() { public void run() {
            if (Droid.layouts == 0) { warmTextInput(w); return; }   // not drawn yet: try again later
            long t0 = System.nanoTime();
            try {
                UITextField f = new UITextField(new CGRect(-100, -100, 10, 10));
                f.setAlpha(0.01);
                w.addSubview(f); f.layoutIfNeeded(); f.removeFromSuperview();
            } catch (Throwable e) { Droid.log("text input warm-up: " + e); }
            if (Droid.perf) Droid.log("perf: text input warmed in " + (System.nanoTime() - t0) / 1000000 + " ms");
        } });
    }
    @Override public NWeb lab$web() { return web; }

    private float d() { return be.density(); }
    private CGRect pt(float x, float y, float w, float h) { float d = d(); return new CGRect(x / d, y / d, w / d, h / d); }

    private boolean xf, shownHidden; private float shownAlpha = 1;   // what UIKit has now, so unchanged values cost no call
    @Override protected void onFrame() {
        if (!xf) view.setFrame(pt(x, y, w, h));
        else { CGAffineTransform t = view.getTransform(); view.setTransform(CGAffineTransform.Identity()); view.setFrame(pt(x, y, w, h)); view.setTransform(t); }
        if (nativeField()) layoutField();
    }
    @Override protected void onChildAdded(Node c) { content.addSubview(((INode) c).view); }
    @Override protected void onChildInserted(Node c, Node before) {
        UIView b = ((INode) before).view;
        if (b.getSuperview() == content) content.insertSubviewBelow(((INode) c).view, b); else content.addSubview(((INode) c).view);
    }
    @Override protected void onChildRemoved(Node c) { ((INode) c).view.removeFromSuperview(); }
    @Override protected void onLook() { if (!(view instanceof Scroll)) view.setNeedsDisplay(); else scrollLook(); }
    @Override protected void onGeometry() {
        if (shownHidden == visible) { view.setHidden(!visible); shownHidden = !visible; }
        if (shownAlpha != alpha) { view.setAlpha(alpha); shownAlpha = alpha; }
        CGRect f = pt(x, y, w, h);
        if (xf) view.setTransform(CGAffineTransform.Identity());
        view.setFrame(f);
        xf = scaleX != 1 || scaleY != 1 || rot != 0;
        if (xf) view.setTransform(CGAffineTransform.createRotation(Math.toRadians(rot)).scale(scaleX, scaleY));
    }
    @Override protected void onScroll() {
        if (!(view instanceof Scroll)) return;
        Scroll s = (Scroll) view; float d = d();
        s.setContentSize(new CGSize(Math.max(cw, w) / d, Math.max(ch, h) / d));
        if (!s.userScrolling) s.setContentOffset(new CGPoint(sx / d, sy / d), false);
    }
    @Override protected void onInput() { if (field != null || area != null) styleField(); }
    @Override protected void onHandlers() {}

    /** scroll views can't draw under their content with drawRect: use the layer for colour, corners and border */
    private void scrollLook() {
        CALayerHelper.apply(view, bg, d());
    }

    // ---- text fields: real UIKit editing, styled like Android's EditText ----
    private boolean multiline() { return (inputType & 0x20000) != 0 || (owner instanceof android.widget.TextView && ((android.widget.TextView) owner).getMaxLines() > 1 && (inputType & 0xF) == 1 && (inputType & 0x20000) != 0); }
    private void makeField() {
        if (multiline()) {
            area = new UITextView(); area.setBackgroundColor(UIColor.clear()); area.setTextContainerInset(UIEdgeInsets.Zero()); area.getTextContainer().setLineFragmentPadding(0);
            area.setDelegate(new UITextViewDelegateAdapter() {
                @Override public void didChange(UITextView tv) { text = tv.getText(); if (onChange != null) onChange.run(); }
                @Override public void didBeginEditing(UITextView tv) { if (owner != null) owner.lab$nativeFocused(); }
            });
            view.addSubview(area);
        } else {
            field = new UITextField(); field.setBorderStyle(UITextBorderStyle.None);
            field.addOnEditingChangedListener(new UIControl.OnEditingChangedListener() {
                @Override public void onEditingChanged(UIControl c) { text = field.getText(); if (onChange != null) onChange.run(); }
            });
            field.setDelegate(new UITextFieldDelegateAdapter() {
                @Override public void didBeginEditing(UITextField tf) { if (owner != null) owner.lab$nativeFocused(); }
                @Override public boolean shouldReturn(UITextField tf) {
                    if (owner instanceof android.widget.TextView) ((android.widget.TextView) owner).lab$editorAction();
                    tf.resignFirstResponder(); return true;
                }
            });
            view.addSubview(field);
        }
        styleField();
    }
    private void layoutField() {
        float d = d();
        CGRect r = new CGRect(padL() / d, padT() / d, Math.max(1, w - padL() - padR()) / d, Math.max(1, h - padT() - padB()) / d);
        if (field != null) field.setFrame(r); else area.setFrame(r);
    }
    private void styleField() {
        UIFont f = CgCanvas.font(size, font, d());
        UIColor c = CgCanvas.ui(color);
        String t = text == null ? "" : text;
        int hg = gravity & 0x07;
        NSTextAlignment al = hg == 1 ? NSTextAlignment.Center : hg == 5 ? NSTextAlignment.Right : NSTextAlignment.Left;
        if (field != null) {
            field.setFont(f); field.setTextColor(c); field.setTextAlignment(al); field.setEnabled(enabled); field.setTintColor(CgCanvas.ui(tint));
            if (!t.equals(field.getText())) field.setText(t);
            if (hint != null) field.setAttributedPlaceholder(CgCanvas.str(hint, size, font, hintColor == 0 ? 0x61000000 : hintColor, d()));
            int cls = inputType & 0xF, var = inputType & 0xFF0;
            field.setKeyboardType(cls == 2 ? ((inputType & 0x2000) != 0 ? UIKeyboardType.DecimalPad : UIKeyboardType.NumberPad) : cls == 3 ? UIKeyboardType.PhonePad
                : var == 0x20 ? UIKeyboardType.EmailAddress : var == 0x10 ? UIKeyboardType.URL : UIKeyboardType.Default);
            field.setSecureTextEntry(var == 0x80 || var == 0xE0 || var == 0x90 || (cls == 2 && var == 0x10));
            field.setAutocorrectionType((inputType & 0x80000) != 0 || var == 0x80 || var == 0x20 ? UITextAutocorrectionType.No : UITextAutocorrectionType.Default);
            field.setAutocapitalizationType((inputType & 0x1000) != 0 ? UITextAutocapitalizationType.AllCharacters : (inputType & 0x2000) != 0 && cls == 1 ? UITextAutocapitalizationType.Words
                : (inputType & 0x4000) != 0 ? UITextAutocapitalizationType.Sentences : UITextAutocapitalizationType.None);
        } else {
            area.setFont(f); area.setTextColor(c); area.setTextAlignment(al); area.setEditable(enabled); area.setTintColor(CgCanvas.ui(tint));
            if (!t.equals(area.getText())) area.setText(t);
        }
        layoutField();
        view.setNeedsDisplay();
    }
    /** the app asked for focus: the field may not exist or be on screen yet, so try again a few frames later */
    @Override public void focusField() { focusTry(0); }
    private void focusTry(final int n) {
        if ((field != null || area != null) && view.getWindow() != null) { focus(); return; }
        if (n >= 10) return;
        new android.os.Handler(android.os.Looper.getMainLooper()).postDelayed(new Runnable() { public void run() { focusTry(n + 1); } }, 50);
    }
    void focus() {
        long t0 = Droid.perf ? System.nanoTime() : 0;
        if (field != null) field.becomeFirstResponder(); else if (area != null) area.becomeFirstResponder();
        if (Droid.perf && System.nanoTime() - t0 > 20000000L) Droid.be.log("perf: keyboard focus took " + (System.nanoTime() - t0) / 1000000 + " ms");
    }

    // ---- touches, the Android way ----
    boolean wantsTouches() { return sink != null || onTap != null || onLong != null || isToggle() || kind.equals("seek") || lazyEdit(); }

    float[] loc(NSSet<UITouch> touches) {
        UITouch t = touches.getValues().iterator().next();
        CGPoint p = t.getLocationInView(view); float d = d();
        return new float[] { (float) p.getX() * d, (float) p.getY() * d };
    }
    private int pressGen; private boolean longFired;

    private INode fwd;   // the ancestor that took a gesture this view turned down

    void began(NSSet<UITouch> touches) {
        fwd = null;
        if (!enabled) return;
        float[] p = loc(touches);
        if (sink != null && !sink.touch(0, p[0], p[1]) && onTap == null && onLong == null && !isToggle() && !kind.equals("seek") && !lazyEdit()) {
            // Android: a view that doesn't take the press passes it to its parent (a progress ring over a button, say)
            for (Node a = parent; a != null; a = a.parent) {
                INode n = (INode) a;
                if (n.wantsTouches() && n.enabled) { fwd = n; n.began(touches); return; }
            }
            return;
        }
        if (kind.equals("seek")) seekTo(p[0]);
        pressed = true; longFired = false; onLook();
        if (onLong != null) {
            final int gen = ++pressGen;
            org.robovm.apple.dispatch.DispatchQueue.getMainQueue().after(500, java.util.concurrent.TimeUnit.MILLISECONDS, new Runnable() {
                public void run() { if (gen == pressGen && pressed && onLong != null) { longFired = true; pressed = false; onLook(); be.guard(onLong); } }
            });
        }
    }
    void moved(NSSet<UITouch> touches) {
        if (fwd != null) { fwd.moved(touches); return; }
        if (!enabled) return;
        float[] p = loc(touches);
        if (sink != null) sink.touch(2, p[0], p[1]);
        if (kind.equals("seek")) seekTo(p[0]);
        if (pressed && (p[0] < -8 * d() || p[1] < -8 * d() || p[0] > w + 8 * d() || p[1] > h + 8 * d())) { pressed = false; cancelLong(); onLook(); }
    }
    void ended(NSSet<UITouch> touches, boolean cancelled) {
        if (fwd != null) { INode f = fwd; fwd = null; f.ended(touches, cancelled); return; }
        if (!Droid.perf) { ended0(touches, cancelled); return; }
        if (!cancelled) IosPerf.tap(IosPerf.label(owner));
        long t = System.nanoTime(); ended0(touches, cancelled); Droid.perfPosted += System.nanoTime() - t;   // the tap's own app code
    }
    private void ended0(NSSet<UITouch> touches, boolean cancelled) {
        boolean wasPressed = pressed; pressed = false; cancelLong(); onLook();
        if (!enabled) return;
        float[] p = loc(touches);
        if (sink != null) sink.touch(cancelled ? 3 : 1, p[0], p[1]);
        if (cancelled || !wasPressed || longFired) return;
        be.hideKeyboardUnlessField(this);
        if (isToggle()) { userToggle(); return; }
        if (lazyEdit() && enabled) ensureField();
        if (nativeField()) { focus(); }
        if (onTap != null) be.guard(onTap);
    }
    private void cancelLong() { pressGen++; }
    private void seekTo(float px) {
        float l = padL(), len = Math.max(1, w - padL() - padR());
        int v = Math.round(Math.max(0, Math.min(1, (px - l) / len)) * max);
        if (v != progress) { progress = v; onLook(); if (onChange != null) be.guard(onChange); }
    }

    /** the painted view */
    static final class Paint extends UIView {
        final INode n;
        Paint(INode n) { super(new CGRect(0, 0, 1, 1)); this.n = n; }
        @Override public void draw(CGRect rect) {
            if (Droid.perf) {
                long t = System.nanoTime(); draw0(); long dt = System.nanoTime() - t; Droid.perfDraw += dt; Droid.perfDraws++;
                if (dt > 100000000L) Droid.be.log("perf: slow draw " + dt / 1000000 + " ms in " + (n.owner == null ? n.kind : n.owner.getClass().getName() + "#" + Integer.toHexString(n.owner.getId())) + " " + n.w + "x" + n.h);   // lab runs only
            }
            else draw0();
        }
        private void draw0() {
            CGContext g = UIGraphics.getCurrentContext();
            if (g == null || !n.visible) return;
            CgCanvas c = new CgCanvas(g, n.d());
            boolean nativeText = n.field != null || n.area != null;
            Painter.paint(n, c, n.d(), nativeText);
            if (n.pressed && n.onTap != null && !n.isToggle()) c.rect(0, 0, n.w, n.h, n.bg != null ? n.bg.radius : 0, 0x1F000000, 0, 0);  // Android's press ripple, simplified
            if ((n.kind.equals("canvas") || n.kind.equals("surface") || n.ownerDraws) && n.owner != null) n.owner.lab$drawNative(c);
        }
        // accessibility: VoiceOver, and the lab's Simulator checks (AXe reads these), see the Android text
        @org.robovm.objc.annotation.Method(selector = "isAccessibilityElement")
        public boolean lab$isAxElement() { return n.visible && ((n.text != null && !n.text.isEmpty()) || (n.hint != null && n.field == null && n.area == null) || n.isToggle() || n.onTap != null && n.kids.isEmpty()) && n.field == null && n.area == null; }
        @org.robovm.objc.annotation.Method(selector = "accessibilityLabel")
        public String lab$axLabel() {
            String t = n.text != null && !n.text.isEmpty() ? n.text : n.hint;
            if (t == null && n.owner != null && n.owner.getContentDescription() != null) t = n.owner.getContentDescription().toString();
            return t;
        }
        @org.robovm.objc.annotation.Method(selector = "accessibilityValue")
        public String lab$axValue() { return n.isToggle() ? (n.checked ? "1" : "0") : n.kind.equals("seek") ? String.valueOf(n.progress) : null; }
        @org.robovm.objc.annotation.Method(selector = "accessibilityTraits")
        public long lab$axTraits() {
            long t = (n.onTap != null || n.isToggle() ? UIAccessibilityTraits.Button.value() : UIAccessibilityTraits.StaticText.value());
            if (n.isToggle() && n.checked) t |= UIAccessibilityTraits.Selected.value();
            if (!n.enabled) t |= UIAccessibilityTraits.NotEnabled.value();
            return t;
        }
        @Override public UIView hitTest(CGPoint p, UIEvent e) {
            UIView v = super.hitTest(p, e);
            // views with nothing to do with touches let them through to whatever handles them underneath (Android bubbling)
            if (v == this && !n.wantsTouches() && n.field == null && n.area == null) return null;
            return v;
        }
        @Override public void touchesBegan(NSSet<UITouch> t, UIEvent e) { if (n.wantsTouches()) n.began(t); else super.touchesBegan(t, e); }
        @Override public void touchesMoved(NSSet<UITouch> t, UIEvent e) { if (n.wantsTouches()) n.moved(t); else super.touchesMoved(t, e); }
        @Override public void touchesEnded(NSSet<UITouch> t, UIEvent e) { if (n.wantsTouches()) n.ended(t, false); else super.touchesEnded(t, e); }
        @Override public void touchesCancelled(NSSet<UITouch> t, UIEvent e) { if (n.wantsTouches()) n.ended(t, true); else super.touchesCancelled(t, e); }
    }

    /** ScrollView / HorizontalScrollView: UIKit scrolling, position reported back to the Android view */
    static final class Scroll extends UIScrollView {
        final INode n; boolean userScrolling;
        Scroll(final INode n) {
            super(new CGRect(0, 0, 1, 1)); this.n = n;
            setDelegate(new UIScrollViewDelegateAdapter() {
                @Override public void willBeginDragging(UIScrollView s) { userScrolling = true; n.be.hideKeyboard(); }
                @Override public void didEndDecelerating(UIScrollView s) { userScrolling = false; }
                @Override public void didEndDragging(UIScrollView s, boolean decelerate) { if (!decelerate) userScrolling = false; }
                @Override public void didScroll(UIScrollView s) {
                    float d = n.d(); CGPoint o = s.getContentOffset();
                    n.sx = Math.round((float) o.getX() * d); n.sy = Math.round((float) o.getY() * d);
                    if (n.owner != null) n.owner.lab$nativeScrolled(n.sx, n.sy);
                }
            });
        }
        @Override public boolean touchesShouldCancelInContentView(UIView v) { return true; }
    }
}
