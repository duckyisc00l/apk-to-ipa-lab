package android.accounts;
public class AuthenticatorException extends AccountsException { public AuthenticatorException() {} public AuthenticatorException(String m) { super(m); } public AuthenticatorException(String m, Throwable t) { super(m, t); } public AuthenticatorException(Throwable t) { super(t); } }
