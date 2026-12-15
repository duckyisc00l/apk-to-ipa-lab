package android.app;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.widget.DatePicker;
import java.util.Calendar;

/** Android's date dialog: a DatePicker with OK and Cancel; OK reports the date to the listener. */
public class DatePickerDialog extends AlertDialog implements DialogInterface.OnClickListener, DatePicker.OnDateChangedListener {
    public interface OnDateSetListener { void onDateSet(DatePicker view, int year, int month, int dayOfMonth); }
    private final DatePicker mPicker;
    private OnDateSetListener mListener;

    public DatePickerDialog(Context c) { this(c, 0, null, -1, -1, -1); }
    public DatePickerDialog(Context c, int themeResId) { this(c, themeResId, null, -1, -1, -1); }
    public DatePickerDialog(Context c, OnDateSetListener l, int year, int month, int day) { this(c, 0, l, year, month, day); }
    public DatePickerDialog(Context c, int themeResId, OnDateSetListener l, int year, int month, int day) {
        super(c, themeResId);
        mListener = l;
        // Holo and the older themes show the wheels; Material themes show the calendar
        int mode = themeResId >= THEME_TRADITIONAL && themeResId <= THEME_DEVICE_DEFAULT_LIGHT ? DatePicker.MODE_SPINNER : DatePicker.MODE_CALENDAR;
        mPicker = new DatePicker(c, null, 0, 0, mode);
        if (year < 0) { Calendar now = Calendar.getInstance(); year = now.get(Calendar.YEAR); month = now.get(Calendar.MONTH); day = now.get(Calendar.DAY_OF_MONTH); }
        mPicker.init(year, month, day, this);
        setView(mPicker);
        setButton(BUTTON_POSITIVE, "OK", this);
        setButton(BUTTON_NEGATIVE, "Cancel", this);
    }
    public void onDateChanged(DatePicker view, int year, int month, int dayOfMonth) {}
    public void setOnDateSetListener(OnDateSetListener l) { mListener = l; }
    public void onClick(DialogInterface d, int which) {
        if (which == BUTTON_POSITIVE && mListener != null) { mPicker.clearFocus(); mListener.onDateSet(mPicker, mPicker.getYear(), mPicker.getMonth(), mPicker.getDayOfMonth()); }
        else if (which == BUTTON_NEGATIVE) cancel();
    }
    public DatePicker getDatePicker() { return mPicker; }
    public void updateDate(int year, int month, int dayOfMonth) { mPicker.updateDate(year, month, dayOfMonth); }
    @Override public Bundle onSaveInstanceState() {
        Bundle b = super.onSaveInstanceState();
        b.putInt("year", mPicker.getYear()); b.putInt("month", mPicker.getMonth()); b.putInt("day", mPicker.getDayOfMonth());
        return b;
    }
    @Override public void onRestoreInstanceState(Bundle b) {
        super.onRestoreInstanceState(b);
        if (b != null && b.containsKey("year")) mPicker.init(b.getInt("year"), b.getInt("month"), b.getInt("day"), this);
    }
}
