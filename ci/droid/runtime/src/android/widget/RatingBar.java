package android.widget;

import android.content.Context;
import android.util.AttributeSet;
import lab.droid.Attrs;

/** Stars shown as a slider: numStars steps. */
public class RatingBar extends AbsSeekBar {
    public interface OnRatingBarChangeListener { void onRatingChanged(RatingBar bar, float rating, boolean fromUser); }
    private int mStars = 5; private float mStep = 0.5f; private OnRatingBarChangeListener mL;
    public RatingBar(Context c) { this(c, null); }
    public RatingBar(Context c, AttributeSet a) { this(c, a, 0); }
    public RatingBar(Context c, AttributeSet a, int s) { this(c, a, s, 0); }
    public RatingBar(Context c, AttributeSet a, int s, int r) {
        super(c, a, s, r); mIndeterminate = false; mHorizontal = true;
        if (a instanceof Attrs) { mStars = ((Attrs) a).integer("numStars", 5); mStep = ((Attrs) a).number("stepSize", 0.5f); setRating(((Attrs) a).number("rating", 0)); }
        setMax(Math.round(mStars / mStep));
    }
    @Override protected String lab$kind() { return "seek"; }
    public void setRating(float r) { setProgress(Math.round(r / mStep)); if (mL != null) mL.onRatingChanged(this, r, false); }
    public float getRating() { return getProgress() * mStep; }
    public void setNumStars(int n) { mStars = n; setMax(Math.round(n / mStep)); }
    public int getNumStars() { return mStars; }
    public void setStepSize(float s) { mStep = s; setMax(Math.round(mStars / s)); }
    public float getStepSize() { return mStep; }
    public void setIsIndicator(boolean i) { setEnabled(!i); }
    public void setOnRatingBarChangeListener(OnRatingBarChangeListener l) { mL = l; }
}
