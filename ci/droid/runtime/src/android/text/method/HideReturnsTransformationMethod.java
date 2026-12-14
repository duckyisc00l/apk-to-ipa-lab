package android.text.method;

public class HideReturnsTransformationMethod implements TransformationMethod {
    private static HideReturnsTransformationMethod sInstance;
    public static HideReturnsTransformationMethod getInstance() { if (sInstance == null) sInstance = new HideReturnsTransformationMethod(); return sInstance; }
    public CharSequence getTransformation(CharSequence source, android.view.View view) { return source; }
    public void onFocusChanged(android.view.View v, CharSequence s, boolean f, int d, android.graphics.Rect r) {}
}
