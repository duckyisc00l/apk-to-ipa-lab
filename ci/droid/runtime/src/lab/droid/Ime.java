package lab.droid;

import android.content.ComponentName;
import android.inputmethodservice.InputMethodService;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.*;
import android.widget.FrameLayout;
import java.text.BreakIterator;
import java.util.*;

/**
 * A keyboard app (an InputMethodService) running as an iPhone keyboard. The iPhone side (the keyboard extension, or the
 * headless bench) gives a {@link Doc}, the field the person is typing in, and a {@link Host}, the keyboard area. The app's
 * InputConnection calls become the few edits an iPhone keyboard may make: insert text, delete backward, move the cursor.
 *
 * Composing text (a word still being typed, underlined on Android) is typed into the field as plain text and replaced
 * as it changes, as iPhone keyboards do. Positions are the cursor's offset in the field as far as the keyboard can see,
 * counted on from where the field was when typing started, so the app's own sums of where the cursor should be agree.
 */
public final class Ime {
    /** the field being typed into */
    public interface Doc {
        String before();     // the text before the cursor that the keyboard may read (may be shortened, or null)
        String after();
        String selected();
        void insert(String s);
        void deleteBackward();   // one character as the person sees it (a whole emoji)
        void move(int offset);   // move the cursor by UTF-16 units
        String id();             // changes when the person moves to another field
    }
    /** the keyboard area on the iPhone */
    public interface Host {
        void setHeight(int px);
        void hide();
        void next();             // the globe key: the next keyboard
        boolean offersSwitch();  // whether this keyboard must show its own globe key
        void click();            // the keyboard click sound
    }
    /** whether the person added this app's keyboard in iPhone Settings (the app's setup screens ask) */
    public interface Status { boolean added(); }
    public static Status status;

    public static Host host;
    public static Doc doc;
    public static InputMethodService ims;
    static Conn conn;
    static EditorInfo info;
    static int height;
    static boolean bound;

    public static boolean active() { return ims != null; }
    /** when the keyboard was last touched (the iPhone side sets it), to time a key from the finger to the field */
    public static volatile long touchedAt;
    private static int timed;
    static void typedNow(String what) {
        long t = touchedAt; if (t == 0 || timed >= 30) return;
        touchedAt = 0; timed++;
        Droid.log("perf: keyboard " + what + " " + (System.nanoTime() - t) / 100000 / 10.0 + " ms after the touch");
    }
    public static boolean added() { try { return status != null && status.added(); } catch (Throwable t) { return false; } }

    /** the app's keyboard: a service whose intent-filter takes android.view.InputMethod */
    public static String service() {
        if (Droid.res == null) return null;
        for (Map.Entry<String, Object> e : Res.map(Droid.res.manifest.get("components")).entrySet()) {
            Map<String, Object> c = Res.map(e.getValue());
            if (!"service".equals(Res.str(c.get("kind"))) || "false".equals(Res.str(c.get("enabled")))) continue;
            Object acts = c.get("actions");
            if (acts instanceof List && ((List<?>) acts).contains("android.view.InputMethod")) return e.getKey();
        }
        return null;
    }
    public static InputMethodInfo info() { String s = service(); return s == null ? null : new InputMethodInfo(Droid.res.pkg, s, null, null); }
    public static String id() { String s = service(); return s == null ? null : new ComponentName(Droid.res.pkg, s).flattenToShortString(); }
    /** Settings.Secure's keyboard entries: this app's keyboard once the person added it on iPhone */
    public static String secureSetting(String name, String fallback) {
        String id = id();
        if (id == null || !(active() || added())) return fallback;
        if ("default_input_method".equals(name)) return id;
        if ("enabled_input_methods".equals(name)) return fallback == null || fallback.isEmpty() ? id : fallback + ":" + id;
        return fallback;
    }

    // ---- the keyboard extension ----

    /** start the app and its keyboard in the keyboard area (the extension's view controller calls this once) */
    public static void start(Backend b, Host h, Doc d) {
        host = h; doc = d;
        Droid.boot(b);
        Droid.screen.setBackgroundColor(0);
        final String cls = service();
        if (cls == null) { Droid.log("droid-missing: keyboard: the app has no input method service"); return; }
        Droid.guard("keyboard " + cls, new Runnable() { public void run() {
            InputMethodService s;
            try { s = (InputMethodService) Class.forName(cls).newInstance(); }
            catch (Throwable t) { throw new RuntimeException("can't create keyboard " + cls, t); }
            s.lab$attach(Droid.app);
            ims = s;
            s.onCreate();
            s.lab$build();
            Droid.screen.addView(s.lab$windowView(), new FrameLayout.LayoutParams(-1, -1));
            Droid.requestLayout();
        }});
        Droid.log("droid: keyboard " + cls + " started");
    }

    /** a new keyboard view controller took over (the keyboard came back): its host and field, and its own height */
    public static void rehost(Host h, Doc d) {
        host = h; doc = d; height = 0;
        Droid.log("droid: keyboard back in a new keyboard view");
    }

    /** the person is typing in a field (a new one, or the same one again with restarting) */
    public static void startInput(final EditorInfo ei, final boolean restarting) {
        if (ims == null) return;
        if (info != null) finishInput();
        info = ei; conn = new Conn();
        ims.lab$setInput(ei, conn);
        Droid.guard("keyboard start", new Runnable() { public void run() {
            if (!bound) { bound = true; ims.onBindInput(); }
            ims.onStartInput(ei, restarting);
            ims.updateInputViewShown();
            ims.onShowInputRequested(0, false);
            ims.onStartInputView(ei, restarting);
            ims.lab$setViewStarted(true);
            ims.lab$setShown(true);
        }});
        conn.report(true);
        Droid.requestLayout();
    }
    public static void finishInput() {
        if (ims == null || info == null) return;
        Droid.guard("keyboard finish", new Runnable() { public void run() {
            ims.lab$setViewStarted(false);
            ims.onFinishInputView(true);
            ims.onFinishInput();
        }});
        ims.lab$setInput(null, null);
        info = null; conn = null;
    }
    /** the keyboard area went away (the person left the field, or switched keyboards) */
    public static void hidden() {
        if (ims == null) return;
        finishInput();
        Droid.guard("keyboard hidden", new Runnable() { public void run() { ims.lab$setShown(false); } });
    }
    /** the field's text or cursor changed without the keyboard (the person tapped in the field, or the app changed it) */
    public static void docChanged(EditorInfo fresh) {
        if (ims == null) return;
        if (conn == null || (fresh != null && fresh.fieldId != info.fieldId)) { startInput(fresh != null ? fresh : info, false); return; }
        conn.resync();
    }

    public static void hide() { if (host != null) host.hide(); }
    public static void nextKeyboard() { if (host != null) host.next(); }
    public static boolean offersSwitch() { return host == null || host.offersSwitch(); }
    public static void click() { if (host != null) try { host.click(); } catch (Throwable t) { /* no sound */ } }

    /** Droid.layoutNow: the keyboard's own height (its views wrap their content), which the keyboard area then takes */
    static int measure(int w, int max) {
        if (ims == null || ims.lab$root() == null) return max;
        View r = ims.lab$root();
        try { r.measure(View.MeasureSpec.makeMeasureSpec(w, View.MeasureSpec.EXACTLY), View.MeasureSpec.makeMeasureSpec(max, View.MeasureSpec.AT_MOST)); }
        catch (Throwable t) { Droid.report("keyboard measure", t); }
        int h = r.getMeasuredHeight();
        if (h <= 0) h = Math.round(216 * Droid.res.density);   // nothing to show yet: an iPhone keyboard's usual height
        if (h != height) { height = h; if (host != null) host.setHeight(h); }
        return h;
    }

    static int graphemes(String s) {
        if (s == null || s.isEmpty()) return 0;
        BreakIterator b = BreakIterator.getCharacterInstance(); b.setText(s);
        int n = 0; while (b.next() != BreakIterator.DONE) n++;
        return n;
    }
    private static String tail(String s, int n) { if (s == null) return ""; return n >= s.length() ? s : s.substring(s.length() - n); }
    private static String head(String s, int n) { if (s == null) return ""; return n >= s.length() ? s : s.substring(0, n); }

    /** The keyboard's InputConnection to the iPhone field. */
    static final class Conn implements InputConnection {
        int pos;          // the cursor, counted on from where the field's visible text started
        String comp;      // composing text typed into the field just before the cursor (null: none)
        int compOff;      // where the composing text ends, relative to the cursor (setComposingRegion away from it)
        int batch; boolean pending;
        int lastStart = -1, lastEnd = -1, lastCs = -1, lastCe = -1;
        String echo;      // the field as the keyboard last left it: a change notice that matches is its own edit
        boolean closed;

        Conn() { String b = doc.before(); pos = b == null ? 0 : b.length(); String s = doc.selected(); lastStart = pos; lastEnd = pos + (s == null ? 0 : s.length()); }

        private String state() { return doc.before() + "\u0000" + doc.selected() + "\u0000" + doc.after(); }
        void edited() { typedNow("edit"); if (batch > 0) { pending = true; return; } later(); }
        private boolean posted;
        private void later() {
            if (posted) return; posted = true;
            Droid.be.post(new Runnable() { public void run() { posted = false; if (conn == Conn.this) report(false); } }, 0);
        }
        void report(boolean force) {
            String sel = doc.selected(); int s = pos, e = pos + (sel == null ? 0 : sel.length());
            int cs = comp == null ? -1 : pos + compOff - comp.length(), ce = comp == null ? -1 : pos + compOff;
            echo = state();
            if (!force && s == lastStart && e == lastEnd && cs == lastCs && ce == lastCe) return;
            final int os = lastStart, oe = lastEnd; lastStart = s; lastEnd = e; lastCs = cs; lastCe = ce;
            final int fs = s, fe = e, fcs = cs, fce = ce;
            Droid.guard("onUpdateSelection", new Runnable() { public void run() { ims.onUpdateSelection(os, oe, fs, fe, fcs, fce); } });
        }
        /** a change the keyboard didn't make: the cursor is wherever the field now says, and composing ends */
        void resync() {
            if (state().equals(echo)) return;
            String b = doc.before(); pos = b == null ? 0 : b.length(); comp = null; compOff = 0;
            report(false);
        }

        private void deleteBack(String gone, int n) {
            int g = gone == null || gone.length() < n ? n : graphemes(gone);
            for (int i = 0; i < g; i++) doc.deleteBackward();
        }
        /** take the composing text out of the field, leaving the cursor where it started */
        private void dropComp() {
            if (comp == null) return;
            if (compOff != 0) { doc.move(compOff); pos += compOff; compOff = 0; }
            deleteBack(comp, comp.length()); pos -= comp.length(); comp = null;
        }

        public CharSequence getTextBeforeCursor(int n, int flags) { return tail(doc.before(), n); }
        public CharSequence getTextAfterCursor(int n, int flags) { return head(doc.after(), n); }
        public CharSequence getSelectedText(int flags) { String s = doc.selected(); return s == null || s.isEmpty() ? null : s; }
        public int getCursorCapsMode(int reqModes) {
            if (info == null || (info.inputType & android.text.InputType.TYPE_MASK_CLASS) != android.text.InputType.TYPE_CLASS_TEXT) return 0;
            String b = doc.before(); if (b == null) b = "";
            return TextUtils.getCapsMode(b, b.length(), reqModes);
        }
        public ExtractedText getExtractedText(ExtractedTextRequest request, int flags) {
            String b = doc.before(), s = doc.selected(), a = doc.after();
            if (b == null) b = ""; if (s == null) s = ""; if (a == null) a = "";
            ExtractedText t = new ExtractedText();
            t.text = b + s + a; t.startOffset = pos - b.length(); t.selectionStart = b.length(); t.selectionEnd = b.length() + s.length();
            t.partialStartOffset = -1; t.partialEndOffset = -1;
            if (info != null && (info.inputType & android.text.InputType.TYPE_TEXT_FLAG_MULTI_LINE) == 0) t.flags |= ExtractedText.FLAG_SINGLE_LINE;
            return t;
        }
        public boolean deleteSurroundingText(int before, int after) {
            if (before > 0) {
                String b = doc.before(); String gone = b == null ? null : tail(b, before);
                deleteBack(gone, before); pos -= gone == null ? before : gone.length();
                if (comp != null && compOff == 0) comp = before >= comp.length() ? null : comp.substring(0, comp.length() - before);
            }
            if (after > 0) {
                String a = doc.after(); String gone = a == null ? null : head(a, after);
                int len = gone == null ? after : gone.length();
                doc.move(len); deleteBack(gone, after);
            }
            edited(); return true;
        }
        public boolean deleteSurroundingTextInCodePoints(int before, int after) {
            String b = doc.before(), a = doc.after();
            int nb = before, na = after;
            if (b != null) { int i = b.length(); for (int k = 0; k < before && i > 0; k++) i = b.offsetByCodePoints(i, -1); nb = b.length() - i; }
            if (a != null) { int i = 0; for (int k = 0; k < after && i < a.length(); k++) i = a.offsetByCodePoints(i, 1); na = i; }
            return deleteSurroundingText(nb, na);
        }
        public boolean setComposingText(CharSequence text, int newCursorPosition) {
            dropComp();
            String t = text == null ? "" : text.toString();
            if (!t.isEmpty()) { doc.insert(t); pos += t.length(); comp = t; }
            cursorAfter(t, newCursorPosition);
            edited(); return true;
        }
        private void cursorAfter(String t, int ncp) {
            if (ncp == 1) return;
            int d = ncp > 0 ? ncp - 1 : ncp - t.length();
            doc.move(d); pos += d; if (comp != null) compOff -= d;
        }
        public boolean setComposingRegion(int start, int end) {
            if (start > end) { int x = start; start = end; end = x; }
            String b = doc.before(), a = doc.after();
            comp = null; compOff = 0;
            if (end <= pos && b != null && pos - start <= b.length()) {
                comp = b.substring(b.length() - (pos - start), b.length() - (pos - end)); compOff = end - pos;
            } else if (start >= pos && a != null && end - pos <= a.length()) {
                comp = a.substring(start - pos, end - pos); compOff = end - pos;
            } else if (start < pos && end > pos && b != null && a != null && pos - start <= b.length() && end - pos <= a.length()) {
                comp = b.substring(b.length() - (pos - start)) + a.substring(0, end - pos); compOff = end - pos;
            }
            if (comp != null && comp.isEmpty()) { comp = null; compOff = 0; }
            edited(); return true;
        }
        public boolean finishComposingText() { if (comp != null) { comp = null; compOff = 0; edited(); } return true; }
        public boolean commitText(CharSequence text, int newCursorPosition) {
            dropComp();
            String t = text == null ? "" : text.toString();
            if (!t.isEmpty()) { doc.insert(t); pos += t.length(); }
            cursorAfter(t, newCursorPosition);
            edited(); return true;
        }
        public boolean commitCompletion(CompletionInfo c) { return c == null || commitText(c.getText(), 1); }
        public boolean commitCorrection(CorrectionInfo c) { return true; }
        public boolean setSelection(int start, int end) {
            int to = Math.min(start, end);
            if (start != end) Droid.missing("keyboard: selecting text from the keyboard (iPhone keyboards can only move the cursor)");
            int d = to - pos; if (d != 0) { if (comp != null) compOff -= d; doc.move(d); pos = to; }
            edited(); return true;
        }
        public boolean performEditorAction(int editorAction) { finishComposingText(); doc.insert("\n"); pos++; edited(); return true; }
        public boolean performContextMenuAction(int id) {
            switch (id) {
                case 0x01020022: { String c = Droid.be.clipboard(); if (c != null && !c.isEmpty()) commitText(c, 1); return true; }   // paste
                case 0x01020021: { String s = doc.selected(); if (s != null && !s.isEmpty()) Droid.be.setClipboard(s); return true; }   // copy
                case 0x01020020: { String s = doc.selected(); if (s != null && !s.isEmpty()) { Droid.be.setClipboard(s); doc.deleteBackward(); edited(); } return true; }   // cut
                default: Droid.missing("keyboard: menu action " + Integer.toHexString(id)); return false;
            }
        }
        public boolean beginBatchEdit() { batch++; return true; }
        public boolean endBatchEdit() { if (batch > 0) batch--; if (batch == 0 && pending) { pending = false; later(); } return batch > 0; }
        public boolean sendKeyEvent(KeyEvent e) {
            if (e == null) return false;
            if (e.getAction() == KeyEvent.ACTION_MULTIPLE && e.getCharacters() != null) return commitText(e.getCharacters(), 1);
            if (e.getAction() != KeyEvent.ACTION_DOWN) return true;
            switch (e.getKeyCode()) {
                case KeyEvent.KEYCODE_DEL: {
                    if (comp != null) { comp = null; compOff = 0; }
                    String s = doc.selected(); String b = doc.before();
                    doc.deleteBackward();
                    if (s == null || s.isEmpty()) { String g = b == null || b.isEmpty() ? "" : lastGrapheme(b); pos -= g.length(); }
                    edited(); return true;
                }
                case KeyEvent.KEYCODE_FORWARD_DEL: { String a = doc.after(); if (a != null && !a.isEmpty()) { int n = firstGrapheme(a).length(); doc.move(n); doc.deleteBackward(); edited(); } return true; }
                case KeyEvent.KEYCODE_ENTER: case KeyEvent.KEYCODE_NUMPAD_ENTER: return commitText("\n", 1);
                case KeyEvent.KEYCODE_TAB: return commitText("\t", 1);
                case KeyEvent.KEYCODE_SPACE: return commitText(" ", 1);
                case KeyEvent.KEYCODE_DPAD_LEFT: { String b = doc.before(); int n = b == null || b.isEmpty() ? 0 : lastGrapheme(b).length(); if (n > 0) { finishComposingText(); doc.move(-n); pos -= n; edited(); } return true; }
                case KeyEvent.KEYCODE_DPAD_RIGHT: { String a = doc.after(); int n = a == null || a.isEmpty() ? 0 : firstGrapheme(a).length(); if (n > 0) { finishComposingText(); doc.move(n); pos += n; edited(); } return true; }
                case KeyEvent.KEYCODE_MOVE_HOME: case KeyEvent.KEYCODE_DPAD_UP: case KeyEvent.KEYCODE_PAGE_UP: { String b = doc.before(); int n = b == null ? 0 : (e.getKeyCode() == KeyEvent.KEYCODE_MOVE_HOME || e.getKeyCode() == KeyEvent.KEYCODE_DPAD_UP ? b.length() - b.lastIndexOf('\n') - 1 : b.length()); if (n > 0) { finishComposingText(); doc.move(-n); pos -= n; edited(); } return true; }
                case KeyEvent.KEYCODE_MOVE_END: case KeyEvent.KEYCODE_DPAD_DOWN: case KeyEvent.KEYCODE_PAGE_DOWN: { String a = doc.after(); int nl = a == null ? -1 : a.indexOf('\n'); int n = a == null ? 0 : (e.getKeyCode() == KeyEvent.KEYCODE_PAGE_DOWN || nl < 0 ? a.length() : nl); if (n > 0) { finishComposingText(); doc.move(n); pos += n; edited(); } return true; }
                default: {
                    int c = e.getUnicodeChar();
                    if (c > 0) return commitText(new String(Character.toChars(c)), 1);
                    return false;
                }
            }
        }
        public boolean clearMetaKeyStates(int states) { return true; }
        public boolean reportFullscreenMode(boolean enabled) { return false; }
        public boolean performPrivateCommand(String action, Bundle data) { return false; }
        public boolean requestCursorUpdates(int mode) { return false; }
        public android.os.Handler getHandler() { return null; }
        public void closeConnection() { closed = true; }
        public boolean commitContent(InputContentInfo content, int flags, Bundle opts) {
            Droid.missing("keyboard: sending pictures or stickers into a field (iPhone keyboards can only type text; they can copy a picture for pasting)");
            return false;
        }
    }
    static String lastGrapheme(String s) { BreakIterator b = BreakIterator.getCharacterInstance(); b.setText(s); int end = b.last(); int start = b.previous(); return start == BreakIterator.DONE ? s : s.substring(start, end); }
    static String firstGrapheme(String s) { BreakIterator b = BreakIterator.getCharacterInstance(); b.setText(s); int start = b.first(); int end = b.next(); return end == BreakIterator.DONE ? s : s.substring(start, end); }

    /** the field's kind from the iPhone's text traits, as an Android field would describe itself */
    public static EditorInfo editorInfo(int keyboardType, int returnKey, boolean secure, int autocap, int autocorrect, String fieldId, String before, String selected, String after) {
        EditorInfo ei = new EditorInfo();
        int type;
        // UIKeyboardType: 0 default, 1 ASCII, 2 numbers+punct, 3 URL, 4 number pad, 5 phone pad, 6 name+phone, 7 email, 8 decimal, 9 twitter, 10 web search, 11 ASCII number pad
        switch (keyboardType) {
            case 4: case 11: type = android.text.InputType.TYPE_CLASS_NUMBER; break;
            case 8: type = android.text.InputType.TYPE_CLASS_NUMBER | android.text.InputType.TYPE_NUMBER_FLAG_DECIMAL; break;
            case 5: case 6: type = android.text.InputType.TYPE_CLASS_PHONE; break;
            case 3: type = android.text.InputType.TYPE_CLASS_TEXT | android.text.InputType.TYPE_TEXT_VARIATION_URI; break;
            case 10: type = android.text.InputType.TYPE_CLASS_TEXT | android.text.InputType.TYPE_TEXT_VARIATION_URI; break;
            case 7: type = android.text.InputType.TYPE_CLASS_TEXT | android.text.InputType.TYPE_TEXT_VARIATION_EMAIL_ADDRESS; break;
            default: type = android.text.InputType.TYPE_CLASS_TEXT; break;
        }
        if ((type & android.text.InputType.TYPE_MASK_CLASS) == android.text.InputType.TYPE_CLASS_TEXT) {
            if (secure) type |= android.text.InputType.TYPE_TEXT_VARIATION_PASSWORD;
            // UITextAutocapitalizationType: 0 none, 1 words, 2 sentences, 3 all
            if (autocap == 1) type |= android.text.InputType.TYPE_TEXT_FLAG_CAP_WORDS;
            else if (autocap == 2) type |= android.text.InputType.TYPE_TEXT_FLAG_CAP_SENTENCES;
            else if (autocap == 3) type |= android.text.InputType.TYPE_TEXT_FLAG_CAP_CHARACTERS;
            // UITextAutocorrectionType: 0 default, 1 no, 2 yes
            type |= autocorrect == 1 ? android.text.InputType.TYPE_TEXT_FLAG_NO_SUGGESTIONS : android.text.InputType.TYPE_TEXT_FLAG_AUTO_CORRECT;
        }
        int action;
        // UIReturnKeyType: 0 default, 1 go, 2 google, 3 join, 4 next, 5 route, 6 search, 7 send, 8 yahoo, 9 done, 10 emergency call, 11 continue
        switch (returnKey) {
            case 1: case 3: case 5: case 10: case 11: action = EditorInfo.IME_ACTION_GO; break;
            case 2: case 6: case 8: action = EditorInfo.IME_ACTION_SEARCH; break;
            case 4: action = EditorInfo.IME_ACTION_NEXT; break;
            case 7: action = EditorInfo.IME_ACTION_SEND; break;
            case 9: action = EditorInfo.IME_ACTION_DONE; break;
            default: action = EditorInfo.IME_ACTION_UNSPECIFIED; break;
        }
        // the plain return key: a new line, as in a multi-line field (a single-line field takes it as "return")
        if (action == EditorInfo.IME_ACTION_UNSPECIFIED && (type & android.text.InputType.TYPE_MASK_CLASS) == android.text.InputType.TYPE_CLASS_TEXT) {
            type |= android.text.InputType.TYPE_TEXT_FLAG_MULTI_LINE;
            ei.imeOptions = EditorInfo.IME_FLAG_NO_ENTER_ACTION;
        }
        ei.inputType = type; ei.imeOptions |= action;
        ei.packageName = "";
        ei.fieldId = fieldId == null ? 0 : fieldId.hashCode();
        String b = before == null ? "" : before, s = selected == null ? "" : selected, a = after == null ? "" : after;
        ei.initialSelStart = b.length(); ei.initialSelEnd = b.length() + s.length();
        ei.setInitialSurroundingText(b + s + a);
        ei.initialCapsMode = (type & android.text.InputType.TYPE_MASK_CLASS) == android.text.InputType.TYPE_CLASS_TEXT ? TextUtils.getCapsMode(b, b.length(), type & (android.text.InputType.TYPE_TEXT_FLAG_CAP_CHARACTERS | android.text.InputType.TYPE_TEXT_FLAG_CAP_WORDS | android.text.InputType.TYPE_TEXT_FLAG_CAP_SENTENCES)) : 0;
        return ei;
    }
}
