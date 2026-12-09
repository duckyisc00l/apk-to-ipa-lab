package android.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import lab.droid.*;

public class RadioGroup extends LinearLayout {
    public interface OnCheckedChangeListener { void onCheckedChanged(RadioGroup group, int checkedId); }
    private int mChecked = -1;
    private OnCheckedChangeListener mListener;
    private final CompoundButton.OnCheckedChangeListener mChild = new CompoundButton.OnCheckedChangeListener() {
        public void onCheckedChanged(CompoundButton b, boolean isChecked) {
            if (!isChecked) return;
            if (b.getId() == View.NO_ID) b.setId(View.generateViewId());
            setCheckedId(b.getId());
        }
    };

    public RadioGroup(Context c) { this(c, null); }
    public RadioGroup(Context c, AttributeSet a) {
        super(c, a);
        if (!(a instanceof Attrs) || !((Attrs) a).has("orientation")) setOrientation(VERTICAL);
        if (a instanceof Attrs && ((Attrs) a).has("checkedButton")) mChecked = Droid.res.refId(((Attrs) a).get("checkedButton"));
    }
    @Override public void addView(View child, int index, ViewGroup.LayoutParams p) {
        super.addView(child, index, p);
        if (child instanceof RadioButton) {
            RadioButton rb = (RadioButton) child;
            rb.lab$setInternalListener(mChild);
            if (rb.isChecked()) { if (rb.getId() == NO_ID) rb.setId(View.generateViewId()); mChecked = rb.getId(); }
            else if (rb.getId() == mChecked && mChecked != -1) rb.setChecked(true);
        }
    }
    void setCheckedId(int id) {
        int old = mChecked; mChecked = id;
        for (int i = 0; i < getChildCount(); i++) { View c = getChildAt(i); if (c instanceof RadioButton && c.getId() != id && ((RadioButton) c).isChecked()) ((RadioButton) c).lab$uncheck(); }
        if (old != id && mListener != null) { final int f = id; final RadioGroup self = this; Droid.guard("RadioGroup", new Runnable() { public void run() { mListener.onCheckedChanged(self, f); } }); }
    }
    public void check(int id) {
        if (id == -1) { clearCheck(); return; }
        View v = findViewById(id); if (v instanceof RadioButton) ((RadioButton) v).setChecked(true);
    }
    public void clearCheck() { for (int i = 0; i < getChildCount(); i++) { View c = getChildAt(i); if (c instanceof RadioButton) ((RadioButton) c).lab$uncheck(); } int old = mChecked; mChecked = -1; if (old != -1 && mListener != null) mListener.onCheckedChanged(this, -1); }
    public int getCheckedRadioButtonId() { return mChecked; }
    public void setOnCheckedChangeListener(OnCheckedChangeListener l) { mListener = l; }
    @Override public LayoutParams generateLayoutParams(AttributeSet attrs) { return new LayoutParams(getContext(), attrs); }
    public static class LayoutParams extends LinearLayout.LayoutParams {
        public LayoutParams(int w, int h) { super(w, h); }
        public LayoutParams(int w, int h, float weight) { super(w, h, weight); }
        public LayoutParams(Context c, AttributeSet a) { super(c, a); }
        public LayoutParams(ViewGroup.LayoutParams p) { super(p); }
    }
}
