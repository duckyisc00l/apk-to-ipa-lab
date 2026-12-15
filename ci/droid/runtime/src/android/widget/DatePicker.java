package android.widget;

import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.View;
import java.util.Calendar;
import lab.droid.*;

/**
 * Android's date picker in both of its looks: "calendar" (the default: a coloured header with
 * the chosen date over a month calendar) and "spinner" (month, day and year wheels with
 * Android's ids month, day and year, which some apps look up to restyle).
 */
public class DatePicker extends FrameLayout {
    public interface OnDateChangedListener { void onDateChanged(DatePicker view, int year, int monthOfYear, int dayOfMonth); }
    /** Android's own listener for the autofill and dialog parts */
    public interface ValidationCallback { void onValidationChanged(boolean valid); }

    public static final int MODE_SPINNER = 1, MODE_CALENDAR = 2;

    private final int mMode;
    private int mYear, mMonth, mDay;
    private OnDateChangedListener mListener;
    private final CalendarView mCalendar;
    private final LinearLayout mSpinners;
    private final NumberPicker mDayPicker, mMonthPicker, mYearPicker;
    private TextView mHeaderYear, mHeaderDate;
    private View mHeader;
    private long mMin, mMax;

    public DatePicker(Context c) { this(c, null); }
    public DatePicker(Context c, AttributeSet a) { this(c, a, 0); }
    public DatePicker(Context c, AttributeSet a, int s) { this(c, a, s, 0); }
    public DatePicker(Context c, AttributeSet a, int s, int r) { this(c, a, s, r, 0); }
    /** lab: the dialogs pick the look the way Android's themes do */
    public DatePicker(Context c, AttributeSet a, int s, int r, int mode) {
        super(c, a, s, r);
        Calendar now = Calendar.getInstance();
        mYear = now.get(Calendar.YEAR); mMonth = now.get(Calendar.MONTH); mDay = now.get(Calendar.DAY_OF_MONTH);
        boolean spinner = mode == MODE_SPINNER, calShown = false, spinShown = true;
        int firstDay = -1; Long min = null, max = null;
        if (a instanceof Attrs) {
            Attrs at = (Attrs) a;
            String m = at.get("datePickerMode");
            if (mode == 0 && m != null) spinner = "spinner".equals(m) || "1".equals(m);
            calShown = at.bool("calendarViewShown", false);
            spinShown = at.bool("spinnersShown", true);
            if (at.has("firstDayOfWeek")) firstDay = at.integer("firstDayOfWeek", 1);
            min = CalendarView.parseDate(at.text("minDate")); max = CalendarView.parseDate(at.text("maxDate"));
            if (at.has("startYear")) { Calendar x = Calendar.getInstance(); x.clear(); x.set(at.integer("startYear", 1900), 0, 1); min = x.getTimeInMillis(); }
            if (at.has("endYear")) { Calendar x = Calendar.getInstance(); x.clear(); x.set(at.integer("endYear", 2100), 11, 31); max = x.getTimeInMillis(); }
        }
        mMode = spinner ? MODE_SPINNER : MODE_CALENDAR;
        float d = Droid.res.density();
        mCalendar = new CalendarView(c);
        if (firstDay > 0) mCalendar.setFirstDayOfWeek(firstDay);
        if (min != null) mCalendar.setMinDate(min);
        if (max != null) mCalendar.setMaxDate(max);
        mMin = mCalendar.getMinDate(); mMax = mCalendar.getMaxDate();
        mCalendar.setOnDateChangeListener(new CalendarView.OnDateChangeListener() { public void onSelectedDayChange(CalendarView v, int y, int m, int dd) { set(y, m, dd, true, false); } });

        mSpinners = new LinearLayout(c); mSpinners.setGravity(Gravity.CENTER);
        mMonthPicker = new NumberPicker(c); mMonthPicker.setId(Framework.id("id", "month"));
        mDayPicker = new NumberPicker(c); mDayPicker.setId(Framework.id("id", "day"));
        mYearPicker = new NumberPicker(c); mYearPicker.setId(Framework.id("id", "year"));
        String[] months = java.text.DateFormatSymbols.getInstance().getShortMonths();
        String[] twelve = new String[12]; System.arraycopy(months, 0, twelve, 0, 12);
        mMonthPicker.setMinValue(0); mMonthPicker.setMaxValue(11); mMonthPicker.setDisplayedValues(twelve);
        mDayPicker.setFormatter(new NumberPicker.Formatter() { public String format(int v) { return v < 10 ? "0" + v : String.valueOf(v); } });
        NumberPicker.OnValueChangeListener spin = new NumberPicker.OnValueChangeListener() { public void onValueChange(NumberPicker p, int o, int n) { fromSpinners(p, o, n); } };
        mMonthPicker.setOnValueChangedListener(spin); mDayPicker.setOnValueChangedListener(spin); mYearPicker.setOnValueChangedListener(spin);
        int gap = Math.round(8 * d);
        for (NumberPicker p : order()) { LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-2, -2); lp.leftMargin = lp.rightMargin = gap; mSpinners.addView(p, lp); }

        LinearLayout col = new LinearLayout(c); col.setOrientation(LinearLayout.VERTICAL);
        if (mMode == MODE_CALENDAR) {
            LinearLayout head = new LinearLayout(c); head.setOrientation(LinearLayout.VERTICAL); head.setBackgroundColor(Droid.accent());
            int p24 = Math.round(24 * d), p16 = Math.round(16 * d);
            head.setPadding(p24, p16, p24, p16);
            mHeaderYear = new TextView(c); mHeaderYear.setTextSize(16); mHeaderYear.setTextColor(0xB3FFFFFF);
            mHeaderDate = new TextView(c); mHeaderDate.setTextSize(32); mHeaderDate.setTextColor(0xFFFFFFFF); mHeaderDate.setTypeface(Typeface.DEFAULT_BOLD);
            head.addView(mHeaderYear, new LinearLayout.LayoutParams(-2, -2)); head.addView(mHeaderDate, new LinearLayout.LayoutParams(-2, -2));
            mHeader = head;
            col.addView(head, new LinearLayout.LayoutParams(-1, -2));
            col.addView(mCalendar, new LinearLayout.LayoutParams(-1, -2));
        } else {
            col.addView(mSpinners, new LinearLayout.LayoutParams(-1, -2));
            col.addView(mCalendar, new LinearLayout.LayoutParams(-1, -2));
            mSpinners.setVisibility(spinShown ? VISIBLE : GONE);
            mCalendar.setVisibility(calShown ? VISIBLE : GONE);
        }
        addView(col, new FrameLayout.LayoutParams(-1, -2));
        set(mYear, mMonth, mDay, false, false);
    }
    /** month, day, year in the order the language writes them */
    private NumberPicker[] order() {
        String p = "MdY";
        try {
            java.text.DateFormat f = java.text.DateFormat.getDateInstance(java.text.DateFormat.SHORT);
            if (f instanceof java.text.SimpleDateFormat) p = ((java.text.SimpleDateFormat) f).toPattern();
        } catch (Throwable t) {}
        int mi = p.indexOf('M'), di = p.indexOf('d'), yi = p.indexOf('y');
        if (mi < 0 || di < 0 || yi < 0) return new NumberPicker[] { mMonthPicker, mDayPicker, mYearPicker };
        NumberPicker[] r = { mMonthPicker, mDayPicker, mYearPicker };
        final int[] at = { mi, di, yi };
        for (int i = 0; i < 3; i++) for (int j = i + 1; j < 3; j++) if (at[j] < at[i]) { int t = at[i]; at[i] = at[j]; at[j] = t; NumberPicker q = r[i]; r[i] = r[j]; r[j] = q; }
        return r;
    }
    private void fromSpinners(NumberPicker p, int old, int now) {
        int y = mYearPicker.getValue(), m = mMonthPicker.getValue(), dd = mDayPicker.getValue();
        // as Android: wrapping the day or month wheel carries into the month or year
        if (p == mDayPicker) {
            int max = days(y, m);
            if (old == max && now == 1) { m++; if (m > 11) { m = 0; y++; } }
            else if (old == 1 && now == max) { m--; if (m < 0) { m = 11; y--; } dd = days(y, m); }
        } else if (p == mMonthPicker) {
            if (old == 11 && now == 0) y++; else if (old == 0 && now == 11) y--;
        }
        set(y, m, dd, true, true);
    }
    private static int days(int y, int m) { Calendar c = Calendar.getInstance(); c.clear(); c.set(y, m, 1); return c.getActualMaximum(Calendar.DAY_OF_MONTH); }

    private void set(int y, int m, int dd, boolean notify, boolean fromWheel) {
        Calendar c = Calendar.getInstance(); c.clear(); c.set(y, m, 1);
        c.set(Calendar.DAY_OF_MONTH, Math.min(dd, c.getActualMaximum(Calendar.DAY_OF_MONTH)));
        long t = c.getTimeInMillis();
        if (t < mMin) c.setTimeInMillis(mMin); else if (t > mMax) c.setTimeInMillis(mMax);
        boolean changed = c.get(Calendar.YEAR) != mYear || c.get(Calendar.MONTH) != mMonth || c.get(Calendar.DAY_OF_MONTH) != mDay;
        mYear = c.get(Calendar.YEAR); mMonth = c.get(Calendar.MONTH); mDay = c.get(Calendar.DAY_OF_MONTH);
        lab$show();
        if (notify && changed && mListener != null) mListener.onDateChanged(this, mYear, mMonth, mDay);
    }
    private void lab$show() {
        Calendar lo = Calendar.getInstance(); lo.setTimeInMillis(mMin);
        Calendar hi = Calendar.getInstance(); hi.setTimeInMillis(mMax);
        mYearPicker.setMinValue(lo.get(Calendar.YEAR)); mYearPicker.setMaxValue(hi.get(Calendar.YEAR)); mYearPicker.setWrapSelectorWheel(false);
        mYearPicker.setValue(mYear);
        mMonthPicker.setValue(mMonth);
        mDayPicker.setMinValue(1); mDayPicker.setMaxValue(days(mYear, mMonth)); mDayPicker.setValue(mDay);
        if (mCalendar.lab$year() != mYear || mCalendar.lab$month() != mMonth || mCalendar.lab$day() != mDay) mCalendar.lab$select(mYear, mMonth, mDay);
        if (mHeaderDate != null) {
            Calendar c = Calendar.getInstance(); c.clear(); c.set(mYear, mMonth, mDay);
            mHeaderYear.setText(String.valueOf(mYear));
            mHeaderDate.setText(new java.text.SimpleDateFormat("EEE, MMM d").format(c.getTime()));
        }
    }

    // ---- Android's API ----
    public void init(int year, int monthOfYear, int dayOfMonth, OnDateChangedListener l) { set(year, monthOfYear, dayOfMonth, false, false); mListener = l; }
    public void setOnDateChangedListener(OnDateChangedListener l) { mListener = l; }
    public void updateDate(int year, int month, int dayOfMonth) { set(year, month, dayOfMonth, true, false); }
    public int getYear() { return mYear; }
    public int getMonth() { return mMonth; }
    public int getDayOfMonth() { return mDay; }
    public long getMinDate() { return mMin; }
    public void setMinDate(long d) { mCalendar.setMinDate(d); mMin = d; set(mYear, mMonth, mDay, false, false); }
    public long getMaxDate() { return mMax; }
    public void setMaxDate(long d) { mCalendar.setMaxDate(d); mMax = d; set(mYear, mMonth, mDay, false, false); }
    @Override public void setEnabled(boolean e) {
        super.setEnabled(e);
        if (mCalendar == null) return;
        mCalendar.setEnabled(e); mDayPicker.setEnabled(e); mMonthPicker.setEnabled(e); mYearPicker.setEnabled(e);
    }
    public void setFirstDayOfWeek(int d) {
        if (d < Calendar.SUNDAY || d > Calendar.SATURDAY) throw new IllegalArgumentException("firstDayOfWeek must be between 1 and 7");
        mCalendar.setFirstDayOfWeek(d);
    }
    public int getFirstDayOfWeek() { return mCalendar.getFirstDayOfWeek(); }
    public boolean getCalendarViewShown() { return mCalendar.getVisibility() == VISIBLE; }
    public CalendarView getCalendarView() { return mCalendar; }
    public void setCalendarViewShown(boolean shown) { if (mMode == MODE_SPINNER) mCalendar.setVisibility(shown ? VISIBLE : GONE); }
    public boolean getSpinnersShown() { return mMode == MODE_SPINNER && mSpinners.getVisibility() == VISIBLE; }
    public void setSpinnersShown(boolean shown) { if (mMode == MODE_SPINNER) mSpinners.setVisibility(shown ? VISIBLE : GONE); }
    public void setValidationCallback(ValidationCallback cb) {}
    @Override public CharSequence getAccessibilityClassName() { return DatePicker.class.getName(); }
}
