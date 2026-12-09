package android.os;

import java.util.concurrent.*;
import lab.droid.Droid;

/** The old AsyncTask: doInBackground on a worker thread, the other steps on the main thread. */
public abstract class AsyncTask<Params, Progress, Result> {
    public enum Status { PENDING, RUNNING, FINISHED }
    public static final Executor THREAD_POOL_EXECUTOR = Executors.newCachedThreadPool();
    public static final Executor SERIAL_EXECUTOR = Executors.newSingleThreadExecutor();
    private static volatile Executor sDefault = SERIAL_EXECUTOR;
    private volatile Status mStatus = Status.PENDING;
    private volatile boolean mCancelled;
    private final FutureTask<Result> mFuture;
    private Params[] mParams;

    public AsyncTask() {
        mFuture = new FutureTask<Result>(new Callable<Result>() { public Result call() throws Exception { return doInBackground(mParams); } }) {
            @Override protected void done() {
                Result r = null; Throwable err = null;
                try { if (!isCancelled()) r = get(); } catch (ExecutionException e) { err = e.getCause(); } catch (Throwable e) { }
                final Result fr = r; final Throwable fe = err;
                Droid.be.post(new Runnable() { public void run() {
                    mStatus = Status.FINISHED;
                    if (fe != null) { Droid.report("AsyncTask.doInBackground", fe); return; }
                    Droid.guard("AsyncTask", new Runnable() { public void run() { if (mCancelled) onCancelled(fr); else onPostExecute(fr); } });
                }}, 0);
            }
        };
    }
    public AsyncTask(Looper l) { this(); }
    public AsyncTask(Handler h) { this(); }
    protected abstract Result doInBackground(Params... params);
    protected void onPreExecute() {}
    protected void onPostExecute(Result result) {}
    protected void onProgressUpdate(Progress... values) {}
    protected void onCancelled(Result result) { onCancelled(); }
    protected void onCancelled() {}
    public final Status getStatus() { return mStatus; }
    public final boolean isCancelled() { return mCancelled; }
    public final boolean cancel(boolean interrupt) { mCancelled = true; return mFuture.cancel(interrupt); }
    public final Result get() throws InterruptedException, ExecutionException { return mFuture.get(); }
    public final Result get(long t, TimeUnit u) throws InterruptedException, ExecutionException, TimeoutException { return mFuture.get(t, u); }
    @SafeVarargs public final AsyncTask<Params, Progress, Result> execute(Params... params) { return executeOnExecutor(sDefault, params); }
    @SafeVarargs public final AsyncTask<Params, Progress, Result> executeOnExecutor(Executor exec, Params... params) {
        if (mStatus != Status.PENDING) throw new IllegalStateException(mStatus == Status.RUNNING ? "Cannot execute task: the task is already running." : "Cannot execute task: the task has already been executed (a task can be executed only once)");
        mStatus = Status.RUNNING;
        onPreExecute();
        mParams = params;
        exec.execute(mFuture);
        return this;
    }
    public static void execute(Runnable r) { sDefault.execute(r); }
    @SafeVarargs protected final void publishProgress(final Progress... values) {
        if (mCancelled) return;
        Droid.be.post(new Runnable() { public void run() { Droid.guard("onProgressUpdate", new Runnable() { public void run() { onProgressUpdate(values); } }); } }, 0);
    }
}
