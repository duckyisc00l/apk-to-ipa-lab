package android.webkit;
public abstract class WebViewDatabase {
    private static final WebViewDatabase INSTANCE = new WebViewDatabase() {};
    public static WebViewDatabase getInstance(android.content.Context c) { return INSTANCE; }
    public boolean hasUsernamePassword() { return false; } public void clearUsernamePassword() {}
    public boolean hasHttpAuthUsernamePassword() { return false; } public void clearHttpAuthUsernamePassword() {}
    public boolean hasFormData() { return false; } public void clearFormData() {}
}
