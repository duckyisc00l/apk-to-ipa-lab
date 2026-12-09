package android.text.method;

public class PasswordTransformationMethod implements TransformationMethod {
    private static PasswordTransformationMethod sInstance;
    public static PasswordTransformationMethod getInstance() { if (sInstance == null) sInstance = new PasswordTransformationMethod(); return sInstance; }
    public CharSequence getTransformation(CharSequence source, android.view.View view) { return source; }
    public void onFocusChanged(android.view.View v, CharSequence s, boolean f, int d, android.graphics.Rect r) {}
}
