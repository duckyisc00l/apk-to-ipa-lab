package android.view.animation;

import android.view.View;
import java.util.*;

public class AnimationSet extends Animation {
    private final List<Animation> mAnims = new ArrayList<Animation>();
    private final boolean mShare;
    public AnimationSet(boolean shareInterpolator) { mShare = shareInterpolator; }
    public AnimationSet(android.content.Context c, android.util.AttributeSet a) { this(true); }
    public void addAnimation(Animation a) { mAnims.add(a); if (a.mDuration + a.mStartOffset > mDuration) mDuration = a.mDuration + a.mStartOffset; }
    public List<Animation> getAnimations() { return mAnims; }
    @Override public void setDuration(long d) { super.setDuration(d); for (Animation a : mAnims) a.setDuration(d); }
    void lab$begin(View v) { for (Animation a : mAnims) a.lab$begin(v); }
    void lab$set(View v, float f) {
        long total = Math.max(1, mDuration);
        for (Animation a : mAnims) {
            float t = (f * total - a.mStartOffset) / Math.max(1, a.mDuration);
            t = Math.max(0, Math.min(1, t));
            a.lab$set(v, mShare ? t : a.mInterp.getInterpolation(t));
        }
    }
    void lab$restore(View v) { for (Animation a : mAnims) a.lab$restore(v); }
    @Override public void lab$run(View v) { if (!mShare) setInterpolator(new LinearInterpolator()); super.lab$run(v); }
}
