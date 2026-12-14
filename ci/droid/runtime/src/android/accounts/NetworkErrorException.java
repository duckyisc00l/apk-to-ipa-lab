package android.accounts;
public class NetworkErrorException extends AccountsException { public NetworkErrorException() {} public NetworkErrorException(String m) { super(m); } public NetworkErrorException(String m, Throwable t) { super(m, t); } public NetworkErrorException(Throwable t) { super(t); } }
