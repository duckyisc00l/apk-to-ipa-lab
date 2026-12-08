package android.content;

public class OperationApplicationException extends Exception {
    private final int mNumSuccessful;
    public OperationApplicationException() { mNumSuccessful = 0; }
    public OperationApplicationException(String m) { super(m); mNumSuccessful = 0; }
    public OperationApplicationException(String m, Throwable c) { super(m, c); mNumSuccessful = 0; }
    public OperationApplicationException(Throwable c) { super(c); mNumSuccessful = 0; }
    public OperationApplicationException(int n) { mNumSuccessful = n; }
    public OperationApplicationException(String m, int n) { super(m); mNumSuccessful = n; }
    public int getNumSuccessfulYieldPoints() { return mNumSuccessful; }
}
