package lab.droid.headless;

import java.text.BreakIterator;
import lab.droid.Droid;
import lab.droid.Ime;

/** The bench's keyboard test: the app's keyboard over one text field, as the iPhone keyboard extension runs it. */
final class BenchIme {
    static final StringBuilder text = new StringBuilder(); static int cursor; static int fields = 1;
    static int keyboardHeight;

    static final Ime.Doc DOC = new Ime.Doc() {
        public String before() { return text.substring(0, cursor); }
        public String after() { return text.substring(cursor); }
        public String selected() { return ""; }
        public void insert(String s) { text.insert(cursor, s); cursor += s.length(); }
        public void deleteBackward() {
            if (cursor == 0) return;
            BreakIterator b = BreakIterator.getCharacterInstance(); String t = before(); b.setText(t);
            int end = b.last(), start = b.previous(); if (start == BreakIterator.DONE) start = 0;
            text.delete(start, end); cursor = start;
        }
        public void move(int offset) { cursor = Math.max(0, Math.min(text.length(), cursor + offset)); }
        public String id() { return "field" + fields; }
    };
    static final Ime.Host HOST = new Ime.Host() {
        public void setHeight(int px) { keyboardHeight = px; Droid.log("bench: keyboard height " + px + " px"); }
        public void hide() { Droid.log("bench: keyboard asked to hide"); }
        public void next() { Droid.log("bench: keyboard asked for the next keyboard (globe key)"); }
        public boolean offersSwitch() { return true; }
        public void click() {}
    };

    static void start(HeadlessBackend be) {
        Ime.start(be, HOST, DOC);
        field(0, 0);
    }
    /** a new field of an iPhone keyboard type (0 text, 4 number pad, 7 email ...) and return key */
    static void field(int keyboardType, int returnKey) {
        text.setLength(0); cursor = 0; fields++;
        Ime.startInput(Ime.editorInfo(keyboardType, returnKey, false, 2, 0, DOC.id(), "", "", ""), false);
    }
}
