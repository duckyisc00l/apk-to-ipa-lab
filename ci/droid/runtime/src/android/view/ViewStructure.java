package android.view;
/** Autofill and content-capture structure: nothing reads it on iPhone, so it only holds what it is told. */
public abstract class ViewStructure {
    public abstract void setText(CharSequence t);
    public abstract CharSequence getText();
    public abstract void setClassName(String n);
    public abstract void setContentDescription(CharSequence d);
    public abstract void setDimens(int left, int top, int scrollX, int scrollY, int width, int height);
    public abstract android.os.Bundle getExtras();
    public abstract void setAutofillId(android.view.autofill.AutofillId id);
    public abstract android.view.autofill.AutofillId getAutofillId();
    public void setTextStyle(float size, int fg, int bg, int style) {}
    public void setTextLines(int[] offsets, int[] baselines) {}
    public void setHint(CharSequence h) {}
    public void setId(int id, String pkg, String type, String entry) {}
    public void setVisibility(int v) {}
    public void setEnabled(boolean e) {}
    public void setClickable(boolean c) {}
    public void setFocusable(boolean f) {}
    public void setFocused(boolean f) {}
    public void setSelected(boolean s) {}
    public void setChecked(boolean c) {}
    public void setCheckable(boolean c) {}
    public void setAutofillHints(String[] h) {}
    public void setAutofillType(int t) {}
    public void setAutofillValue(android.view.autofill.AutofillValue v) {}
    public void setInputType(int t) {}
    public void setDataIsSensitive(boolean s) {}
    public void setChildCount(int n) {}
    public int addChildCount(int n) { return 0; }
    public ViewStructure newChild(int index) { return null; }
    public ViewStructure asyncNewChild(int index) { return null; }
    public void asyncCommit() {}
}
