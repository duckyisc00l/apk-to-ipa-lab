package android.text.method;

public class LinkMovementMethod extends ScrollingMovementMethod {
    private static LinkMovementMethod sInstance;
    public static MovementMethod getInstance() { if (sInstance == null) sInstance = new LinkMovementMethod(); return sInstance; }
}
