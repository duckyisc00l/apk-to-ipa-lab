package android.accounts;
import java.util.concurrent.TimeUnit;
public interface AccountManagerFuture<V> {
    boolean cancel(boolean mayInterrupt);
    boolean isCancelled();
    boolean isDone();
    V getResult() throws OperationCanceledException, java.io.IOException, AuthenticatorException;
    V getResult(long timeout, TimeUnit unit) throws OperationCanceledException, java.io.IOException, AuthenticatorException;
}
