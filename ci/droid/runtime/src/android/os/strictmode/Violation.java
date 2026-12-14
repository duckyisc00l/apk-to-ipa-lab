package android.os.strictmode;

/** A StrictMode finding (never raised on iPhone). */
public abstract class Violation extends Throwable {
    protected Violation(String message) { super(message); }
}
