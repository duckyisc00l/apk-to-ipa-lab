package android.database.sqlite;

import android.content.Context;
import android.database.DatabaseErrorHandler;
import java.io.File;

/** Opens the app's database file and runs onCreate / onUpgrade / onDowngrade as the stored version requires. */
public abstract class SQLiteOpenHelper implements AutoCloseable {
    private final Context mContext; private final String mName; private final int mNewVersion, mMinimumSupportedVersion;
    private final SQLiteDatabase.CursorFactory mFactory; private final DatabaseErrorHandler mErrorHandler;
    private SQLiteDatabase mDatabase; private boolean mIsInitializing, mWal;

    public SQLiteOpenHelper(Context context, String name, SQLiteDatabase.CursorFactory factory, int version) { this(context, name, factory, version, null); }
    public SQLiteOpenHelper(Context context, String name, SQLiteDatabase.CursorFactory factory, int version, DatabaseErrorHandler h) { this(context, name, factory, version, 0, h); }
    public SQLiteOpenHelper(Context context, String name, SQLiteDatabase.CursorFactory factory, int version, int minimumSupportedVersion, DatabaseErrorHandler h) {
        if (version < 1) throw new IllegalArgumentException("Version must be >= 1, was " + version);
        mContext = context; mName = name; mFactory = factory; mNewVersion = version; mMinimumSupportedVersion = Math.max(0, minimumSupportedVersion); mErrorHandler = h;
    }
    public SQLiteOpenHelper(Context context, String name, int version, SQLiteDatabase.OpenParams p) {
        this(context, name, p.getCursorFactory(), version, p.getErrorHandler());
        mWal = (p.getOpenFlags() & SQLiteDatabase.ENABLE_WRITE_AHEAD_LOGGING) != 0;
    }

    public String getDatabaseName() { return mName; }
    public void setWriteAheadLoggingEnabled(boolean enabled) {
        synchronized (this) {
            if (mWal == enabled) return;
            if (mDatabase != null && mDatabase.isOpen() && !mDatabase.isReadOnly()) { if (enabled) mDatabase.enableWriteAheadLogging(); else mDatabase.disableWriteAheadLogging(); }
            mWal = enabled;
        }
    }
    public void setLookasideConfig(int slotSize, int slotCount) {}
    public void setOpenParams(SQLiteDatabase.OpenParams p) {}
    public void setIdleConnectionTimeout(long ms) {}

    public SQLiteDatabase getWritableDatabase() { synchronized (this) { return getDatabaseLocked(true); } }
    public SQLiteDatabase getReadableDatabase() { synchronized (this) { return getDatabaseLocked(false); } }

    private SQLiteDatabase getDatabaseLocked(boolean writable) {
        if (mDatabase != null) {
            if (!mDatabase.isOpen()) mDatabase = null;
            else if (!writable || !mDatabase.isReadOnly()) return mDatabase;
        }
        if (mIsInitializing) throw new IllegalStateException("getDatabase called recursively");
        SQLiteDatabase db = mDatabase;
        try {
            mIsInitializing = true;
            if (db == null) {
                if (mName == null) db = SQLiteDatabase.create(null);
                else {
                    File path = mContext.getDatabasePath(mName);
                    db = SQLiteDatabase.openDatabase(path.getPath(), mFactory, SQLiteDatabase.CREATE_IF_NECESSARY | (mWal ? SQLiteDatabase.ENABLE_WRITE_AHEAD_LOGGING : 0), mErrorHandler);
                }
            }
            onConfigure(db);
            final int version = db.getVersion();
            if (version != mNewVersion) {
                if (db.isReadOnly()) throw new SQLiteException("Can't upgrade read-only database from version " + version + " to " + mNewVersion + ": " + mName);
                if (version > 0 && version < mMinimumSupportedVersion) {
                    File f = new File(db.getPath()); onBeforeDelete(db); db.close();
                    if (SQLiteDatabase.deleteDatabase(f)) { mIsInitializing = false; return getDatabaseLocked(writable); }
                    throw new IllegalStateException("Unable to delete obsolete database " + mName + " with version " + version);
                }
                db.beginTransaction();
                try {
                    if (version == 0) onCreate(db);
                    else if (version > mNewVersion) onDowngrade(db, version, mNewVersion);
                    else onUpgrade(db, version, mNewVersion);
                    db.setVersion(mNewVersion);
                    db.setTransactionSuccessful();
                } finally { db.endTransaction(); }
            }
            onOpen(db);
            mDatabase = db;
            return db;
        } finally {
            mIsInitializing = false;
            if (db != null && db != mDatabase) db.close();
        }
    }

    public synchronized void close() {
        if (mIsInitializing) throw new IllegalStateException("Closed during initialization");
        if (mDatabase != null && mDatabase.isOpen()) { mDatabase.close(); mDatabase = null; }
    }

    public void onConfigure(SQLiteDatabase db) {}
    public void onBeforeDelete(SQLiteDatabase db) {}
    public abstract void onCreate(SQLiteDatabase db);
    public abstract void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion);
    public void onDowngrade(SQLiteDatabase db, int oldVersion, int newVersion) { throw new SQLiteException("Can't downgrade database from version " + oldVersion + " to " + newVersion); }
    public void onOpen(SQLiteDatabase db) {}
}
