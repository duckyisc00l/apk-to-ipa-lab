package android.system;

import java.io.IOException;
import java.net.SocketException;

public final class ErrnoException extends Exception {
    private final String functionName;
    public final int errno;
    public ErrnoException(String functionName, int errno) { this(functionName, errno, null); }
    public ErrnoException(String functionName, int errno, Throwable cause) { super(functionName + " failed: " + OsConstants.errnoName(errno), cause); this.functionName = functionName; this.errno = errno; }
    public IOException rethrowAsIOException() throws IOException { throw new IOException(getMessage(), this); }
    public SocketException rethrowAsSocketException() throws SocketException { SocketException e = new SocketException(getMessage()); e.initCause(this); throw e; }
}
