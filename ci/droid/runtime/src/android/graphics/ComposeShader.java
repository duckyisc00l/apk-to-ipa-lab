package android.graphics;

public class ComposeShader extends Shader {
    private final Shader mA;
    public ComposeShader(Shader a, Shader b, PorterDuff.Mode m) { mA = a; }
    public ComposeShader(Shader a, Shader b, Xfermode m) { mA = a; }
    public ComposeShader(Shader a, Shader b, BlendMode m) { mA = a; }
    @Override public int lab$color() { return mA == null ? 0 : mA.lab$color(); }
}
