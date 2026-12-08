package android.animation;

public class ArgbEvaluator implements TypeEvaluator {
    private static final ArgbEvaluator sInstance = new ArgbEvaluator();
    public static ArgbEvaluator getInstance() { return sInstance; }
    public Object evaluate(float f, Object start, Object end) {
        int s = (Integer) start, e = (Integer) end;
        int a = (s >>> 24) + Math.round(f * ((e >>> 24) - (s >>> 24))), r = ((s >> 16) & 0xff) + Math.round(f * (((e >> 16) & 0xff) - ((s >> 16) & 0xff)));
        int g = ((s >> 8) & 0xff) + Math.round(f * (((e >> 8) & 0xff) - ((s >> 8) & 0xff))), b = (s & 0xff) + Math.round(f * ((e & 0xff) - (s & 0xff)));
        return (a << 24) | (r << 16) | (g << 8) | b;
    }
}
