package android.content;

import android.database.Cursor;
import android.net.Uri;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;

/**
 * Runs ContentResolver queries and changes on a worker thread and calls back on the handler's own thread, as Android's
 * AsyncQueryHandler: one shared worker for every handler, operations cancelable by token until they start.
 */
public abstract class AsyncQueryHandler extends Handler {
    private static final int EVENT_ARG_QUERY = 1, EVENT_ARG_INSERT = 2, EVENT_ARG_UPDATE = 3, EVENT_ARG_DELETE = 4;
    private static Looper sLooper;
    final WeakReference<ContentResolver> mResolver;
    private final Handler mWorkerThreadHandler;

    protected static final class WorkerArgs {
        public Uri uri; public Handler handler; public String[] projection; public String selection; public String[] selectionArgs;
        public String orderBy; public Object result; public Object cookie; public ContentValues values;
    }

    protected class WorkerHandler extends Handler {
        public WorkerHandler(Looper looper) { super(looper); }
        @Override public void handleMessage(Message msg) {
            ContentResolver resolver = mResolver.get();
            if (resolver == null) return;
            WorkerArgs args = (WorkerArgs) msg.obj;
            try {
                switch (msg.arg1) {
                    case EVENT_ARG_QUERY: {
                        Cursor c = resolver.query(args.uri, args.projection, args.selection, args.selectionArgs, args.orderBy);
                        if (c != null) c.getCount();   // as Android: fill the window off the main thread
                        args.result = c; break;
                    }
                    case EVENT_ARG_INSERT: args.result = resolver.insert(args.uri, args.values); break;
                    case EVENT_ARG_UPDATE: args.result = resolver.update(args.uri, args.values, args.selection, args.selectionArgs); break;
                    case EVENT_ARG_DELETE: args.result = resolver.delete(args.uri, args.selection, args.selectionArgs); break;
                }
            } catch (Exception e) {
                android.util.Log.w("AsyncQuery", "operation failed", e);
                args.result = null;
            }
            Message reply = args.handler.obtainMessage(msg.what);
            reply.obj = args; reply.arg1 = msg.arg1;
            reply.sendToTarget();
        }
    }

    public AsyncQueryHandler(ContentResolver cr) {
        super();
        mResolver = new WeakReference<ContentResolver>(cr);
        synchronized (AsyncQueryHandler.class) {
            if (sLooper == null) { HandlerThread t = new HandlerThread("AsyncQueryWorker"); t.start(); sLooper = t.getLooper(); }
        }
        mWorkerThreadHandler = createHandler(sLooper);
    }
    protected Handler createHandler(Looper looper) { return new WorkerHandler(looper); }

    private void send(int token, int event, WorkerArgs a) {
        a.handler = this;
        Message m = mWorkerThreadHandler.obtainMessage(token); m.arg1 = event; m.obj = a; mWorkerThreadHandler.sendMessage(m);
    }
    public void startQuery(int token, Object cookie, Uri uri, String[] projection, String selection, String[] selectionArgs, String orderBy) {
        WorkerArgs a = new WorkerArgs(); a.uri = uri; a.projection = projection; a.selection = selection; a.selectionArgs = selectionArgs; a.orderBy = orderBy; a.cookie = cookie;
        send(token, EVENT_ARG_QUERY, a);
    }
    public final void startInsert(int token, Object cookie, Uri uri, ContentValues values) {
        WorkerArgs a = new WorkerArgs(); a.uri = uri; a.cookie = cookie; a.values = values; send(token, EVENT_ARG_INSERT, a);
    }
    public final void startUpdate(int token, Object cookie, Uri uri, ContentValues values, String selection, String[] selectionArgs) {
        WorkerArgs a = new WorkerArgs(); a.uri = uri; a.cookie = cookie; a.values = values; a.selection = selection; a.selectionArgs = selectionArgs; send(token, EVENT_ARG_UPDATE, a);
    }
    public final void startDelete(int token, Object cookie, Uri uri, String selection, String[] selectionArgs) {
        WorkerArgs a = new WorkerArgs(); a.uri = uri; a.cookie = cookie; a.selection = selection; a.selectionArgs = selectionArgs; send(token, EVENT_ARG_DELETE, a);
    }
    public final void cancelOperation(int token) { mWorkerThreadHandler.removeMessages(token); }

    protected void onQueryComplete(int token, Object cookie, Cursor cursor) {}
    protected void onInsertComplete(int token, Object cookie, Uri uri) {}
    protected void onUpdateComplete(int token, Object cookie, int result) {}
    protected void onDeleteComplete(int token, Object cookie, int result) {}

    @Override public void handleMessage(Message msg) {
        WorkerArgs a = (WorkerArgs) msg.obj;
        int token = msg.what;
        switch (msg.arg1) {
            case EVENT_ARG_QUERY: onQueryComplete(token, a.cookie, (Cursor) a.result); break;
            case EVENT_ARG_INSERT: onInsertComplete(token, a.cookie, (Uri) a.result); break;
            case EVENT_ARG_UPDATE: onUpdateComplete(token, a.cookie, a.result == null ? 0 : (Integer) a.result); break;
            case EVENT_ARG_DELETE: onDeleteComplete(token, a.cookie, a.result == null ? 0 : (Integer) a.result); break;
        }
    }
}
