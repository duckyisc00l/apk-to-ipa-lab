package android.widget;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.View;
import java.util.Calendar;
import lab.droid.*;

/**
 * Android's month calendar, built from plain views: a header with the month and arrows to
 * move between months, the weekday letters, then six weeks of day cells. Tapping a day selects it.
 */
public class CalendarView extends FrameLayout {
    public interface OnDateChangeListener { void onSelectedDayChange(CalendarView view, int year, int month, int dayOfMonth); }

    private final Calendar mSel = Calendar.getInstance(), mShown = Calendar.getInstance();
    private long mMin, mMax;
    private int mFirstDay = Calendar.getInstance().getFirstDayOfWeek();
    private OnDateChangeListener mListener;
    private final TextView mTitle;
    private final LinearLayout mWeekdays;
    private final TextView[] mCells = new TextView[42];
    private final int[] mCellDay = new int[42];
    private final TextView mPrevBtn, mNextBtn;

    public CalendarView(Context c) { this(c, null); }
    public CalendarView(Context c, AttributeSet a) { this(c, a, 0); }
    public CalendarView(Context c, AttributeSet a, int s) { this(c, a, s, 0); }
    public CalendarView(Context c, AttributeSet a, int s, int r) {
        super(c, a, s, r);
        Calendar lo = Calendar.getInstance(); lo.clear(); lo.set(1900, 0, 1); mMin = lo.getTimeInMillis();
        Calendar hi = Calendar.getInstance(); hi.clear(); hi.set(2100, 11, 31); mMax = hi.getTimeInMillis();
        if (a instanceof Attrs) {
            Attrs at = (Attrs) a;
            if (at.has("firstDayOfWeek")) mFirstDay = at.integer("firstDayOfWeek", mFirstDay);
            Long m = parseDate(at.text("minDate")); if (m != null) mMin = m;
            Long x = parseDate(at.text("maxDate")); if (x != null) mMax = x;
        }
        float d = Droid.res.density();
        int p8 = Math.round(8 * d), cell = Math.round(40 * d);
        LinearLayout col = new LinearLayout(c); col.setOrientation(LinearLayout.VERTICAL); col.setPadding(p8, p8, p8, p8);
        LinearLayout head = new LinearLayout(c); head.setGravity(Gravity.CENTER_VERTICAL);
        mPrevBtn = arrow(c, "‹", -1); mNextBtn = arrow(c, "›", 1);
        mTitle = new TextView(c); mTitle.setGravity(Gravity.CENTER); mTitle.setTextSize(16); mTitle.setTypeface(Typeface.DEFAULT_BOLD); mTitle.setTextColor(0xDE000000);
        head.addView(mPrevBtn, new LinearLayout.LayoutParams(cell, cell));
        head.addView(mTitle, new LinearLayout.LayoutParams(0, -2, 1));
        head.addView(mNextBtn, new LinearLayout.LayoutParams(cell, cell));
        col.addView(head, new LinearLayout.LayoutParams(-1, -2));
        mWeekdays = new LinearLayout(c);
        for (int i = 0; i < 7; i++) {
            TextView t = new TextView(c); t.setGravity(Gravity.CENTER); t.setTextSize(12); t.setTextColor(0x8A000000);
            mWeekdays.addView(t, new LinearLayout.LayoutParams(0, Math.round(32 * d), 1));
        }
        col.addView(mWeekdays, new LinearLayout.LayoutParams(-1, -2));
        for (int r0 = 0; r0 < 6; r0++) {
            LinearLayout row = new LinearLayout(c);
            for (int k = 0; k < 7; k++) {
                final int i = r0 * 7 + k;
                TextView t = new TextView(c); t.setGravity(Gravity.CENTER); t.setTextSize(14);
                t.setOnClickListener(new View.OnClickListener() { public void onClick(View v) { pick(i); } });
                mCells[i] = t;
                FrameLayout box = new FrameLayout(c);
                int dot = Math.round(36 * d);
                box.addView(t, new FrameLayout.LayoutParams(dot, dot, Gravity.CENTER));
                row.addView(box, new LinearLayout.LayoutParams(0, cell, 1));
            }
            col.addView(row, new LinearLayout.LayoutParams(-1, -2));
        }
        addView(col, new FrameLayout.LayoutParams(-1, -2));
        mShown.setTimeInMillis(mSel.getTimeInMillis());
        lab$show();
    }
    private TextView arrow(Context c, String glyph, final int by) {
        TextView b = new TextView(c); b.setText(glyph); b.setTextSize(26); b.setGravity(Gravity.CENTER); b.setTextColor(0x8A000000);
        b.setContentDescription(by < 0 ? "Previous month" : "Next month");
        b.setOnClickListener(new View.OnClickListener() { public void onClick(View v) { mShown.add(Calendar.MONTH, by); lab$show(); } });
        return b;
    }
    static Long parseDate(String s) {
        if (s == null) return null;
        try { java.text.SimpleDateFormat f = new java.text.SimpleDateFormat("MM/dd/yyyy", java.util.Locale.US); return f.parse(s.trim()).getTime(); }
        catch (Exception e) { return null; }
    }
    private static int dayKey(Calendar c) { return c.get(Calendar.YEAR) * 10000 + c.get(Calendar.MONTH) * 100 + c.get(Calendar.DAY_OF_MONTH); }
    private static int dayKey(long t) { Calendar c = Calendar.getInstance(); c.setTimeInMillis(t); return dayKey(c); }

    void lab$show() {
        if (mTitle == null) return;
        java.text.DateFormatSymbols sym = java.text.DateFormatSymbols.getInstance();
        mTitle.setText(sym.getMonths()[mShown.get(Calendar.MONTH)] + " " + mShown.get(Calendar.YEAR));
        String[] wd = sym.getShortWeekdays();
        for (int i = 0; i < 7; i++) {
            int day = (mFirstDay - 1 + i) % 7 + 1;
            String n = wd[day]; ((TextView) mWeekdays.getChildAt(i)).setText(n == null || n.isEmpty() ? "" : n.substring(0, 1).toUpperCase());
        }
        Calendar c = (Calendar) mShown.clone(); c.set(Calendar.DAY_OF_MONTH, 1);
        int lead = (c.get(Calendar.DAY_OF_WEEK) - mFirstDay + 7) % 7, days = c.getActualMaximum(Calendar.DAY_OF_MONTH);
        int sel = dayKey(mSel), today = dayKey(System.currentTimeMillis()), lo = dayKey(mMin), hi = dayKey(mMax);
        int accent = Droid.accent();
        for (int i = 0; i < 42; i++) {
            TextView t = mCells[i]; int dd = i - lead + 1;
            if (dd < 1 || dd > days) { mCellDay[i] = 0; t.setText(""); t.setBackground(null); t.setClickable(false); continue; }
            c.set(Calendar.DAY_OF_MONTH, dd); int k = dayKey(c);
            boolean ok = k >= lo && k <= hi;
            mCellDay[i] = ok ? dd : 0;
            t.setText(String.valueOf(dd)); t.setClickable(ok); t.setEnabled(ok);
            if (k == sel) { GradientDrawable g = new GradientDrawable(); g.setShape(GradientDrawable.OVAL); g.setColor(accent); t.setBackground(g); t.setTextColor(0xFFFFFFFF); t.setTypeface(Typeface.DEFAULT_BOLD); }
            else { t.setBackground(null); t.setTextColor(!ok ? 0x42000000 : k == today ? accent : 0xDE000000); t.setTypeface(k == today ? Typeface.DEFAULT_BOLD : Typeface.DEFAULT); }
        }
        Calendar first = (Calendar) mShown.clone(); first.set(Calendar.DAY_OF_MONTH, 1);
        mPrevBtn.setEnabled(dayKey(first) > lo);
        first.set(Calendar.DAY_OF_MONTH, days);
        mNextBtn.setEnabled(dayKey(first) < hi);
    }
    void pick(int cell) {
        int dd = mCellDay[cell]; if (dd == 0 || !isEnabled()) return;
        mSel.set(mShown.get(Calendar.YEAR), mShown.get(Calendar.MONTH), dd);
        lab$show();
        if (mListener != null) mListener.onSelectedDayChange(this, mSel.get(Calendar.YEAR), mSel.get(Calendar.MONTH), dd);
    }
    /** lab: moves the selection without telling the listener (DatePicker's updateDate) */
    void lab$select(int y, int m, int d) { mSel.set(y, m, d); mShown.setTimeInMillis(mSel.getTimeInMillis()); lab$show(); }
    int lab$year() { return mSel.get(Calendar.YEAR); }
    int lab$month() { return mSel.get(Calendar.MONTH); }
    int lab$day() { return mSel.get(Calendar.DAY_OF_MONTH); }

    public void setOnDateChangeListener(OnDateChangeListener l) { mListener = l; }
    public long getDate() { return mSel.getTimeInMillis(); }
    public void setDate(long date) { setDate(date, false, false); }
    public void setDate(long date, boolean animate, boolean center) {
        if (date < mMin || date > mMax) throw new IllegalArgumentException("date must be between min and max");
        mSel.setTimeInMillis(date); mShown.setTimeInMillis(date); lab$show();
    }
    public long getMinDate() { return mMin; }
    public void setMinDate(long d) { mMin = d; if (mSel.getTimeInMillis() < d) { mSel.setTimeInMillis(d); mShown.setTimeInMillis(d); } lab$show(); }
    public long getMaxDate() { return mMax; }
    public void setMaxDate(long d) { mMax = d; if (mSel.getTimeInMillis() > d) { mSel.setTimeInMillis(d); mShown.setTimeInMillis(d); } lab$show(); }
    public int getFirstDayOfWeek() { return mFirstDay; }
    public void setFirstDayOfWeek(int d) { mFirstDay = d; lab$show(); }
    public void setSelectedDateVerticalBar(int resId) {}
    public void setSelectedDateVerticalBar(android.graphics.drawable.Drawable d) {}
    @Override public CharSequence getAccessibilityClassName() { return CalendarView.class.getName(); }
}
