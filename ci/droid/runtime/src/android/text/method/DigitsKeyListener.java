package android.text.method;

import android.text.InputType;

public class DigitsKeyListener implements KeyListener {
    private final boolean mSigned, mDecimal;
    public DigitsKeyListener() { this(false, false); }
    public DigitsKeyListener(boolean signed, boolean decimal) { mSigned = signed; mDecimal = decimal; }
    public static DigitsKeyListener getInstance() { return new DigitsKeyListener(); }
    public static DigitsKeyListener getInstance(boolean signed, boolean decimal) { return new DigitsKeyListener(signed, decimal); }
    public static DigitsKeyListener getInstance(String accepted) { return new DigitsKeyListener(accepted.contains("-"), accepted.contains(".")); }
    public static DigitsKeyListener getInstance(java.util.Locale l) { return new DigitsKeyListener(); }
    public int getInputType() { return InputType.TYPE_CLASS_NUMBER | (mSigned ? InputType.TYPE_NUMBER_FLAG_SIGNED : 0) | (mDecimal ? InputType.TYPE_NUMBER_FLAG_DECIMAL : 0); }
}
