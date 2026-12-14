package android.window;

import android.content.Context;

public final class SplashScreenView extends android.widget.FrameLayout {
    public SplashScreenView(Context c) { super(c); }
    public android.view.View getIconView() { return null; }
    public long getIconAnimationDuration() { return 0; }
    public void remove() { if (getParent() instanceof android.view.ViewGroup) ((android.view.ViewGroup) getParent()).removeView(this); }
}
