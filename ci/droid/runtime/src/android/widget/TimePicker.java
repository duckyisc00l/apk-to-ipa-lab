package android.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.Gravity;
import java.util.Calendar;
import lab.droid.*;

/**
 * Android's time picker as hour, minute and AM/PM wheels, with Android's ids hour, minute
 * and amPm. (Android's default look is a clock face; the wheels pick the same times.)
 */
public class TimePicker extends FrameLayout {
    public interface OnTimeChangedListener { void onTimeChanged(TimePicker view, int hourOfDay, int minute); }

    private int mHour, mMinute;
    private boolean m24;
    private OnTimeChangedListener mListener;
    private final NumberPicker mHourPicker, mMinutePicker, mAmPm;
    private final TextView mDivider;

    public TimePicker(Context c) { this(c, null); }
    public TimePicker(Context c, AttributeSet a) { this(c, a, 0); }
    public TimePicker(Context c, AttributeSet a, int s) { this(c, a, s, 0); }
    public TimePicker(Context c, AttributeSet a, int s, int r) {
        super(c, a, s, r);
        Calendar now = Calendar.getInstance();
        mHour = now.get(Calendar.HOUR_OF_DAY); mMinute = now.get(Calendar.MINUTE);
        m24 = android.text.format.DateFormat.is24HourFormat(c);
        float d = Droid.res.density();
        LinearLayout row = new LinearLayout(c); row.setGravity(Gravity.CENTER);
        mHourPicker = new NumberPicker(c); mHourPicker.setId(Framework.id("id", "hour"));
        mMinutePicker = new NumberPicker(c); mMinutePicker.setId(Framework.id("id", "minute"));
        mAmPm = new NumberPicker(c); mAmPm.setId(Framework.id("id", "amPm"));
        mDivider = new TextView(c); mDivider.setText(":"); mDivider.setTextSize(20); mDivider.setGravity(Gravity.CENTER); mDivider.setTextColor(0xDE000000);
        mDivider.setId(Framework.id("id", "divider"));
        NumberPicker.Formatter two = new NumberPicker.Formatter() { public String format(int v) { return v < 10 ? "0" + v : String.valueOf(v); } };
        mMinutePicker.setMinValue(0); mMinutePicker.setMaxValue(59); mMinutePicker.setFormatter(two);
        String[] ampm = java.text.DateFormatSymbols.getInstance().getAmPmStrings();
        mAmPm.setMinValue(0); mAmPm.setMaxValue(1); mAmPm.setDisplayedValues(new String[] { ampm[0], ampm[1] });
        mHourPicker.setOnValueChangedListener(new NumberPicker.OnValueChangeListener() { public void onValueChange(NumberPicker p, int o, int n) {
            int h;
            if (m24) h = n;
            else {
                boolean pm = mHour >= 12;
                // as Android: going past 11 to 12 (or back) flips AM and PM
                if ((o == 11 && n == 12) || (o == 12 && n == 11)) pm = !pm;
                h = (n % 12) + (pm ? 12 : 0);
            }
            change(h, mMinute);
        }});
        mMinutePicker.setOnValueChangedListener(new NumberPicker.OnValueChangeListener() { public void onValueChange(NumberPicker p, int o, int n) { change(mHour, n); } });
        mAmPm.setOnValueChangedListener(new NumberPicker.OnValueChangeListener() { public void onValueChange(NumberPicker p, int o, int n) { change(mHour % 12 + (n == 1 ? 12 : 0), mMinute); } });
        int gap = Math.round(4 * d);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-2, -2); lp.leftMargin = lp.rightMargin = gap;
        row.addView(mHourPicker, lp);
        row.addView(mDivider, new LinearLayout.LayoutParams(-2, -2));
        LinearLayout.LayoutParams lp2 = new LinearLayout.LayoutParams(-2, -2); lp2.leftMargin = lp2.rightMargin = gap;
        row.addView(mMinutePicker, lp2);
        LinearLayout.LayoutParams lp3 = new LinearLayout.LayoutParams(-2, -2); lp3.leftMargin = Math.round(12 * d);
        row.addView(mAmPm, lp3);
        addView(row, new FrameLayout.LayoutParams(-1, -2, Gravity.CENTER));
        lab$show();
    }
    private void change(int h, int m) {
        if (h == mHour && m == mMinute) return;
        mHour = h; mMinute = m; lab$show();
        if (mListener != null) mListener.onTimeChanged(this, mHour, mMinute);
    }
    private void lab$show() {
        if (mHourPicker == null) return;
        if (m24) { mHourPicker.setDisplayedValues(null); mHourPicker.setMinValue(0); mHourPicker.setMaxValue(23); mHourPicker.setValue(mHour); mHourPicker.setFormatter(new NumberPicker.Formatter() { public String format(int v) { return v < 10 ? "0" + v : String.valueOf(v); } }); }
        else { mHourPicker.setFormatter(null); mHourPicker.setMinValue(1); mHourPicker.setMaxValue(12); mHourPicker.setValue(mHour % 12 == 0 ? 12 : mHour % 12); }
        mMinutePicker.setValue(mMinute);
        mAmPm.setVisibility(m24 ? GONE : VISIBLE);
        mAmPm.setValue(mHour >= 12 ? 1 : 0);
    }

    // ---- Android's API ----
    public void setHour(int h) { if (h < 0 || h > 23) return; change(h, mMinute); }
    public int getHour() { return mHour; }
    public void setMinute(int m) { if (m < 0 || m > 59) return; change(mHour, m); }
    public int getMinute() { return mMinute; }
    public void setCurrentHour(Integer h) { setHour(h == null ? 0 : h); }
    public Integer getCurrentHour() { return mHour; }
    public void setCurrentMinute(Integer m) { setMinute(m == null ? 0 : m); }
    public Integer getCurrentMinute() { return mMinute; }
    public void setIs24HourView(Boolean is24) { m24 = is24 != null && is24; lab$show(); }
    public boolean is24HourView() { return m24; }
    public void setOnTimeChangedListener(OnTimeChangedListener l) { mListener = l; }
    @Override public void setEnabled(boolean e) {
        super.setEnabled(e);
        if (mHourPicker == null) return;
        mHourPicker.setEnabled(e); mMinutePicker.setEnabled(e); mAmPm.setEnabled(e);
    }
    public boolean validateInput() { return true; }
    @Override public CharSequence getAccessibilityClassName() { return TimePicker.class.getName(); }
}
