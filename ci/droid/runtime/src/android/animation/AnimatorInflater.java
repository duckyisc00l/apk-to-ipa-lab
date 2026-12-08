package android.animation;

import android.content.Context;
import lab.droid.Droid;

public class AnimatorInflater {
    public static Animator loadAnimator(Context c, int id) { Droid.missing("AnimatorInflater.loadAnimator"); return new AnimatorSet(); }
    public static StateListAnimator loadStateListAnimator(Context c, int id) { return new StateListAnimator(); }
}
