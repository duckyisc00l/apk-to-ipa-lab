package android.view.animation;

public class LayoutAnimationController {
    public static final int ORDER_NORMAL = 0, ORDER_REVERSE = 1, ORDER_RANDOM = 2;
    public static class AnimationParameters { public int count, index; }
    private Animation mAnim;
    public LayoutAnimationController(Animation a) { mAnim = a; }
    public LayoutAnimationController(Animation a, float delay) { mAnim = a; }
    public void setAnimation(Animation a) { mAnim = a; }
    public Animation getAnimation() { return mAnim; }
    public void setDelay(float d) {}
    public void setOrder(int o) {}
    public void start() {}
}
