package android.accounts;
public class AccountsException extends Exception { public AccountsException() {} public AccountsException(String m) { super(m); } public AccountsException(String m, Throwable t) { super(m, t); } public AccountsException(Throwable t) { super(t); } }
