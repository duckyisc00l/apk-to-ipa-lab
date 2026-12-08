package android.accounts;
public class OperationCanceledException extends AccountsException { public OperationCanceledException() {} public OperationCanceledException(String m) { super(m); } public OperationCanceledException(String m, Throwable t) { super(m, t); } public OperationCanceledException(Throwable t) { super(t); } }
