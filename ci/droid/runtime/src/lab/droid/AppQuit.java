package lab.droid;

/** Thrown by the app's System.exit: on Android nothing after exit runs, and an iPhone app can't quit itself, so the call
 *  that asked to quit ends here and the app keeps running. Error reports pass over it quietly. */
public final class AppQuit extends Error {
    public final int code;
    public AppQuit(int code) { super("the app asked to quit (System.exit(" + code + "))"); this.code = code; }
    @Override public synchronized Throwable fillInStackTrace() { return this; }
}
