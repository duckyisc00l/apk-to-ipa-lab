package android.app;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.widget.TimePicker;

/** Android's time dialog: a TimePicker with OK and Cancel; OK reports the time to the listener. */
public class TimePickerDialog extends AlertDialog implements DialogInterface.OnClickListener, TimePicker.OnTimeChangedListener {
    public interface OnTimeSetListener { void onTimeSet(TimePicker view, int hourOfDay, int minute); }
    private final TimePicker mPicker;
    private final OnTimeSetListener mListener;

    public TimePickerDialog(Context c, OnTimeSetListener l, int hourOfDay, int minute, boolean is24HourView) { this(c, 0, l, hourOfDay, minute, is24HourView); }
    public TimePickerDialog(Context c, int themeResId, OnTimeSetListener l, int hourOfDay, int minute, boolean is24HourView) {
        super(c, themeResId);
        mListener = l;
        mPicker = new TimePicker(c);
        mPicker.setIs24HourView(is24HourView);
        mPicker.setHour(hourOfDay); mPicker.setMinute(minute);
        mPicker.setOnTimeChangedListener(this);
        setView(mPicker);
        setButton(BUTTON_POSITIVE, "OK", this);
        setButton(BUTTON_NEGATIVE, "Cancel", this);
    }
    public void onTimeChanged(TimePicker view, int hourOfDay, int minute) {}
    @Override public void show() { super.show(); }
    public void onClick(DialogInterface d, int which) {
        if (which == BUTTON_POSITIVE && mListener != null) { mPicker.clearFocus(); mListener.onTimeSet(mPicker, mPicker.getHour(), mPicker.getMinute()); }
        else if (which == BUTTON_NEGATIVE) cancel();
    }
    public void updateTime(int hourOfDay, int minuteOfHour) { mPicker.setHour(hourOfDay); mPicker.setMinute(minuteOfHour); }
    @Override public Bundle onSaveInstanceState() {
        Bundle b = super.onSaveInstanceState();
        b.putInt("hour", mPicker.getHour()); b.putInt("minute", mPicker.getMinute()); b.putBoolean("is24hour", mPicker.is24HourView());
        return b;
    }
    @Override public void onRestoreInstanceState(Bundle b) {
        super.onRestoreInstanceState(b);
        if (b == null || !b.containsKey("hour")) return;
        mPicker.setIs24HourView(b.getBoolean("is24hour")); mPicker.setHour(b.getInt("hour")); mPicker.setMinute(b.getInt("minute"));
    }
}
