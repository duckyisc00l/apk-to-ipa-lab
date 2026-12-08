package android.webkit;
public class ConsoleMessage {
    public enum MessageLevel { TIP, LOG, WARNING, ERROR, DEBUG }
    private final String mMessage, mSource; private final int mLine; private final MessageLevel mLevel;
    public ConsoleMessage(String message, String sourceId, int lineNumber, MessageLevel level) { mMessage = message; mSource = sourceId; mLine = lineNumber; mLevel = level; }
    public MessageLevel messageLevel() { return mLevel; }
    public String message() { return mMessage; }
    public String sourceId() { return mSource; }
    public int lineNumber() { return mLine; }
}
