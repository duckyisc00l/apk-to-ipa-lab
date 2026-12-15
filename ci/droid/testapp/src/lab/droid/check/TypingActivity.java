package lab.droid.check;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputType;
import android.text.Selection;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

/** Typing into views that draw their own text, as Compose text fields and terminals do: the keyboard reaches them
 *  only through their own InputConnection, never through a native text box. */
public class TypingActivity extends Activity {
    TextView status;

    /** a terminal: no text of its own to edit; every key arrives as a key press */
    class TermView extends View {
        final StringBuilder typed = new StringBuilder(); final Paint p = new Paint(Paint.ANTI_ALIAS_FLAG);
        TermView(Context c) { super(c); setFocusable(true); setBackgroundColor(0xFF202124); p.setColor(Color.GREEN); p.setTextSize(40); }
        @Override public boolean onCheckIsTextEditor() { return true; }
        @Override public InputConnection onCreateInputConnection(EditorInfo o) { o.inputType = InputType.TYPE_NULL; return new BaseInputConnection(this, false); }
        @Override public boolean onKeyDown(int k, KeyEvent e) {
            if (k == KeyEvent.KEYCODE_DEL) { if (typed.length() > 0) typed.setLength(typed.length() - 1); }
            else if (k == KeyEvent.KEYCODE_ENTER) typed.append('/');
            else if (e.getUnicodeChar() != 0) typed.append((char) e.getUnicodeChar());
            else return super.onKeyDown(k, e);
            show(); return true;
        }
        @Override public boolean onKeyMultiple(int k, int n, KeyEvent e) { if (e.getCharacters() == null) return false; typed.append(e.getCharacters()); show(); return true; }
        void show() { status.setText("term: " + typed); invalidate(); }
        @Override protected void onDraw(Canvas c) { c.drawText("$ " + typed, 20, 60, p); }
    }
    /** a search box drawn by hand, with its own text, like a Compose TextField; its connection is wrapped as AppCompat and Compose wrap theirs */
    class FieldView extends View {
        final Editable text = Editable.Factory.getInstance().newEditable(""); final Paint p = new Paint(Paint.ANTI_ALIAS_FLAG);
        FieldView(Context c) { super(c); setFocusable(true); setBackgroundColor(0xFFEEEEEE); p.setTextSize(40); }
        @Override public boolean onCheckIsTextEditor() { return true; }
        @Override public InputConnection onCreateInputConnection(EditorInfo o) {
            o.inputType = InputType.TYPE_CLASS_TEXT; o.imeOptions = EditorInfo.IME_ACTION_SEARCH;
            return new InputConnectionWrapper(new BaseInputConnection(this, true) {
                @Override public Editable getEditable() { return text; }
                @Override public boolean commitText(CharSequence t, int pos) { boolean r = super.commitText(t, pos); changed(); return r; }
                @Override public boolean setComposingText(CharSequence t, int pos) { boolean r = super.setComposingText(t, pos); changed(); return r; }
                @Override public boolean deleteSurroundingText(int a, int b) { boolean r = super.deleteSurroundingText(a, b); changed(); return r; }
                @Override public boolean performEditorAction(int action) { status.setText((action == EditorInfo.IME_ACTION_SEARCH ? "searched: " : "action " + action + ": ") + text); return true; }
            }, false);
        }
        void changed() { status.setText("field: " + text + " (cursor " + Selection.getSelectionStart(text) + ")"); invalidate(); }
        @Override protected void onDraw(Canvas c) { c.drawText(text.length() == 0 ? "Search" : text.toString(), 20, 60, p); }
    }

    @Override protected void onCreate(Bundle saved) {
        super.onCreate(saved);
        setTitle("Typing");
        int pad = (int) (16 * getResources().getDisplayMetrics().density);
        LinearLayout root = new LinearLayout(this); root.setOrientation(LinearLayout.VERTICAL); root.setPadding(pad, pad, pad, pad);
        status = new TextView(this); status.setText("Typing: nothing yet"); status.setTextSize(18); root.addView(status);
        final TermView term = new TermView(this); root.addView(term, new LinearLayout.LayoutParams(-1, pad * 5));
        final FieldView field = new FieldView(this); root.addView(field, new LinearLayout.LayoutParams(-1, pad * 4));
        final InputMethodManager imm = (InputMethodManager) getSystemService(INPUT_METHOD_SERVICE);
        Button a = new Button(this); a.setText("Open terminal"); root.addView(a);
        a.setOnClickListener(new View.OnClickListener() { public void onClick(View v) { term.requestFocus(); imm.showSoftInput(term, 0); } });
        Button b = new Button(this); b.setText("Open search"); root.addView(b);
        b.setOnClickListener(new View.OnClickListener() { public void onClick(View v) { field.requestFocus(); imm.restartInput(field); imm.showSoftInput(field, 0); } });
        setContentView(root);
    }
}
