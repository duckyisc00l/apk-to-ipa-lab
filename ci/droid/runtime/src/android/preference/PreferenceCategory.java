package android.preference;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;

/** A header over a group of rows, in the theme's accent colour, as Android's preference_category_material. */
public class PreferenceCategory extends PreferenceGroup {
    public PreferenceCategory(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) { super(context, attrs, defStyleAttr, defStyleRes); }
    public PreferenceCategory(Context context, AttributeSet attrs, int defStyleAttr) { this(context, attrs, defStyleAttr, 0); }
    public PreferenceCategory(Context context, AttributeSet attrs) { this(context, attrs, PrefAttrs.attr("preferenceCategoryStyle")); }
    public PreferenceCategory(Context context) { this(context, null); }
    protected boolean onPrepareAddPreference(Preference p) {
        if (p instanceof PreferenceCategory) throw new IllegalArgumentException("Cannot add a PreferenceCategory directly to a PreferenceCategory");
        return super.onPrepareAddPreference(p);
    }
    public boolean isEnabled() { return false; }
    public boolean shouldDisableDependents() { return !super.isEnabled(); }
    boolean lab$isCategory() { return true; }
    @Override View lab$row() {
        Context c = getContext(); float d = c.getResources().getDisplayMetrics().density;
        TextView t = new TextView(c);
        t.setId(PrefAttrs.id("title"));
        t.setTextSize(14);
        t.setTypeface(android.graphics.Typeface.DEFAULT_BOLD);
        t.setTextColor(lab.droid.Droid.accent());
        t.setPadding(Math.round(16 * d), Math.round(16 * d), Math.round(16 * d), Math.round(8 * d));
        return t;
    }
    @Override protected void onBindView(View view) {
        View t = view.findViewById(PrefAttrs.id("title"));
        if (t == null && view instanceof TextView) t = view;
        if (t instanceof TextView) {
            CharSequence title = getTitle();
            ((TextView) t).setText(title);
            if (view == t) { float d = getContext().getResources().getDisplayMetrics().density; t.setPadding(t.getPaddingLeft(), TextUtils.isEmpty(title) ? Math.round(8 * d) : Math.round(16 * d), t.getPaddingRight(), TextUtils.isEmpty(title) ? 0 : Math.round(8 * d)); }
            else t.setVisibility(TextUtils.isEmpty(title) ? View.GONE : View.VISIBLE);
        }
    }
}
